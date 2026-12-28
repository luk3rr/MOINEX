# Design — local-mcp-server

## 2.1 Codebase analysis

| Fato | Evidência |
|---|---|
| A interface grava só pelos services (nenhum repositório em `ui/`). | busca em `ui/` |
| O chat tem 9 ferramentas de leitura e cerca de 40 `AppOperation`, sem exclusão por construção; referências por nome e valores pensados para extratos. | `ai/tools/`, `ai/operation/` |
| A app não é web: Spring sem starter web; JavaFX sobe o contexto. | `app/JavaFXApp.kt`, `build.gradle.kts` |
| SQLite com uma conexão (Hikari 1); não há `REQUIRES_NEW`. | `application.yml` |
| A tela aberta não se atualiza sozinha; `MainController.loadContent` recarrega. | `ui/main/MainController.kt` |
| Preferências em `java.util.prefs` (nó `org.moinex`), dados em `~/.moinex`. | `PreferencesService.kt`, `SpringApp.kt` |

Baseline: `ktlintCheck test` verde em d6a7644e.

## 2.6 Domain & Components

```mermaid
flowchart LR
  C["Claude"] -->|"HTTP + token"| S["McpHttpServer (127.0.0.1)"]
  S --> P["McpProtocol (JSON-RPC)"]
  P --> R["McpToolRegistry"]
  R --> E["McpCallExecutor"]
  E --> T["Ferramentas por domínio"]
  T --> SV["Services da app"]
  SV --> DB[("SQLite")]
  E --> CR["ChangeRecorder (eventos Hibernate)"]
  E --> A["McpAuditService"]
  E -->|"após commit"| UI["recarrega a tela"]
  CFG["Configurações"] --> S
  CFG --> A
```
Toda chamada passa pelo executor, que aplica somente leitura, confirm, idempotência, transação e registro.

Pacote novo `org.moinex.mcp` (`server`, `protocol`, `tools`, `audit`, `settings`).

### Decisões

**ADR-1 · Protocolo sobre o `HttpServer` do JDK.** Streamable HTTP com respostas JSON (`initialize`, `ping`, `tools/list`, `tools/call`), como o MIND. Sem dependência nova e com controle total de `Origin`/`Host`. Rejeitados: SDK Kotlin oficial (traz Ktor), SDK Java (pede servlet ou Reactor), Spring AI MCP (pede stack web).

**ADR-2 · Ferramentas próprias sobre os services, com ids.** A camada compartilhada são os services, a mesma da interface. As `AppOperation` continuam só no chat: elas resolvem por nome, interpretam linhas de extrato e não podem apagar. Regra que hoje exista só numa ferramenta do chat é movida para um service e usada pelos dois.

**ADR-3 · `dryRun` = executar numa transação e desfazer.** A prévia usa a regra real. Um coletor de eventos do Hibernate monta "o que mudou" (criados, alterados com antes e depois, apagados), tanto no `dryRun` quanto na escrita real. Notificações são silenciadas no `dryRun`. Ações que saem para a rede ou gravam arquivo não têm `dryRun` e dizem isso. Consultas `@Modifying` em massa são declaradas pela própria ferramenta.

**ADR-4 · Configuração em `~/.moinex/mcp.properties` (permissão 0600):** ligado, somente leitura, porta, token. Nunca no banco nem nos logs.

**ADR-5 · Escritas em fila única**, com idempotência em memória (10 min) e recarga da tela aberta após o commit (adiada se houver diálogo aberto).

**ADR-6 · Cobertura verificada por teste.** Cada ferramenta declara os métodos de service que cobre; uma lista de exclusões guarda o motivo. O teste enumera por reflexão os métodos públicos dos `@Service` e falha se algum não estiver em nenhum dos dois.

## 2.7 Units of Work

```mermaid
flowchart LR
  U1["U1 servidor e segurança"] --> U2["U2 configurações e registro"]
  U1 --> U3["U3 leitura"]
  U1 --> U4["U4 base de escrita"]
  U4 --> U5["U5 escrita por domínio"]
  U5 --> U6["U6 arquivos e manutenção"]
  U3 --> U7["U7 cobertura e docs"]
  U6 --> U7
```

| Unit | Etapa | Conteúdo | FR/NFR |
|---|---|---|---|
| U1 | E1 | protocolo, HTTP, token, Host/Origin, somente leitura, settings | FR-1, NFR-1..3, NFR-5 |
| U2 | E1 | cartão nas Configurações, tabela de chamadas (migration `V040`) | FR-2, FR-7 |
| U3 | E1 | ferramentas de leitura e agregadas; `docs/mcp.md` inicial | FR-3, FR-10, NFR-4 |
| U4 | E2 | transação, `dryRun`, `confirm`, idempotência, mudanças, recarga | FR-5, FR-6, FR-8 |
| U5 | E2 | escrita: carteiras e lançamentos; cartões; investimentos; planejamento e demais | FR-4 |
| U6 | E3 | importar/exportar, preços, indicadores, recálculos, integridade | FR-9 |
| U7 | E3 | teste de cobertura, matriz, docs finais | FR-10, FR-11 |

## 2.8 Contracts

**Transporte.** `POST /mcp`; `GET` responde 405. Sem token ou token errado: 401. `Origin` não local ou `Host` estranho: 403. Versões: 2025-11-25, 2025-06-18, 2025-03-26, 2024-11-05.

**Convenções.** Nomes `verbo_substantivo`; ids inteiros; dinheiro `"1234.56"` + `currency`; datas `YYYY-MM-DD`, meses `YYYY-MM`; listas com `limit` (padrão 50, máx. 200), `offset`, `total`. Escritas aceitam `dryRun`, `idempotencyKey`; destrutivas exigem `confirm: true` (sem ele: erro `CONFIRMATION_REQUIRED` com a prévia).

```json
{"dryRun": false, "result": {"id": 42}, "changes": [{"entity": "Wallet", "id": 3, "action": "updated", "fields": {"balance": ["100.00", "74.10"]}}]}
```

**Ferramentas (nomes podem ser ajustados na construção).**

| Domínio | Leitura (E1) | Escrita (E2/E3) |
|---|---|---|
| Geral | `server_info`, `get_overview`, `get_annual_summary`, `get_net_worth`, `search_records` | |
| Carteiras | `list_wallets`, `list_wallet_types`, `list_transactions`, `get_transaction`, `list_transfers`, `summarize_transactions`, `list_recurring_transactions`, `list_categories` | `create_/update_/archive_/unarchive_/delete_wallet`, `set_wallet_balance`, `create_/update_/delete_` de `transaction`, `transfer`, `recurring_transaction`; `create_/rename_/archive_/unarchive_/delete_category` |
| Cartões | `list_credit_cards`, `list_card_debts`, `get_card_invoice`, `list_card_credits`, `list_recurring_card_debts` | cartão: criar, alterar, arquivar, apagar; dívida: criar, alterar, apagar, estornar; `pay_card_invoice`, `add_card_credit`; recorrente: criar, alterar, apagar |
| Investimentos | `list_tickers`, `get_ticker`, `list_ticker_operations`, `list_bonds`, `get_bond`, `get_portfolio`, `get_performance`, `get_fundamental_analysis`, `get_market_indicators`, `list_investment_targets` | ativo, compra, venda, dividendo, câmbio de cripto, título e operação: criar, alterar, arquivar, apagar; juros mensais; `set_investment_targets`; E3: preços, histórico, indicadores, fundamentos, recálculos |
| Planejamento | `list_goals`, `list_plans`, `get_plan_status`, `get_fire`, `list_wishlist`, `list_calendar_events`, `list_notifications` | metas (criar, alterar, concluir, reabrir, arquivar, apagar), planos, `set_fire_settings`, lista de desejos (CRUD e compra), eventos, notificações |
| Dados | | E3: `export_data`, `plan_import`, `apply_import`, `check_integrity` |

O histórico de conversas do chat integrado entra como leitura e exclusão (`list_ai_chats`, `get_ai_chat`, `rename_ai_chat`, `delete_ai_chat`).

## 2.5 Refined Mockups

`mockups/settings-mcp.html`, opção B escolhida: cartão curto nas Configurações e botão "Ver chamadas…" que abre um diálogo com a tabela, o detalhe das mudanças e "Limpar registro". [src: gate 2026-12-28]

# Servidor MCP (para IAs)

O MOINEX pode abrir um servidor [MCP](https://modelcontextprotocol.io) para que uma IA de sua confiança (Claude Code,
ou qualquer cliente MCP) consulte e altere os seus dados. Ele é separado do assistente de IA embutido no app.

Por padrão ele fica **desligado** e, quando ligado, em **somente leitura**. Para a IA alterar dados, desmarque
**Somente leitura** no cartão do servidor.

## Como ligar

1. Abra o MOINEX em **Configurações → Servidor MCP (para IAs)**.
2. Marque **Ligar o servidor**. O cartão mostra o **endereço** (`http://127.0.0.1:47655/mcp`) e o **token**.
3. Registre no cliente. No Claude Code, use o botão **Copiar comando do Claude Code**, ou:

```sh
claude mcp add --transport http moinex http://127.0.0.1:47655/mcp --header "Authorization: Bearer <token>"
```

O servidor só funciona **com o MOINEX aberto**. Com o app fechado, o cliente não consegue conectar.

## Testar

```sh
npx @modelcontextprotocol/inspector --cli http://127.0.0.1:47655/mcp --transport http \
  --header "Authorization: Bearer <token>" --method tools/list
```

Para chamar uma ferramenta: `--method tools/call --tool-name get_overview`.

## Segurança

- Escuta só em `127.0.0.1`; nada é anunciado na rede.
- Exige o token em todo pedido; recusa pedidos de páginas web (`Origin` de outra origem) e com `Host` que não seja o do
  próprio computador. **Gerar outro** token corta quem tinha o antigo.
- Começa **desligado** e em **somente leitura**.
- As configurações e o token ficam em `~/.moinex/mcp.properties`, legível só pelo seu usuário. O token nunca vai para o
  banco nem para os logs.
- Cada chamada é **registrada** (quando, ferramenta, resultado) e aparece em **Ver chamadas…**. O registro guarda 90 dias
  e não entra na exportação de dados.
- Ferramentas de leitura rodam numa transação sempre desfeita: nada é gravado por elas, e nenhuma acessa a internet.
- Em somente leitura as ferramentas de escrita não aparecem e são recusadas.
- Fora do alcance do servidor: chaves de API do assistente embutido, o token e o liga/desliga do próprio servidor, o
  local do banco e as preferências visuais.

## Escrita

As ferramentas de escrita usam as mesmas regras das telas: saldos, parcelas, faturas e validações são os do app.

- **`dryRun: true`** executa a operação e a desfaz: a resposta mostra o que mudaria e nada é gravado. Os `id` vistos
  num `dryRun` não valem depois.
- **`confirm: true`** é obrigatório nas que não têm volta (marcadas com † na tabela). Sem ele a resposta é
  `CONFIRMATION_REQUIRED`, com a prévia do que seria feito.
- **`idempotencyKey`**: repetir a chamada com a mesma chave devolve a primeira resposta (`replayed: true`) sem repetir a
  operação. Vale por 10 minutos, enquanto o app estiver aberto.
- Toda resposta traz `result` e `changes`: cada registro criado, alterado (valor antigo e novo) ou apagado. Mudanças em
  vínculos de muitos para muitos (categorias de um grupo do orçamento) não aparecem em `changes`.
- A tela aberta no MOINEX é recarregada depois de uma escrita (se houver um diálogo aberto, quando ele fechar).

Exemplo de `changes`:

```json
[{"entity": "Wallet", "id": 3, "action": "updated", "fields": {"balance": ["100.00", "74.10"]}}]
```

## Internet e arquivos

Atualizar preços e dados de mercado, recalcular históricos, exportar e importar demoram e não podem segurar o banco:
essas ferramentas rodam fora de transação, **não têm `dryRun`** e não listam `changes`. Para a importação, a prévia é o
`plan_import` (e a resposta `CONFIRMATION_REQUIRED` do `apply_import`). `export_data` grava todos os seus dados num
arquivo novo no seu computador e nunca sobrescreve um existente.

## Convenções

- Dinheiro em **texto decimal** (`"1234.56"`), em **BRL**. Datas `AAAA-MM-DD`, meses `AAAA-MM`.
- Listas longas aceitam `limit` (padrão 50, máximo 200) e `offset`, e devolvem `total`.
- As respostas trazem os `id` que as outras ferramentas pedem.
- Erros começam por um código (`VALIDATION_ERROR`, `NOT_FOUND`, `READ_ONLY`,
  `CONFIRMATION_REQUIRED`, `IDEMPOTENCY_CONFLICT`, `INTERNAL_ERROR`) e dizem o que mudar.

## Ferramentas

### Leitura

| Ferramenta | O que devolve |
|---|---|
| `server_info` | versão, moeda e a data de hoje |
| `get_overview` | saldos, cartões em aberto, receitas e despesas do mês, pendências e patrimônio |
| `get_net_worth` | patrimônio mês a mês |
| `get_annual_summary` | resumo de um período (receitas, despesas, categorias, meses, maiores gastos) |
| `summarize_transactions` | totais por categoria, carteira ou mês |
| `list_wallets`, `list_wallet_types`, `list_categories` | carteiras, tipos e categorias |
| `list_transactions`, `get_transaction` | lançamentos, com filtros |
| `list_transfers`, `list_recurring_transactions` | transferências e recorrentes |
| `list_credit_cards`, `list_card_operators` | cartões, limites e fatura atual |
| `list_card_debts`, `get_card_debt`, `get_card_invoice` | compras, parcelas e faturas |
| `list_card_credits`, `list_recurring_card_debts` | créditos e assinaturas |
| `list_tickers`, `get_ticker`, `list_ticker_operations` | ativos, detalhe, compras, vendas, dividendos e câmbio |
| `list_bonds`, `get_bond`, `compare_bonds` | renda fixa |
| `get_portfolio`, `get_performance`, `list_investment_targets` | carteira de investimentos, desempenho e metas de alocação |
| `get_market_indicators`, `get_fundamental_analysis` | indicadores e análise fundamentalista já armazenados |
| `list_goals`, `list_plans`, `get_plan_status`, `get_fire` | metas, planejamento e FIRE |
| `list_wishlist`, `list_calendar_events`, `list_notifications` | lista de desejos, calendário e notificações |
| `list_ai_chats`, `get_ai_chat` | conversas do assistente embutido |

### Escrita

† exige `confirm: true`.

| Área | Ferramentas |
|---|---|
| Carteiras | `create_wallet`, `update_wallet`, `set_wallet_balance`†, `archive_wallet`, `unarchive_wallet`, `delete_wallet`† |
| Categorias | `create_category`, `rename_category`, `archive_category`, `unarchive_category`, `delete_category`† |
| Lançamentos | `create_transaction`, `update_transaction`, `delete_transaction`† |
| Transferências | `create_transfer`, `update_transfer`, `delete_transfer`† |
| Recorrentes | `create_recurring_transaction`, `update_recurring_transaction`, `delete_recurring_transaction`† |
| Cartões | `create_credit_card`, `update_credit_card`, `archive_credit_card`, `unarchive_credit_card`, `delete_credit_card`† |
| Compras no cartão | `create_card_debt`, `update_card_debt`, `delete_card_debt`†, `refund_card_debt`† |
| Faturas e créditos | `pay_card_invoice`†, `add_card_credit`† |
| Assinaturas no cartão | `create_recurring_card_debt`, `update_recurring_card_debt`, `delete_recurring_card_debt`† |
| Ativos | `create_ticker`, `update_ticker`†, `unarchive_ticker`, `delete_ticker`† |
| Compras e vendas | `create_ticker_purchase`, `update_ticker_purchase`, `delete_ticker_purchase`†, `create_ticker_sale`, `update_ticker_sale`, `delete_ticker_sale`† |
| Dividendos e câmbio | `create_dividend`, `update_dividend`, `delete_dividend`†, `create_crypto_exchange`, `update_crypto_exchange`, `delete_crypto_exchange`† |
| Renda fixa | `create_bond`, `update_bond`, `archive_bond`, `unarchive_bond`, `delete_bond`†, `create_bond_operation`, `update_bond_operation`, `delete_bond_operation`†, `set_bond_monthly_interest`, `reset_bond_monthly_interest`† |
| Alocação | `set_investment_targets` |
| Metas | `create_goal`, `update_goal`†, `complete_goal`, `reopen_goal`, `archive_goal`, `unarchive_goal`, `delete_goal`† |
| Planejamento e FIRE | `create_financial_plan`, `update_financial_plan`†, `set_fire_settings` |
| Lista de desejos | `create_wishlist_item`, `update_wishlist_item`, `mark_wishlist_item_purchased`, `mark_wishlist_item_pending`†, `delete_wishlist_item`† |
| Calendário | `create_calendar_event`, `update_calendar_event`, `delete_calendar_event`† |
| Notificações e conversas | `mark_notifications_read`, `delete_all_notifications`†, `rename_ai_chat`, `delete_ai_chat`†, `delete_all_ai_chats`† |

Também de leitura: `get_forecast`, `estimate_bond_redemption`, `preview_bond_interest_recalculation`,
`check_integrity`, `list_exportable_data` e `plan_import`.

### Internet, cálculos e arquivos

| Área | Ferramentas |
|---|---|
| Mercado | `update_ticker_prices`, `rebuild_price_history`†, `update_market_data`, `update_fundamental_analysis` |
| Cálculos | `recalculate_bond_interest`†, `recalculate_net_worth`, `recalculate_investment_performance`, `process_due_recurring` |
| Arquivos | `export_data`, `apply_import`† |

## Cobertura do app

| O que o app faz | Ferramentas |
|---|---|
| Início e resumo anual | `get_overview`, `get_net_worth`, `get_annual_summary`, `summarize_transactions`, `get_forecast`, `recalculate_net_worth` |
| Carteiras e categorias | `list_wallets`, `list_wallet_types`, `list_categories` e as de escrita de carteiras e categorias |
| Lançamentos, transferências, recorrentes | `list_transactions`, `get_transaction`, `list_transfers`, `list_recurring_transactions` e as de escrita; `process_due_recurring` |
| Cartões de crédito | `list_credit_cards`, `list_card_*`, `get_card_*`, `list_recurring_card_debts` e as de escrita de cartões |
| Investimentos | `list_tickers`, `get_ticker`, `get_portfolio`, `get_performance`, operações, alocação, preços, análise fundamentalista e `check_integrity` |
| Renda fixa | `list_bonds`, `get_bond`, `compare_bonds`, `estimate_bond_redemption`, operações e juros |
| Metas, orçamento, FIRE | `list_goals`, `list_plans`, `get_plan_status`, `get_fire` e as de escrita |
| Lista de desejos, calendário, notificações | as `list_*` e as de escrita |
| Conversas do assistente | `list_ai_chats`, `get_ai_chat`, `rename_ai_chat`, `delete_ai_chat`†, `delete_all_ai_chats`† |
| Importar e exportar | `list_exportable_data`, `export_data`, `plan_import`, `apply_import`† |

**Fora do alcance, de propósito:** chaves de API e modelo do assistente embutido; envio de mensagens e anexos a ele;
o liga/desliga, o modo, o token e o registro de chamadas do próprio servidor; local do banco; tema, idioma,
ocultar valores e calculadora; verificação de nova versão; planilha modelo vazia.

A lista exata, função por função e com o motivo, está em
[`McpCoverageExclusions.kt`](../src/test/kotlin/org/moinex/mcp/McpCoverageExclusions.kt). O teste `McpCoverageTest`
falha quando um service ganha uma função sem ferramenta nem exclusão, então essa cobertura não se perde sem alguém
decidir.

## Protocolo

Streamable HTTP, só respostas JSON (sem fluxo SSE), `POST /mcp`. Versões aceitas: 2025-11-25, 2025-06-18, 2025-03-26 e
2024-11-05. Feito sobre o servidor HTTP do JDK, sem biblioteca nova.

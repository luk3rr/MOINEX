# Tasks — local-mcp-server

## Verification command

```sh
export JAVA_HOME=/usr/lib/jvm/java-25-openjdk-amd64 && env -u DISPLAY -u WAYLAND_DISPLAY ./gradlew ktlintCheck spotlessCheck test && make test-python
```

## Bolts

| Bolt | Units | Definition of Done |
|---|---|---|
| E1 | U1, U2, U3 | verificação verde; testes de token, Origin/Host e somente leitura; fluxo real com `claude mcp add` num `user.home` temporário com dados fictícios; capturas do cartão e do diálogo nos dois temas; diff revisado, commit e merge |
| E2 | U4, U5 | verificação verde; testes de `dryRun` (banco igual antes e depois), `confirm`, idempotência; escrita real por domínio no banco fictício; diff revisado, commit e merge |
| E3 | U6, U7 | verificação verde; teste de cobertura; docs com matriz; diff revisado, commit e merge |

Esqueleto: U1 com `server_info` respondendo ao Claude Code é a primeira fatia ponta a ponta.

## Tasks

### E1
- [x] T-1 (U1; FR-1, NFR-1, NFR-2) settings em `mcp.properties`, token; teste de permissão e regeneração
- [x] T-2 (U1; FR-1, NFR-1, NFR-5) servidor HTTP e protocolo; testes de 401, 403, 405, JSON-RPC
- [x] T-3 (U1; NFR-3) registro de ferramentas, executor, somente leitura; testes
- [x] T-4 (U2; FR-7) migration `V040`, entidade, serviço de registro, limpeza de 90 dias; testes
- [x] T-5 (U2; FR-2, FR-7) cartão nas Configurações, diálogo de chamadas, i18n pt-BR e en
- [x] T-6 (U3; FR-3, NFR-4) ferramentas de leitura e agregadas; testes com H2 e dados fictícios
- [x] T-7 (U3; FR-10) `docs/mcp.md` e README
- [x] T-8 fluxo real e capturas

### E2
- [x] T-9 (U4; FR-5, FR-6, FR-8) transação/`dryRun`, mudanças, `confirm`, idempotência, recarga da tela
- [x] T-10 (U5; FR-4) carteiras, lançamentos, transferências, recorrentes, categorias
- [x] T-11 (U5; FR-4) cartões
- [x] T-12 (U5; FR-4) investimentos
- [x] T-13 (U5; FR-4) planejamento, lista de desejos, calendário, notificações, conversas

### E3
- [x] T-14 (U6; FR-9) importar/exportar e manutenção
- [x] T-15 (U7; FR-11) teste de cobertura e exclusões
- [x] T-16 (U7; FR-10) matriz e docs finais

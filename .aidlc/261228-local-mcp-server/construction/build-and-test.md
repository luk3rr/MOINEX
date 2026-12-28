# Build & Test — local-mcp-server

## E1 (U1 a U3), 2026-12-28

- Verificação aprovada: `ktlintCheck spotlessCheck test` e `make test-python`, verdes (2320 testes Kotlin, 118 Python).
- Testes novos em `src/test/kotlin/org/moinex/mcp/`: contexto Spring sobre SQLite temporário com as migrations reais e dados fictícios.
- Fluxo real: app num `user.home` descartável com o gerador de dados do repositório; 401 sem token e com token errado, 403 com `Origin` ou `Host` estranhos; escuta só em loopback; `claude mcp list` conectado; `claude -p` chamou ferramentas; demais ferramentas chamadas por HTTP sem erro.
- Telas conferidas: cartão das Configurações e diálogo de chamadas, nos dois temas.
- Não conferido: clique nos botões do cartão (copiar, mostrar, gerar outro, ligar e desligar) em tela; MCP Inspector.
- Fora da E1: resumo das mudanças no registro (chega com a escrita, E2), matriz de cobertura e teste de cobertura (E3).

## E2 (U4, U5), 2026-12-28

- Verificação verde (2323 testes Kotlin, 118 Python); CI verde.
- Fluxo real: escrita, `dryRun` e `confirm` pelo `claude -p` num `user.home` descartável.
- Não conferido em tela: recarga da tela aberta após uma escrita.

## E3 (U6, U7), 2026-12-28

- Verificação verde (2329 testes Kotlin, 118 Python); CI verde.
- Fluxo real: integridade, previsão, exportação, prévia de importação e recálculo do patrimônio no banco fictício.
- Não conferido: atualização de preços e dados de mercado contra os serviços reais; MCP Inspector.

## Sugestões de backlog

- O "arquivado" do diálogo de editar ativo não é salvo (`TickerService.updateTicker` ignora `isArchived`); o MCP, pelo mesmo motivo, só desarquiva.
- `scripts/data/generate_dummy_data.py` não preenche `ticker.created_at`, o que gera erro no histórico de preços e na reimportação dos dados fictícios.
- `.gitignore` ignora `*.md`: um documento novo em `docs/` fica fora do commit sem aviso.
- O hook `.githooks/pre-commit` não está executável.

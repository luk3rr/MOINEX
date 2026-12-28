# Build & Test — local-mcp-server

## E1 (U1 a U3), 2026-12-28

- Verificação aprovada: `ktlintCheck spotlessCheck test` e `make test-python`, verdes (2320 testes Kotlin, 118 Python).
- Testes novos em `src/test/kotlin/org/moinex/mcp/`: contexto Spring sobre SQLite temporário com as migrations reais e dados fictícios.
- Fluxo real: app num `user.home` descartável com o gerador de dados do repositório; 401 sem token e com token errado, 403 com `Origin` ou `Host` estranhos; escuta só em loopback; `claude mcp list` conectado; `claude -p` chamou ferramentas; demais ferramentas chamadas por HTTP sem erro.
- Telas conferidas: cartão das Configurações e diálogo de chamadas, nos dois temas.
- Não conferido: clique nos botões do cartão (copiar, mostrar, gerar outro, ligar e desligar) em tela; MCP Inspector.
- Fora da E1: resumo das mudanças no registro (chega com a escrita, E2), matriz de cobertura e teste de cobertura (E3).

# Requirements — local-mcp-server

## Original request
o moinex tem um chat integrado para uso de IA apenas read-only. Eu quero um servidor MCP local para que meu claude consiga interagir com 100% da app, manuseando e lendo todos os dados.

## 1.1 Intent Capture

O dono quer operar o MOINEX a partir do próprio Claude (Claude Code ou Claude Desktop): ler todo dado financeiro e executar as operações que a interface executa. O chat integrado não grava sozinho (propõe e o usuário revisa) e não apaga. [src: Original request, ai/operation/OperationRegistry.kt]

Sucesso: (a) toda operação de dados da app tem uma ferramenta MCP ou uma exclusão registrada com motivo, e um teste falha quando surge uma operação sem cobertura; (b) nada grava sem o dono ter ligado o servidor e liberado a escrita; (c) toda escrita passa pelos mesmos services da interface.

## 1.4 Scope

**Dentro:** carteiras e transferências, lançamentos, recorrentes, categorias, cartões, faturas, dívidas e créditos, metas, planejamento e FIRE, lista de desejos, ativos, compras, vendas, dividendos, câmbio de cripto, títulos e operações, metas de alocação, patrimônio e resumos, calendário, notificações, atualização de preços e indicadores, importar e exportar, integridade. [src: resposta "Só segredos e UI"]

**Fora:** chaves de API do chat, token e liga/desliga do MCP, local do banco, tema, idioma, calculadora e demais preferências puramente visuais. [src: resposta "Só segredos e UI"]

**Entrega em 3 etapas**, cada uma revisada e mergeada [src: resposta "Em 3 etapas"]:

| Etapa | Conteúdo |
|---|---|
| E1 | servidor, segurança, token, configurações, registro de chamadas, leitura |
| E2 | escrita por domínio (com dryRun, confirm e idempotência) |
| E3 | lacunas (importar/exportar, manutenção), teste de cobertura, matriz e docs finais |

## 2.3 Requirements Analysis

### Funcionais

| ID | Requisito | Etapa |
|---|---|---|
| FR-1 | A app em execução serve MCP (Streamable HTTP, respostas JSON) em `http://127.0.0.1:47655/mcp` quando o servidor estiver ligado nas configurações; vem desligado. | E1 |
| FR-2 | As Configurações mostram estado, endereço, token (copiar, regenerar) e a chave somente leitura, ligada por padrão. | E1 |
| FR-3 | Ferramentas de leitura para todo dado dentro do escopo, com filtros, paginação e ids; e ferramentas agregadas (saldos, totais por período e categoria, patrimônio, faturas, metas, planos, carteira de investimentos). | E1 |
| FR-4 | Ferramentas de escrita para toda operação da interface dentro do escopo (criar, editar, excluir, arquivar, transferir, pagar, estornar etc.), pelos mesmos services. | E2 |
| FR-5 | Toda escrita aceita `dryRun` (mostra o que mudaria, sem gravar) e `idempotencyKey`; a resposta diz o que mudou e os ids. | E2 |
| FR-6 | Operação destrutiva ou irreversível só executa com `confirm: true`; sem ele, devolve a prévia do efeito. | E2 |
| FR-7 | Cada chamada é registrada (hora, ferramenta, resultado, resumo das mudanças) numa tabela visível nas Configurações, com limpeza automática. | E1 (leitura), E2 (mudanças) |
| FR-8 | A tela aberta da app reflete o que o MCP gravou. | E2 |
| FR-9 | Importar e exportar dados e as ações de manutenção (preços, histórico, indicadores, recálculos, integridade) têm ferramentas. | E3 |
| FR-10 | `docs/mcp.md` (ligar, token, `claude mcp add`, MCP Inspector, ferramentas, matriz de cobertura, segurança) e menção no README. | E1, completo na E3 |
| FR-11 | Um teste falha quando um método público de service não está coberto por ferramenta nem excluído com motivo. | E3 |

### Não funcionais

| ID | Requisito |
|---|---|
| NFR-1 | Escuta só em 127.0.0.1; exige `Authorization: Bearer` (token aleatório de 256 bits, comparado em tempo constante); recusa `Origin` presente que não seja local e `Host` que não seja o do computador. |
| NFR-2 | Token fora do repositório e dos logs, em arquivo legível só pelo usuário. |
| NFR-3 | No modo somente leitura as ferramentas de escrita somem da lista e são recusadas. |
| NFR-4 | Dinheiro é texto decimal (nunca float) com moeda; datas em ISO-8601. |
| NFR-5 | Erros dizem o campo e o motivo, para o modelo corrigir e repetir. |
| NFR-6 | Testes só com dados fictícios e banco temporário; nada toca o banco ou as preferências reais. |

### Premissas

- A1: com a app fechada as ferramentas ficam indisponíveis (documentado). — confirmar no gate
- A2: o registro de chamadas guarda os últimos 90 dias. — confirmar no gate

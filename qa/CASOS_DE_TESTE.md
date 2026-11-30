# Matriz de casos de teste — Service Desk API

Escopo: criacao de chamados e campos obrigatorios. Cada caso corresponde a um metodo nos arquivos de teste adicionados.

| ID | Entrada | Resultado esperado |
|---|---|---|
| UNIT-01 | titulo e descricao validos | dados preservados |
| UNIT-02 | titulo nulo | InvalidTicketException |
| UNIT-03 | titulo vazio | InvalidTicketException |
| UNIT-04 | titulo apenas com espacos | InvalidTicketException |
| UNIT-05 | descricao nula | InvalidTicketException |
| UNIT-06 | descricao vazia | InvalidTicketException |
| UNIT-07 | descricao apenas com espacos | InvalidTicketException |
| UNIT-08 | criacao valida | WAITING_TRIAGE, prioridade nula, data presente |
| API-01 | POST JSON valido | 201, corpo coerente |
| API-02 | POST titulo nulo | 400 |
| API-03 | POST titulo em branco | 400 |
| API-04 | POST descricao ausente | 400 |
| API-05 | POST JSON malformado | 400 |

Resultados esperados nao sao evidencia de aprovacao. Os resultados da execucao ficam no relatorio e nos logs de GitHub Actions.

**Limite conhecido:** endpoints GET ainda respondem com textos fixos e nao fazem consultas reais.

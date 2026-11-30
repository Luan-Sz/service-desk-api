# Relatório de execução — Qualidade de Software

**Data:** 30/11/2026  
**Projeto:** Service Desk API — Java/Spring Boot  
**Ambiente:** GitHub Actions, Ubuntu 24.04, Java 21, Maven, JUnit 5 e MockMvc  
**Comando:** `bash ./mvnw -B test`

## Resultado efetivamente observado

| Item | Resultado |
|---|---:|
| Total de testes executados | **19** |
| Aprovados | **19** |
| Falhas | **0** |
| Erros | **0** |
| Ignorados | **0** |
| Maven | **BUILD SUCCESS** |

**Fonte verificável:** [execução do GitHub Actions e logs](https://github.com/Luan-Sz/service-desk-api/actions/runs/46490249445).

A execução validou o código após a publicação dos dois arquivos de teste e do workflow (commit `d41d9168632380824fded25c28ca1fcc278b353e`). Os 19 testes incluem **13 casos adicionais de QA**, **5 testes unitários já existentes** e **1 teste de inicialização de contexto**.

### Cenários verificados

- Regras de negócio: criação válida, título/descrição nulos, vazios, somente espaços e estado inicial do ticket.
- Contrato HTTP: `POST /tickets` com JSON válido, inválido ou incompleto; verificação de HTTP 201/400 e campos retornados.

### Limites e próximos testes

- O `POST` ainda não armazena registros em banco de dados. Os métodos GET são demonstrativos.
- Não foram realizados testes de carga, segurança aprofundada, compatibilidade com múltiplos sistemas ou cobertura total de código.
- MockMvc testa a camada HTTP em memória; não equivale a teste da API em produção.
- Próximas evoluções: persistência, testes de criação seguida de listagem, novos cenários de borda e uma coleção Postman com evidências manuais datadas.

**Nota:** caso uma mudança posterior afete o comportamento, consultar sempre a execução mais recente do workflow; este relatório documenta a execução especificada acima.

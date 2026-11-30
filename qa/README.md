# QA — Service Desk API (Java)

Este diretorio documenta o planejamento e a automacao de testes do projeto Java e Spring Boot.

## Evidencias

- [Matriz de 13 casos novos](CASOS_DE_TESTE.md)
- [Relatorio de execucao](RELATORIO_EXECUCAO.md)
- [Testes de validacao com JUnit](../src/test/java/com/luanrafael/servicedesk/service/TicketValidationQaTest.java)
- [Testes de API com MockMvc](../src/test/java/com/luanrafael/servicedesk/controller/TicketApiQaTest.java)
- [GitHub Actions](https://github.com/Luan-Sz/service-desk-api/actions/workflows/java-qa.yml)

## Executar

Windows: `.\mvnw.cmd test`  
Linux/macOS: `bash ./mvnw test`

A matriz separa cenarios esperados de resultados realmente observados. Consultar o GitHub Actions e os relatorios do Maven antes de informar que passou.

**Limites:** o POST cria objeto em memoria, sem banco. Os endpoints GET ainda devolvem textos demonstrativos. MockMvc testa a camada MVC sem requisicoes externas.

Metodologia: testes positivos e negativos, classes de equivalencia e rastreabilidade (ISTQB CTFL).

# Service Desk API

Projeto pessoal em Java e Spring Boot para estudar desenvolvimento de APIs REST, regras de negocio e qualidade de software.

## Estado atual

- `POST /tickets`: cria um ticket em memoria, validando titulo e descricao obrigatorios.
- Resposta `201 Created` para criacao valida e `400 Bad Request` para campos invalidos.
- Um novo ticket comeca com status `WAITING_TRIAGE`, sem prioridade definida.
- `GET /tickets` e `GET /tickets/{ticketId}` ainda retornam **textos demonstrativos**. A listagem e a persistencia estao pendentes.

## Testes de qualidade

**[Acessar casos de teste, metodologia e relatorio de QA](qa/README.md)**

O projeto tem testes em **JUnit 5** para a camada de negocio e **MockMvc** para o contrato HTTP do POST. A matriz documenta 13 cenarios adicionais e o GitHub Actions executa a suite com Maven.

**[Ver resultado real no GitHub Actions](https://github.com/Luan-Sz/service-desk-api/actions/workflows/java-qa.yml)**

Os cenarios abrangem solicitacoes validas, campos nulos, vazios e em branco, JSON invalido, status HTTP e estado inicial do ticket. Consulte a execucao real antes de interpretar os testes como aprovados.

## Executar

Requisitos: Java 21 e conexao para resolver dependencias Maven na primeira execucao.

- Windows: `.\\mvnw.cmd spring-boot:run`
- Linux/macOS: `bash ./mvnw spring-boot:run`
- Testes no Windows: `.\\mvnw.cmd test`
- Testes no Linux/macOS: `bash ./mvnw test`

Exemplo de criacao:

```http
POST http://localhost:8080/tickets
Content-Type: application/json

{"title":"Falha de acesso","description":"Erro ao autenticar no sistema"}
```

## Tecnologias

Java 21, Spring Boot, Spring Web MVC, JUnit 5, MockMvc, Maven e Git/GitHub.

**Nota:** este e um projeto de aprendizado em evolucao, nao um sistema de producao. O armazenamento em banco de dados nao esta implementado nesta versao.

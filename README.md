# Mini Core Bank

Trabalho final da disciplina de Programação Orientada a Objetos (SMD0017 - UFC), ministrada pelo Prof. Gilvan Maia.

O projeto consiste em uma API REST que simula operações básicas de um banco digital, desenvolvida com Java 21, Spring Boot 3, Spring Data JPA, PostgreSQL e Flyway.

## Funcionalidades

- Cadastro e consulta de clientes Pessoa Física (PF) e Pessoa Jurídica (PJ)
- Abertura de Conta Corrente (PF) e Conta Empresarial (PJ), vinculadas a uma agência
- Cadastro e listagem de chaves PIX por conta
- Operações de depósito, saque (respeitando o limite diário de cada tipo de conta), PIX e TED
- Cálculo de tarifas conforme a operação e o perfil do cliente (PF isento no PIX, PJ com tarifa percentual e TED com tarifa fixa)
- Consulta de histórico de transações e exportação do extrato em texto ou CSV

## Como executar

Pré-requisitos: Java 21, Maven e Docker.

1. Suba o container do PostgreSQL:
```bash
docker compose up -d
```

2. Inicie a aplicação (o Flyway cria as tabelas e já insere clientes e contas iniciais para facilitar os testes):
```bash
mvn spring-boot:run
```

Com a API rodando em `http://localhost:8080`, os endpoints podem ser testados pelo Swagger (`http://localhost:8080/swagger-ui.html`) ou importando a coleção `Mini Core Bank.postman_collection.json` no Postman.

Para rodar os testes automatizados (usa banco H2 em memória, sem precisar do Docker):
```bash
mvn test
```

## Arquivos da entrega

- [MANUAL_EXECUCAO.md](MANUAL_EXECUCAO.md) - instruções detalhadas de execução e roteiro de testes
- [EQUIPE.txt](EQUIPE.txt) - identificação da dupla e divisão das tarefas
- [docs/diagrama-classes.svg](docs/diagrama-classes.svg) - diagrama de classes UML do sistema

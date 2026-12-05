# Manual de Execução e Testes - Mini Core Bank

Instruções para subir o ambiente e testar a API do projeto Mini Core Bank (SMD0017 - POO / UFC).

## 1. Pré-requisitos

- Java 21 (`java -version`)
- Maven 3.9+ (`mvn -version`)
- Docker e Docker Compose
- Postman ou navegador web (para usar o Swagger UI)

## 2. Subindo o banco de dados e a aplicação

### Passo 1: Subir o PostgreSQL no Docker

Na raiz do projeto, execute:

```bash
docker compose up -d
```

O banco foi mapeado na porta `5433` (`localhost:5433`) para evitar conflito caso já exista outro PostgreSQL instalado na máquina usando a porta padrão `5432`. Caso necessário, no arquivo `docker-compose.yml` (linha 10) essa porta pode ser alterada trocando `5433` por outra porta livre, e o Spring Boot detecta a nova porta do container automaticamente.

### Passo 2: Iniciar a aplicação (Terminal ou Eclipse)

**Pelo terminal:**

Na raiz do projeto (onde está o `pom.xml`), rode:

```bash
mvn spring-boot:run
```

**Pelo Eclipse:**

1. Com o container do banco já rodando, abra o Eclipse (configurado com JDK 21) e vá em `File -> Import...`.
2. Expanda a opção `Maven`, selecione `Existing Maven Projects` e clique em `Next`.
3. Em `Root Directory`, clique em `Browse...` e escolha a pasta raiz do projeto (`mini_core_bank`, onde fica o `pom.xml`). Confirme se o `pom.xml` está marcado na lista e clique em `Finish`.
4. Aguarde o Eclipse baixar as dependências do Maven (barra de progresso no canto inferior direito). Se o projeto acusar versão de Java diferente na primeira vez, verifique se o JDK 21 está selecionado em `Window -> Preferences -> Java -> Installed JREs` e depois clique com o botão direito no projeto -> `Maven -> Update Project...`.
5. No `Package Explorer`, abra `src/main/java` -> pacote `br.ufc.poo.banco`, clique com o botão direito diretamente no arquivo `MiniCoreBankApplication.java` e escolha `Run As -> Java Application`. (Atenção: se você clicar na raiz do projeto e o Eclipse abrir a janela *Select Java Application*, escolha `MiniCoreBankApplication - br.ufc.poo.banco`).

Depois que a aplicação subir, a API ficará disponível em `http://localhost:8080`.

### Dados carregados inicialmente

Ao subir a aplicação, o Flyway executa as migrations `V1` (criação das tabelas) e `V2` (carga inicial), deixando os seguintes registros prontos para uso:

- Agências: `0001` (Agência Campus Pici) e `0002` (Agência Benfica)
- Conta ID 1 (Corrente / PF): Maria Silva - Saldo: R$ 3.500,00 - Chave PIX: `12345678909`
- Conta ID 2 (Corrente / PF): João Souza - Saldo: R$ 1.200,00 - Chave PIX: `joao.souza@email.com`
- Conta ID 3 (Empresarial / PJ): Tech Ceará Soluções - Saldo: R$ 25.000,00 - Chave PIX: `11222333000181`

## 3. Testando os endpoints

### Opção A: Pelo Postman

Na raiz do projeto está o arquivo `Mini Core Bank.postman_collection.json`. Para usar:

1. Abra o Postman, clique em **Import** e selecione o arquivo `Mini Core Bank.postman_collection.json`.
2. A coleção já traz a variável `baseUrl` configurada como `http://localhost:8080`.

Sugestão de ordem para testar os fluxos principais:

1. **Listar Todas as Contas** (`GET /api/contas`, na pasta `2. Contas e Chaves PIX`): retorna as 3 contas iniciais com seus saldos e limites diários de saque (R$ 2.000,00 para conta corrente e R$ 10.000,00 para empresarial).
2. **Depósito** (`POST /api/transacoes/deposito`, na pasta `3. Transações Financeiras`): deposita R$ 1.500,00 na conta 1 sem tarifa e retorna os dados do comprovante gerado.
3. **Saque via ATM** (`POST /api/transacoes/saque`): saca R$ 200,00 da conta 1, verificando o saldo e o limite diário da conta.
4. **Transferência PIX PF** (`POST /api/transacoes/pix`): transfere R$ 250,00 da conta 1 (PF) para a chave `joao.souza@email.com` com isenção de tarifa.
5. **Transferência PIX PJ** (`POST /api/transacoes/pix`): transfere R$ 1.000,00 da conta 3 (PJ) para a chave `12345678909`, aplicando a tarifa de 1% para pessoa jurídica (R$ 10,00, respeitando o teto de R$ 50,00).
6. **Transferência PIX sem saldo** (`POST /api/transacoes/pix`): tenta transferir um valor acima do saldo disponível na conta 3, retornando erro HTTP 422 (`SALDO_INSUFICIENTE`).
7. **Transferência TED** (`POST /api/transacoes/ted`): transfere R$ 300,00 da conta 1 para a conta 2 cobrando tarifa fixa de R$ 10,00.
8. **Consulta e exportação de extrato** (`GET /api/contas/1/extrato` e `GET /api/contas/1/extrato/exportar`, na pasta `4. Extratos`): permite ver o histórico em JSON ou baixar o extrato formatado passando o parâmetro `formato=TEXTO` ou `formato=CSV`.
9. **Novos cadastros** (pastas `1. Clientes` e `2. Contas e Chaves PIX`): endpoints para cadastrar novos clientes PF (`POST /api/clientes/pf`) e PJ (`POST /api/clientes/pj`), abrir contas (`POST /api/contas`) e vincular novas chaves PIX (`POST /api/contas/{id}/chaves-pix`).

### Opção B: Pelo navegador (Swagger UI)

Com o projeto rodando, também é possível testar todas as rotas direto pelo navegador acessando:

http://localhost:8080/swagger-ui.html

## 4. Executando os testes automatizados

Os testes unitários e de integração usam banco H2 em memória com as migrations do Flyway, então não exigem que o Docker esteja rodando.

Pelo terminal:

```bash
mvn clean test
```

Pelo Eclipse: clique com o botão direito sobre `src/test/java` (ou sobre a raiz do projeto) e vá em `Run As -> JUnit Test`.

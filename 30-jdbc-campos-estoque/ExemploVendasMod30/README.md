# Módulo 30 — JDBC no projeto de vendas

A base deste exercício é o [ExemploVendasMod30 do professor Rodrigo Pires](https://github.com/digaomilleniun/backend-java-ebac/tree/a841df3ca36f5ba0878c6ca0338e63ccc072b815/mod30/ExemploVendasMod30).

- Cliente ganhou o campo `email`, associado a `tb_cliente.email`.
- Produto ganhou o campo `categoria`, associado a `tb_produto.categoria`.
- Os DAOs gravam os campos no cadastro e na alteração. As consultas de clientes, produtos e vendas recuperam os novos valores.

## Executar os testes

Use Java 17, Maven e um banco PostgreSQL vazio dedicado aos testes. A suíte da aula cadastra e exclui registros.

Configure as variáveis `JDBC_URL`, `JDBC_USER` e `JDBC_PASSWORD` com as credenciais desse banco e, na pasta do projeto, execute:

```sh
psql -X -v ON_ERROR_STOP=1 -h localhost -p 15432 -U postgres -d vendas_online_2 -f exemplos.sql
mvn test
```

O endereço padrão da aplicação é `jdbc:postgresql://localhost:15432/vendas_online_2`. Para usar outra porta, ajuste o comando `psql` e a variável `JDBC_URL`.

`NovosCamposTest` verifica a gravação e a alteração de cada campo pelas consultas do DAO. Se estiver reaproveitando uma base da aula, basta acrescentar as colunas `email VARCHAR(120)` em `tb_cliente` e `categoria VARCHAR(60)` em `tb_produto`.

# Módulo 30 — novos campos e estoque

A transcrição deixa os campos adicionais a critério do aluno. Este projeto escolhe `telefone` para Cliente e `descricao` para Produto, e persiste ambos em INSERT, busca e UPDATE. O teste JUnit valida os valores dos dois campos.

O desafio opcional associa um estoque a cada produto. O cadastro aceita uma quantidade inicial, as entradas acumulam quantidades e `VendaDAO.registrar` grava a venda e baixa o saldo na mesma transação. Uma falha em qualquer item desfaz a venda e todas as baixas. O item preserva o preço da compra.

A base da aula já separa os DAOs de Cliente, Produto e Venda, com um DAO genérico que usa anotações. Esta implementação aplica o mesmo roteiro funcional com consultas JDBC explícitas. [Exemplo do módulo 30](https://github.com/digaomilleniun/backend-java-ebac/tree/main/mod30/ExemploVendasMod30)

Execute `mvn test` com H2 em memória ou forneça `DB_URL`, `DB_USER` e `DB_PASSWORD` para rodar a mesma suíte com PostgreSQL. Cada teste aplica `src/main/resources/schema.sql` em um schema separado e o remove no fim. Em uma base de exercícios criada pela revisão anterior, aplique apenas as novas declarações de `venda` e `item_venda` do script.

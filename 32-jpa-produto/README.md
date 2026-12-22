# Módulo 32 — Produto com JPA

O Hibernate gera a tabela `produto`; o teste grava e lê ID, nome e preço.

Com JDK 17 e Maven, rode `mvn test` para executar o teste com H2. Para conferir a criação das tabelas no PostgreSQL, use um banco de exercícios dedicado e rode o mesmo teste com `DB_URL`, `DB_USER` e `DB_PASSWORD` configurados. As operações de dados do teste são revertidas no fim.

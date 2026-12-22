# Módulo 35 — Projeto 4: vendas com JPA

O Projeto 4 retoma o domínio de vendas do módulo 30 e usa JPA para persistir clientes, produtos e vendas. `CadastroJpa` reaproveita as operações de cadastro, atualização, busca, listagem e exclusão para Cliente e Produto. `Vendas` permite iniciar, consultar com itens, finalizar e cancelar uma venda em aberto. O fechamento baixa o estoque em uma transação e preserva o preço registrado em cada item.

Com Java 17 e Maven, rode `mvn test` para criar o banco H2 e validar a persistência e a consulta da venda. Para usar PostgreSQL, aponte `DB_URL`, `DB_USER` e `DB_PASSWORD` para um banco de exercícios dedicado. A verificação nesse modo cria tabelas e grava dados fictícios.

O padrão de DAO genérico e o ciclo de venda foram conferidos no exemplo de aula. Esta implementação usa Jakarta Persistence com Hibernate 6 e mantém a baixa de estoque incorporada no módulo anterior. [Exemplo do Projeto 4](https://github.com/digaomilleniun/backend-java-ebac/tree/main/mod35/ExemploVendasMod35)

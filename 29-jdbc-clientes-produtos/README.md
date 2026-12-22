# Módulo 29 — JDBC Clientes e Produtos

A transcrição confirma: completar Cliente com buscar todos e atualizar; criar Produto e seu DAO com cadastrar, atualizar, buscar, buscar todos e excluir; publicar como Módulo 29 no GitHub. Os DAOs usam PreparedStatement e try-with-resources.

O projeto autônomo está em `src/main/java` e o schema em `src/main/resources/schema.sql`. Configure `DB_URL`, `DB_USER` e `DB_PASSWORD` para um PostgreSQL local.

O exemplo de aula já cadastra, consulta e exclui clientes. Esta implementação acrescenta a listagem e a atualização de clientes e oferece as cinco operações no contrato `IProdutoDAO`. A consulta usa o ID numérico gerado pelo banco, enquanto o exemplo do professor usa o código textual do cliente. [Exemplo JDBC Alunos](https://github.com/digaomilleniun/backend-java-ebac/tree/main/mod29/ExemplosJDBCAlunos)

O teste remoto aplica o schema no PostgreSQL 16 e exercita cadastro, atualização, consulta, listagem e exclusão para as duas entidades.

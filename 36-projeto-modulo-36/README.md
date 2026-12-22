# Módulo 36 — Testes de integração

O projeto de vendas continua os testes de persistência, total, atualização de estoque, entradas inválidas e rollback. O repositório de clientes usa a unidade de persistência indicada para gravar, consultar e excluir dados de duas bases PostgreSQL e uma base MySQL. O exemplo separado em [postgres-mongo](postgres-mongo/) usa Spring Data para gravar clientes no PostgreSQL e pedidos com itens no MongoDB.

## Projeto de vendas

Com Java 17 e Maven, execute `mvn test` para rodar a suíte de vendas com H2. Para as suítes com bases reais, configure as variáveis abaixo e rode o mesmo comando em bancos dedicados ao exercício, pois o Hibernate pode criar ou atualizar tabelas.

| Variáveis | Base exercitada |
| --- | --- |
| `DB_URL`, `DB_USER` e `DB_PASSWORD` | PostgreSQL principal. |
| `DB2_URL` | PostgreSQL secundário com as mesmas credenciais. |
| `MYSQL_URL`, `MYSQL_USER` e `MYSQL_PASSWORD` | MySQL. O teste das três bases usa também as duas URLs PostgreSQL. |

## PostgreSQL e MongoDB

Em `postgres-mongo`, configure `DB_URL`, `DB_USER`, `DB_PASSWORD` e `MONGO_URI`. Rode `mvn test` nessa pasta ou `mvn -f postgres-mongo/pom.xml test` na pasta do módulo. O teste salva, lê e remove os registros de exemplo nos dois bancos.

O código é uma implementação própria com base no que as aulas demonstram. O [resumo do enunciado](requisitos-confirmados-lms.md) aponta as aulas consultadas.

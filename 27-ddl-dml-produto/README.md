# Módulo 27 — DDL e DML em PostgreSQL

O script cria e altera uma tabela temporária de produtos. Em seguida, insere, atualiza e exclui um registro e confirma a remoção da tabela.

## Executar

```sh
psql -X -a -v ON_ERROR_STOP=1 -U postgres -d ebac -f produto.sql
```

## Evidência

[Captura da execução no PostgreSQL 16](execucao-postgresql.png). O registro mostra as colunas antes e depois do ALTER TABLE, o preço atualizado para 21,50, zero linhas restantes e a confirmação de que a tabela foi removida.

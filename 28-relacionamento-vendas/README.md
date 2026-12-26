# Módulo 28 — Relacionamento de vendas

A venda pertence a um cliente. A tabela de itens liga a venda aos produtos e registra a quantidade e o preço unitário. As tabelas temporárias são removidas ao concluir a transação.

## Executar

```sh
psql -X -a -v ON_ERROR_STOP=1 -U postgres -d ebac -f schema.sql
```

## Evidência

[Captura da execução no PostgreSQL 16](execucao-postgresql.png). O registro mostra a criação das tabelas, a consulta dos dois itens da compra de Ana e o total de 119,90.

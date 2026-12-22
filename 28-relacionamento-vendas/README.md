# Módulo 28 — Relacionamento de vendas

```powershell
psql -X -v ON_ERROR_STOP=1 -U postgres -d ebac -f schema.sql
```

A venda pertence a um cliente. A tabela de itens relaciona a venda aos produtos e guarda quantidade e preço unitário. No PostgreSQL 16, a consulta mostrou dois itens da compra de Ana e o total de 119,90. As tabelas temporárias são removidas no fim da transação. O artefato inclui `28-sql.txt` e a captura `28-registro.png` do registro do runner. [Evidências](https://github.com/lucasouzadev/maquina_virtual/actions/runs/49701971763/artifacts/16955801448)

# Módulo 27 — DDL e DML em PostgreSQL

Execute o exercício em uma conexão PostgreSQL de laboratório.

```powershell
psql -X -v ON_ERROR_STOP=1 -U postgres -d ebac -f produto.sql
```

A tabela é temporária. A execução no PostgreSQL 16 mostrou as colunas antes e depois do `ALTER TABLE`, exibiu as linhas afetadas e confirmou zero linhas restantes e `tabela_removida = t`. O artefato inclui `27-sql.txt` e a captura `27-registro.png` do registro do runner. [Evidências](https://github.com/lucasouzadev/maquina_virtual/actions/runs/49701971763/artifacts/16955801448)

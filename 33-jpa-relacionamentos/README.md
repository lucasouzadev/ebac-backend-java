# Módulo 33 — Relacionamentos JPA

Cada carro pertence a uma marca (N:1), tem um documento exclusivo (1:1) e pode compartilhar acessórios (N:N). O teste recarrega dois carros e confere os três vínculos.

Com JDK 17 e Maven, rode `mvn test` para executar o teste com H2. Para conferir a criação das tabelas no PostgreSQL, use um banco de exercícios dedicado e rode o mesmo teste com `DB_URL`, `DB_USER` e `DB_PASSWORD` configurados. As operações de dados do teste são revertidas no fim.

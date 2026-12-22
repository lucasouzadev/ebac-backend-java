# Módulo 38 — Cadastro com JSF, JPA e PostgreSQL

A página JSF cadastra clientes e exibe os registros. O controller recebe o formulário, o service valida os dados e o repositório usa JPA/Hibernate para gravar e consultar o PostgreSQL. O e-mail é único.

## Rodar no Tomcat

1. Crie um banco de exercícios `ebac_jsf` no PostgreSQL. Configure `DB_URL`, `DB_USER` e `DB_PASSWORD` no ambiente que iniciará o Tomcat.
2. Com JDK 17 e Maven, execute `mvn clean package`.
3. Copie `target/cadastro-jsf.war` para o diretório `webapps` do Tomcat 10.1 e inicie o servidor.
4. Abra `http://localhost:8080/cadastro-jsf/`. Cadastre um cliente, recarregue a página e confira a persistência na lista. Tente cadastrar o mesmo e-mail para conferir a mensagem de duplicidade.

As versões escolhidas são Jakarta Faces 4, Weld 5 e Tomcat 10.1. Execute contra um banco dedicado porque o Hibernate cria e ajusta o schema usado no exercício.

No runner Linux, o cadastro foi testado em Chromium com Tomcat 10.1 e PostgreSQL 16. O cliente apareceu na lista depois de reabrir a página e o mesmo e-mail foi rejeitado na segunda tentativa. Uma consulta direta confirmou um único registro no banco. A captura está em `38-jsf.png`. [Evidências](https://github.com/lucasouzadev/maquina_virtual/actions/runs/49701971763/artifacts/16955801448)

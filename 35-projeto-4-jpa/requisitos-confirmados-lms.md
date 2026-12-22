# Módulo 35 — requisitos confirmados pela transcrição

A introdução usa o projeto de vendas do módulo 30, no qual clientes, produtos e vendas eram gravados com JDBC. Na aula, o tutor duplica esse projeto e migra a camada de persistência para JPA. A tarefa pede versionar o Projeto 4 para avaliação dessa troca. [Introdução](https://lms.ebaconline.com.br/lesson/1ca5081b-4b7b-43da-94ca-77002c84010c) · [Exercício](https://lms.ebaconline.com.br/lesson/4088c2fe-fb5e-4b15-8fdd-394792688e99)

Os fontes do Projeto 4 confirmam um DAO JPA genérico para cadastros e operações próprias para consultar os itens, finalizar e cancelar vendas. Este projeto reproduz essas operações com Jakarta Persistence e acrescenta a baixa transacional no fechamento. [Fontes do Projeto 4](https://github.com/digaomilleniun/backend-java-ebac/tree/main/mod35/ExemploVendasMod35)

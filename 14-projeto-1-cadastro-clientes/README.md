# Módulo 14 — Projeto 1: cadastro de clientes

Cadastro de clientes com interface Java Swing. É possível cadastrar, buscar, editar e excluir pelo CPF. A tabela lista os clientes cadastrados e permite selecionar um registro para edição.

## Como executar

É necessário um JDK 17 ou mais recente. Na pasta do módulo, execute:

```text
javac -encoding UTF-8 -d out src/main/java/br/com/ebac/projeto1/*.java
java -cp out br.com.ebac.projeto1.CadastroClientes
```

Preencha o CPF, o nome e o e-mail e clique em **Cadastrar**. Para alterar ou excluir um cliente, selecione a linha na tabela ou busque pelo CPF. Os dados ficam em memória enquanto a janela está aberta.

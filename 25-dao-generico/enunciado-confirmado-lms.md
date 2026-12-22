# Enunciado confirmado no LMS — Módulo 25

Fonte: página da tarefa **Exercício**, LMS EBAC, consultada no curso do aluno em 08/12/2026.

O projeto deve ser commitado no GitHub pessoal e o link enviado pela plataforma. Requisitos confirmados na página:

- `Cliente` com `@TipoChave("getCpf")` e `Produto` com `@TipoChave("getCodigo")`.
- `ClienteDAO` e `ProdutoDAO` com `getTipoClasse()` correto e `atualizarDados()` implementado.
- `ClienteService.buscarPorCpf()` e `ProdutoService.buscarPorCodigo()` delegando a `dao.consultar()`.
- `GenericDAO` inicializando o mapa interno por classe no construtor.
- Sem `@TipoChave`, `getChave()` deve lançar `TipoChaveNaoEncontradaException`.
- Os testes devem usar os DAOs concretos; mocks com respostas fixas podem ocultar erros.
- Executar e aprovar os testes JUnit antes do commit.

A implementação nesta pasta é autônoma e usa armazenamento em memória para demonstrar o requisito do mapa por classe. O LMS não expôs os fontes da aula nesta página, então a integração com o projeto-base original ainda precisa ser comparada antes da entrega.

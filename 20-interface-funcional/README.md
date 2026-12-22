# Módulo 20 — Interface funcional

Uma interface funcional tem exatamente um método abstrato (SAM, *single abstract method*). Métodos `default` e `static` não contam como métodos abstratos; métodos abstratos herdados de `Object` também não mudam essa regra. A anotação `@FunctionalInterface` é opcional, mas pede ao compilador que verifique essa condição. Uma interface funcional pode ser implementada por uma classe anônima ou por uma expressão lambda, como `Runnable` ou `Predicate<T>`.

## Entrega

Pesquisa: identificar interface funcional.

Este projeto foi organizado a partir do resumo fornecido em catalogo_exercicios_ebac.txt. Confirme enunciado e nomes exigidos no LMS antes de enviar. Itens que pedem capturas ou publicação no GitHub devem ser concluídos pelo titular da conta.


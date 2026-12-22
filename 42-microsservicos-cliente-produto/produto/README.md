# Microsserviço Produto

Requer JDK 17 e Maven. Rode `mvn spring-boot:run` nesta pasta. A API atende em `http://localhost:8082/produtos`; ajuste `PORT` se necessário.

| Método | Caminho | Resultado |
| --- | --- | --- |
| POST | `/produtos` | Cadastro com retorno 201 e endereço do recurso |
| PUT | `/produtos/{id}` | Alteração com retorno 200 ou 404 |
| GET | `/produtos/{id}` | Pesquisa por ID |
| GET | `/produtos?nome=...` | Lista completa ou busca por nome |

Corpo JSON de cadastro e alteração:

```json
{"nome":"Caderno","preco":19.90}
```

O armazenamento é independente e em memória. Reiniciar o serviço limpa seus registros.

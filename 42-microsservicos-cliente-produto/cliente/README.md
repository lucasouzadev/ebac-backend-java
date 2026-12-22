# Microsserviço Cliente

Requer JDK 17 e Maven. Rode `mvn spring-boot:run` nesta pasta. A API atende em `http://localhost:8081/clientes`; ajuste `PORT` se necessário.

| Método | Caminho | Resultado |
| --- | --- | --- |
| POST | `/clientes` | Cadastro com retorno 201 e endereço do recurso |
| PUT | `/clientes/{id}` | Alteração com retorno 200 ou 404 |
| GET | `/clientes/{id}` | Pesquisa por ID |
| GET | `/clientes?nome=...` | Lista completa ou busca por nome |

Corpo JSON de cadastro e alteração:

```json
{"nome":"Ana","email":"ana@example.com"}
```

O armazenamento é independente e em memória. Reiniciar o serviço limpa seus registros.

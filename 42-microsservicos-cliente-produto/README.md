# Módulo 42 — Microsserviços de clientes e produtos

São dois projetos Maven independentes. Execute `mvn spring-boot:run` em cada pasta, em terminais separados.

| Serviço | Acesso local | Código e exemplos |
| --- | --- | --- |
| Cliente | `http://localhost:8081/clientes` | [cliente](cliente/README.md) |
| Produto | `http://localhost:8082/produtos` | [produto](produto/README.md) |

Cada serviço pode ser compilado, iniciado ou interrompido de forma independente.

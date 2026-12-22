# Módulo 40 — API Spring Boot

Com JDK 17 e Maven, rode `mvn spring-boot:run` nesta pasta.

```powershell
curl.exe -H "Content-Type: text/plain" -d "Caderno" http://localhost:8080/produtos
curl.exe http://localhost:8080/produtos
curl.exe -X PUT -H "Content-Type: text/plain" -d "Caneta" http://localhost:8080/produtos/1
curl.exe -X DELETE http://localhost:8080/produtos/1
```

A API guarda os produtos em memória durante a execução.

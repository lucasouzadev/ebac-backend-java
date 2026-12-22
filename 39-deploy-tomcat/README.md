# Módulo 39 — Deploy de WAR no Tomcat

A aplicação web é independente do PostgreSQL. Com JDK 17, Maven e Tomcat 10.1:

1. Execute `mvn clean package` e copie `target/modulo39.war` para `webapps` do Tomcat.
2. Inicie o servidor com `bin\catalina.bat run` no Windows ou `bin/catalina.sh run` no Linux/macOS.
3. Acesse `http://localhost:8080/modulo39/` e confira a página.

Para a validação local, empacotei o WAR com o JDK e carreguei a aplicação no Tomcat 10.1.19 incorporado. O [registro HTTP](evidencias/http.txt) informa o endereço e o status 200. A [captura da página](evidencias/tomcat.png) mostra o conteúdo servido pelo WAR.

O runner Linux também empacotou o WAR com Maven e publicou no Tomcat 10.1. A página respondeu com HTTP 200 e foi capturada em Chromium. A captura remota está em `39-tomcat.png`. [Evidências](https://github.com/lucasouzadev/maquina_virtual/actions/runs/49701971763/artifacts/16955801448)

[Documentação de implantação do Tomcat 10.1](https://tomcat.apache.org/tomcat-10.1-doc/deployer-howto.html)

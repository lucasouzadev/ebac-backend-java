# Módulo 37 — Projeto Maven com bibliotecas

A demonstração usa **Apache Commons Lang** para formatar um texto e **Apache Commons Codec** para calcular seu SHA-256. Ambas as dependências estão declaradas no POM.

```text
mvn compile
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java -Dexec.mainClass=DemoBiblioteca
```

Os artefatos estão catalogados no [Maven Central](https://central.sonatype.com/).

# Módulo 3 — Distribuições do JDK

O JDK contém o compilador `javac`, o ambiente de execução `java` e ferramentas de desenvolvimento. Eclipse Temurin (Adoptium), Amazon Corretto e Microsoft Build of OpenJDK são distribuições baseadas no OpenJDK. Cada fornecedor mantém seus pacotes, atualizações e plataformas suportadas.

Usei o **Microsoft Build of OpenJDK 17** já instalado neste computador. No PowerShell, o script seleciona essa instalação com `JAVA_HOME`, ajusta o `PATH` da sessão e executa os comandos de verificação.

```powershell
.\verificar-jdk.ps1
```

O resultado no Windows consta em [java-version.txt](java-version.txt). No laboratório Linux, a instalação do Microsoft OpenJDK 17.0.19 foi feita a partir do arquivo oficial da Microsoft. O job registra seu download e sua extração. O artefato contém `03-jdk.txt` e a captura `03-registro.png` com as versões verificadas. [Instalação do JDK](https://github.com/lucasouzadev/maquina_virtual/actions/runs/49701971763/job/153101271079) · [Evidências](https://github.com/lucasouzadev/maquina_virtual/actions/runs/49701971763/artifacts/16955801448)

- [Eclipse Temurin](https://adoptium.net/temurin/)
- [Amazon Corretto](https://aws.amazon.com/corretto/)
- [Microsoft Build of OpenJDK](https://learn.microsoft.com/java/openjdk/)

@echo off
echo Compilando projeto Spring Boot com Kotlin...

REM Configurar JAVA_HOME
set JAVA_HOME=C:\Program Files\Java\jre-1.8

REM Tentar compilar usando javac diretamente
echo Tentando compilar com javac...
javac -version

REM Se o Maven wrapper não funcionar, vamos tentar uma abordagem diferente
echo.
echo Para resolver o problema do Kotlin, você tem algumas opções:
echo.
echo 1. INSTALAR JAVA 17+ (Recomendado):
echo    - Baixe o OpenJDK 17 ou superior
echo    - Configure JAVA_HOME para apontar para o JDK
echo    - Execute: .\mvnw.cmd clean compile
echo.
echo 2. USAR IDE (IntelliJ IDEA ou Eclipse):
echo    - Abra o projeto na IDE
echo    - A IDE irá compilar automaticamente
echo.
echo 3. INSTALAR MAVEN GLOBALMENTE:
echo    - Baixe o Maven do site oficial
echo    - Adicione ao PATH do sistema
echo    - Execute: mvn clean compile
echo.
echo 4. USAR GRADLE (Alternativa):
echo    - Crie um build.gradle
echo    - Execute: gradle build
echo.
pause

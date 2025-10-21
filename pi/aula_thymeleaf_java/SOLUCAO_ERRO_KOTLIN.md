# Solução para Erro de Kotlin/Java

## Problema Identificado
O erro `java.lang.IllegalArgumentException: 25` ocorre devido a incompatibilidade entre:
- **Java 8** instalado no sistema
- **Spring Boot 3.2.0** que requer **Java 17+**
- **Kotlin 1.9.20** que tem problemas com Java 8

## Soluções Disponíveis

### ✅ Solução 1: Atualizar para Java 17+ (RECOMENDADO)

1. **Baixar Java 17 ou superior:**
   - [OpenJDK 17](https://adoptium.net/temurin/releases/?version=17)
   - [Oracle JDK 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)

2. **Instalar e configurar:**
   ```cmd
   # Verificar instalação
   java -version
   
   # Configurar JAVA_HOME
   set JAVA_HOME=C:\Program Files\Java\jdk-17
   set PATH=%JAVA_HOME%\bin;%PATH%
   ```

3. **Compilar o projeto:**
   ```cmd
   .\mvnw.cmd clean compile
   ```

### ✅ Solução 2: Usar IDE (Mais Fácil)

1. **IntelliJ IDEA:**
   - Abra o projeto
   - Configure o JDK 17+ nas configurações
   - Execute a aplicação diretamente

2. **Eclipse/STS:**
   - Importe como projeto Maven
   - Configure o JDK 17+
   - Execute como Spring Boot App

### ✅ Solução 3: Downgrade do Spring Boot (Alternativa)

O projeto já foi configurado para usar:
- **Spring Boot 2.7.18** (compatível com Java 8)
- **Kotlin 1.8.22** (compatível com Java 8)

Para usar esta configuração:
```cmd
# Limpar cache
.\mvnw.cmd clean

# Compilar
.\mvnw.cmd compile

# Executar
.\mvnw.cmd spring-boot:run
```

### ✅ Solução 4: Instalar Maven Globalmente

1. **Baixar Maven:**
   - [Apache Maven](https://maven.apache.org/download.cgi)

2. **Configurar:**
   ```cmd
   # Adicionar ao PATH
   set MAVEN_HOME=C:\apache-maven-3.9.5
   set PATH=%MAVEN_HOME%\bin;%PATH%
   
   # Verificar
   mvn -version
   ```

3. **Compilar:**
   ```cmd
   mvn clean compile
   mvn spring-boot:run
   ```

## Configurações Atualizadas

### pom.xml (Já Atualizado)
```xml
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>2.7.18</version>
</parent>

<properties>
    <java.version>1.8</java.version>
    <kotlin.version>1.8.22</kotlin.version>
</properties>
```

## Testando a Solução

1. **Verificar Java:**
   ```cmd
   java -version
   ```

2. **Compilar projeto:**
   ```cmd
   .\mvnw.cmd clean compile
   ```

3. **Executar aplicação:**
   ```cmd
   .\mvnw.cmd spring-boot:run
   ```

4. **Acessar aplicação:**
   - http://localhost:8080/orcamentos
   - http://localhost:8080/usuarios
   - http://localhost:8080/orcamentos/database

## Próximos Passos

1. Escolha uma das soluções acima
2. Execute os comandos de teste
3. Se ainda houver problemas, verifique:
   - Versão do Java instalada
   - Configuração do JAVA_HOME
   - Permissões de arquivo
   - Conectividade de rede (para download de dependências)

## Contato

Se o problema persistir, verifique:
- Logs de erro completos
- Versão do sistema operacional
- Antivírus bloqueando downloads
- Proxy corporativo

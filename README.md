# Audit Log Demo

A small Spring Boot project scaffold, set up as the base for an upcoming Audit Log feature.

## Tech Stack

- Java 21
- Spring Boot 3.3.4
- Spring Web
- Spring Data JPA
- H2 Database (in-memory)
- Maven (with Maven Wrapper)

## Project Structure

```
src/main/java/com/coditas/auditlogdemo/
├── AuditLogDemoApplication.java   # Application entry point
├── config/                        # Configuration classes
├── controller/                    # REST controllers
├── service/                       # Business logic
├── repository/                    # Spring Data JPA repositories
├── model/                         # JPA entities
├── dto/                           # Data transfer objects
└── exception/                     # Custom exceptions / handlers
```

No audit log functionality has been implemented yet — this repository currently contains only the base project setup.

## Prerequisites

- JDK 21 installed (`JAVA_HOME` pointing to it)
- No local Maven installation is required — the project uses the Maven Wrapper.

## Running the project

Use the Maven Wrapper included in the project instead of a locally installed Maven.

**Windows (cmd/PowerShell):**

```bash
mvnw.cmd spring-boot:run
```

**macOS/Linux/Git Bash:**

```bash
./mvnw spring-boot:run
```

The application starts on [http://localhost:8080](http://localhost:8080).

## Building the project

```bash
mvnw.cmd clean package
```

This produces an executable JAR under `target/`, which can be run with:

```bash
java -jar target/audit-log-demo-0.0.1-SNAPSHOT.jar
```

## Running tests

```bash
mvnw.cmd test
```

## H2 Database Console

The H2 in-memory database console is enabled for local development/debugging:

- URL: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
- JDBC URL: `jdbc:h2:mem:auditlogdemo`
- Username: `sa`
- Password: *(leave blank)*

## Configuration

Application configuration lives in `src/main/resources/application.properties`, including the H2 datasource, JPA/Hibernate settings, and server port (default `8080`).

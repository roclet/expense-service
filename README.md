# expense-service

A Spring Boot microservice for managing expenses.

## Tech Stack

- **Language**: Java 17+
- **Framework**: Spring Boot 3.x
- **Build Tool**: Maven
- **Database**: PostgreSQL
- **Cache**: Redis

## Prerequisites

- JDK 17+
- Maven 3.6+
- PostgreSQL 12+
- Redis 6+

## Getting Started

### Build

```bash
mvn clean package
```

### Run

```bash
mvn spring-boot:run
```

Or run the JAR directly:

```bash
java -jar target/expense-service-*.jar
```

### Run with a specific profile

```bash
java -Dspring.profiles.active=sit -jar target/expense-service-*.jar
```

## Configuration

| Property | Description | Default |
|---|---|---|
| `server.port` | HTTP port | `8080` |
| `spring.datasource.url` | PostgreSQL connection URL | — |
| `spring.redis.host` | Redis host | `localhost` |

Spring profiles available: `default` (local), `sit`, `prod`.

## API Documentation

Once running, the OpenAPI docs are available at:

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## Health Check

```
GET http://localhost:8080/actuator/health
```

## Testing

```bash
mvn test
```

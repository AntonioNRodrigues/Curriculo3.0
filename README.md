# Curriculo3.0

Personal CV and portfolio of António Rodrigues, rebuilt with a modern Java stack.

## Stack

- Java 25
- Maven
- Spring Boot 4.1.1
- Spring MVC + Thymeleaf
- Spring Data JPA
- Spring Security (CSRF protection, permissive authorization)
- H2 (default, in-memory) with an optional PostgreSQL profile
- Actuator (health endpoint)

## Run

```bash
./mvnw spring-boot:run
```

Then open http://localhost:8080.

### PostgreSQL profile

```bash
SPRING_PROFILES_ACTIVE=postgres DB_URL=jdbc:postgresql://localhost:5432/curriculo \
  DB_USERNAME=curriculo DB_PASSWORD=curriculo ./mvnw spring-boot:run
```

## Test

```bash
./mvnw test
```

## Endpoints

- `/` home
- `/cv` curriculum (query params: `eduSort`, `eduOrder`, `expSort`, `expOrder`)
- `/about`
- `/projects`
- `/projects/{slug}` project detail and comments
- `/api/cv`, `/api/projects`, `/api/projects/{slug}/comments`
- `/actuator/health`

## Notes

The previous JSP/Servlet/Ant implementation is preserved in the Git history. This version keeps the original content and structure, adds validation, tests, and a responsive UI.

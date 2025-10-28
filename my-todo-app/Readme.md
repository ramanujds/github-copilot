# MyTodoApp

A simple task management REST API built with Java, Spring Boot, and Maven. It exposes endpoints to create, read, update, and delete tasks.

## Tech Stack
- Java 17+
- Spring Boot
- Maven
- SQL database (e.g., H2, PostgreSQL, MySQL)

## Installation

1. Prerequisites:
   - JDK 17+
   - Maven 3.9+
2. Clone and build:
   - `git clone <your-repo-url>`
   - `cd <project-dir>`
   - `mvn clean package`
3. Run:
   - `mvn spring-boot:run`
   - or `java -jar target/*-SNAPSHOT.jar`

Optional config in `src/main/resources/application.properties`:
```properties
# Example H2 (in‑memory) dev setup
spring.datasource.url=jdbc:h2:mem:todo;MODE=PostgreSQL;DB_CLOSE_DELAY=-1
spring.datasource.driver-class-name=org.h2.Driver
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
```

For an external DB, set:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/todo
spring.datasource.username=todo
spring.datasource.password=secret
spring.jpa.hibernate.ddl-auto=validate
```

## Usage

Base URL: `http://localhost:8080`

Example entity shape:
```json
{
  "id": 1,
  "name": "Buy milk"
}
```

### cURL examples

- List all tasks
```bash
curl -s http://localhost:8080/tasks
```

- Get a task by id
```bash
curl -s http://localhost:8080/tasks/1
```

- Create a task
```bash
curl -s -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"name":"Buy milk"}'
```

- Update a task
```bash
curl -s -X PUT http://localhost:8080/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Buy oat milk"}'
```

- Delete a task
```bash
curl -s -X DELETE http://localhost:8080/tasks/1 -i
```

## API Endpoints

- GET `/tasks`
    - 200 OK, returns `[\{ "id": number, "name": string \}, ...]`
- GET `/tasks/{id}`
    - 200 OK, returns a task
    - 404 Not Found if missing
- POST `/tasks`
    - Body: `\{ "name": "..." \}`
    - 201 Created, returns created task
    - 400 Bad Request on invalid payload
- PUT `/tasks/{id}`
    - Body: `\{ "name": "..." \}`
    - 200 OK, returns updated task
    - 404 Not Found if missing
- DELETE `/tasks/{id}`
    - 204 No Content on success
    - 404 Not Found if missing

## Development

- Run tests: `mvn test`
- Recommended IDE: IntelliJ IDEA

## Test Report

This section summarizes the latest Maven test run executed via `mvn test`.

- Date/time: 2025-10-28 (local)
- Java: 17+ (build ran on OpenJDK 24)
- Test framework: JUnit Jupiter (Surefire)

Suites executed:
- com.rds.mytodoapp.service.TaskServiceTest — 15 tests, 0 failures, 0 errors, 0 skipped
- com.rds.mytodoapp.api.TaskControllerTest — 9 tests, 0 failures, 0 errors, 0 skipped

Totals:
- Tests run: 24
- Failures: 0
- Errors: 0
- Skipped: 0

Artifacts:
- XML reports: `target/surefire-reports/TEST-com.rds.mytodoapp.service.TaskServiceTest.xml`, `target/surefire-reports/TEST-com.rds.mytodoapp.api.TaskControllerTest.xml`
- Console logs: `target/surefire-reports/com.rds.mytodoapp.service.TaskServiceTest.txt`, `target/surefire-reports/com.rds.mytodoapp.api.TaskControllerTest.txt`

Re-run tests locally:
```bash
mvn -q -DskipTests=false test
```

Notes:
- Controller tests are run with standalone MockMvc and the global exception handler to assert HTTP status codes for both success and error paths.
- Service tests mock the repository to validate exception handling and state updates.

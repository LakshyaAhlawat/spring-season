# Course API (checkpoint 1)

A small REST API for managing courses, built with Spring Boot. It brings together the lessons in `01-spring-core`: dependency injection, JSON over HTTP, and separate controller, service and repository layers.

Courses are kept in memory, so changes are lost when the app stops. Three sample courses are added each time it starts.

## Run it

You need Java 21. Maven is downloaded by the wrapper.

```bash
./mvnw spring-boot:run
```

On Windows PowerShell, use `.\mvnw.cmd spring-boot:run`. The API is then at http://localhost:8080/courses.

## Endpoints

| Method | Path | What it does | Success |
|---|---|---|---|
| GET | `/courses` | List courses, sorted by id | 200 |
| GET | `/courses?title=data&credits=3` | Filter by part of the title, by credits, or both | 200 |
| GET | `/courses/{id}` | Get one course | 200 |
| GET | `/courses/count` | Count courses | 200 |
| POST | `/courses` | Create a course | 201, with a `Location` header |
| PUT | `/courses/{id}` | Replace a course | 200 |
| DELETE | `/courses/{id}` | Delete a course | 204 |

Create a course:

```bash
curl -i -X POST http://localhost:8080/courses \
  -H "Content-Type: application/json" \
  -d '{"code":"PHY101","title":"Physics","credits":3}'
```

```json
{"id":4,"code":"PHY101","title":"Physics","credits":3}
```

## Rules

- **Code:** required, 2 to 4 letters followed by exactly 3 digits, such as `CSE201`. Saved in uppercase, and must be unique.
- **Title:** required. Spaces at the start and end are removed.
- **Credits:** required, from 1 to 5.

| Status | When |
|---|---|
| 400 | The input breaks a rule, the JSON is invalid, or an id or credits value is not a number |
| 404 | No course has that id |
| 409 | Another course already uses that code |

## Request ids and logs

Every response has an `X-Request-Id` header. Send your own and it is returned unchanged; otherwise one is created. The id appears on each log line for that request, in the console and in `logs/app.log`.

## Test it

```bash
./mvnw test
```

This checks that the app starts. To test every endpoint, start the app, then run this in a second terminal (Git Bash on Windows):

```bash
bash acceptance.sh
```

The script deletes the courses it creates and exits with an error if any check fails. To test another address, pass it in: `bash acceptance.sh http://localhost:9090`.

## Code layout

| Class | Job |
|---|---|
| `CourseController` | Maps HTTP requests to service calls |
| `CourseService` | Validation, duplicate checks and filtering |
| `CourseRepository`, `InMemoryCourseRepository` | Storage |
| `CourseDataSeeder` | Adds the sample courses at startup |
| `RequestIdFilter` | Request ids and one log line per request |

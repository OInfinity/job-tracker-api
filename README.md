# Job Tracker API

A REST API for tracking job applications. Users can register, log in, and manage their own job applications with JWT authentication.

Built as a junior backend portfolio project using Spring Boot.

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Web (REST)
- Spring Security + JWT
- Spring Data JPA
- H2 Database (development)
- Maven

## Features

- User registration and login
- JWT-based authentication
- Password hashing with BCrypt
- CRUD for job applications
- Filter jobs by status (`APPLIED`, `INTERVIEW`, `REJECTED`, `OFFER`)
- Users can only access their own data
- Input validation and consistent API error responses

## Architecture

Simple layered structure:

```
Controller → Service → Repository → Database
```

| Package     | Responsibility                          |
|-------------|-----------------------------------------|
| `controller`| REST endpoints                          |
| `service`   | Business logic                          |
| `repository`| Database access                         |
| `model`     | JPA entities                            |
| `dto`       | Request/response objects                |
| `security`  | JWT filter and security configuration   |
| `exception` | Global error handling                   |

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Run locally

```bash
git clone <your-repo-url>
cd Job_Tracker_API
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

H2 console (development only): `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:jobtracker`
- Username: `sa`
- Password: *(leave empty)*

## API Examples

All responses follow this format:

```json
{
  "success": true,
  "message": "...",
  "data": { }
}
```

### Register

```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Alex\",\"email\":\"alex@example.com\",\"password\":\"password123\"}"
```

### Login

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d "{\"email\":\"alex@example.com\",\"password\":\"password123\"}"
```

Copy the `token` from `data.token` in the response.

### Create a job

```bash
curl -X POST http://localhost:8080/jobs \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <your-token>" \
  -d "{\"companyName\":\"Google\",\"positionTitle\":\"Backend Intern\",\"status\":\"APPLIED\",\"appliedDate\":\"2026-07-01T10:00:00\",\"notes\":\"Applied via careers page\"}"
```

### Get all jobs (optional filter)

```bash
curl http://localhost:8080/jobs \
  -H "Authorization: Bearer <your-token>"

curl "http://localhost:8080/jobs?status=APPLIED" \
  -H "Authorization: Bearer <your-token>"
```

## Endpoints

| Method | Endpoint        | Auth | Description              |
|--------|-----------------|------|--------------------------|
| POST   | `/auth/register`| No   | Register a new user      |
| POST   | `/auth/login`   | No   | Login and get JWT token  |
| POST   | `/jobs`         | Yes  | Create a job application |
| GET    | `/jobs`         | Yes  | List user's jobs         |
| GET    | `/jobs?status=` | Yes  | Filter by status         |
| GET    | `/jobs/{id}`    | Yes  | Get one job              |
| PUT    | `/jobs/{id}`    | Yes  | Update a job             |
| DELETE | `/jobs/{id}`    | Yes  | Delete a job             |

## Configuration

Settings are in `src/main/resources/application.properties`:

| Property        | Description                                      |
|-----------------|--------------------------------------------------|
| `jwt.secret`    | Secret key for signing tokens (change in production) |
| `jwt.expiration`| Token lifetime in milliseconds (default: 24h)    |
| H2 settings     | In-memory database for local development         |

## Project Structure

```
src/main/java/com/jobtracker/
├── controller/     # REST API endpoints
├── service/        # Business logic
├── repository/     # JPA repositories
├── model/          # Entities and enums
├── dto/            # Request/response DTOs
├── security/       # JWT and Spring Security
└── exception/      # Error handling
```

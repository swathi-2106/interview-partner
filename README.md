# AI Interview Practice Partner

A Spring Boot and vanilla JavaScript application for practicing interviews with authentication and planned AI interview workflows.

## Tech Stack

- Backend: Java 21, Spring Boot 3.5.3, Maven
- Persistence: Spring Data JPA, MySQL
- Frontend: HTML, CSS, vanilla JavaScript served from Spring Boot static resources
- Security: Session-based authentication with BCrypt password hashing
- AI provider configuration: OpenRouter-compatible chat completions endpoint

## Project Structure

```text
interview-partner
|-- database
|   `-- schema.sql
|-- src/main/java/com/bank/interviewpartner
|   |-- config
|   |-- controller
|   |-- dto
|   |-- entity
|   |-- exception
|   |-- repository
|   |-- service
|   `-- web
|-- src/main/resources
|   |-- application.properties
|   `-- static
|       |-- css
|       |-- js
|       |-- home.html
|       |-- login.html
|       `-- signup.html
`-- pom.xml
```

## Current Modules

### Authentication

Implemented features:

- Signup with name, email, and password
- BCrypt password hashing
- Login with credential validation
- HTTP session creation after login
- Logout
- Current user endpoint
- Protected home page

### Interview Domain

The project contains JPA entities and DTOs for:

- Interview sessions
- Interview exchanges
- Interview feedback
- Daily interview question counts

The full interview API/service workflow still needs to be completed before these screens or APIs are usable end to end.

## MySQL Setup

Create the database and tables:

```sql
SOURCE database/schema.sql;
```

Or manually run the SQL in `database/schema.sql` from a MySQL client.

Default local database name:

```text
interview_partner_db
```

Update MySQL credentials in:

```text
src/main/resources/application.properties
```

```properties
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```

## Environment Variables

Set the OpenRouter API key before running the application:

```powershell
$env:OPENROUTER_API_KEY="your_openrouter_api_key"
```

Linux/macOS:

```bash
export OPENROUTER_API_KEY="your_openrouter_api_key"
```

## OpenRouter Configuration

OpenRouter settings are read from `application.properties`:

```properties
openrouter.api.url=https://openrouter.ai/api/v1/chat/completions
openrouter.api.key=${OPENROUTER_API_KEY:}
openrouter.model=google/gemini-2.0-flash-001
```

Do not commit real API keys into source control. Use environment variables for secrets.

## Running Locally

From the project root:

```powershell
.\mvnw.cmd spring-boot:run
```

If Maven is installed globally:

```powershell
mvn spring-boot:run
```

Open the app:

```text
http://localhost:8080
```

## Available Pages

- `http://localhost:8080/login.html`
- `http://localhost:8080/signup.html`
- `http://localhost:8080/home.html`

## Existing APIs

Authentication:

- `POST /api/auth/signup`
- `POST /api/auth/login`
- `POST /api/auth/logout`
- `GET /api/auth/me`

Interview routes are protected in configuration, but their controller/service implementation is not currently present in source.

## Deployment Instructions

1. Provision a MySQL database.
2. Run `database/schema.sql` against the database.
3. Configure datasource values using environment-specific properties or deployment secrets.
4. Set `OPENROUTER_API_KEY` in the deployment environment.
5. Build the application:

```powershell
.\mvnw.cmd clean package
```

6. Run the generated jar:

```powershell
java -jar target/interview-partner-0.0.1-SNAPSHOT.jar
```

7. Ensure the deployment platform exposes port `8080` or maps it to the public web port.

## Notes

- `spring.jpa.hibernate.ddl-auto=update` is enabled for development convenience.
- For production, prefer a managed migration tool such as Flyway or Liquibase and set Hibernate DDL updates according to your deployment policy.
- The frontend is served as static assets from Spring Boot; no separate Node.js build is required.

# Mini Auth Server

JWT based authentication and authorization mini project built with Java, Spring Boot, Spring Security, Spring Data JPA, BCrypt, and H2/MySQL.

## Features

- Sign up with BCrypt password encryption
- Login with username/password verification
- Access token issuance using JWT format and HMAC-SHA256 signing
- Stateless authentication with a JWT filter
- Protected `/api/mypage` endpoint
- Layered architecture: Controller, Service, Repository, Domain

## Run

```bash
mvn spring-boot:run
```

The default profile uses in-memory H2.

- Server: `http://localhost:8080`
- H2 console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:miniauth`
- Username: `sa`
- Password: empty

## API

### Sign Up

```http
POST /api/auth/signup
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123",
  "name": "Test User"
}
```

### Login

```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123"
}
```

Response:

```json
{
  "tokenType": "Bearer",
  "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### My Page

```http
GET /api/mypage
Authorization: Bearer <accessToken>
```

## MySQL Settings

Replace the H2 datasource in `src/main/resources/application.yml` with your MySQL settings:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/mini_auth?serverTimezone=Asia/Seoul&characterEncoding=UTF-8
    driver-class-name: com.mysql.cj.jdbc.Driver
    username: root
    password: your-password
  jpa:
    hibernate:
      ddl-auto: update
```

For a real deployment, replace `jwt.secret` with a long random value from an environment variable or secret manager.

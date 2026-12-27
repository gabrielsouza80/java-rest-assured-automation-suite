# Java Rest Assured Automation Suite

API test automation framework built in Java using Rest Assured, Maven, and JUnit 5.  
The goal of this project is to practice, structure, and evolve API testing following corporate-style modularization, organization, and best practices.

## Technologies
- Java 21 (LTS)
- Maven
- Rest Assured
- JUnit 5
- VS Code (or any compatible IDE)

## Project Goals
- Create GET, POST, PUT, PATCH and DELETE tests
- Validate JSON payloads
- Implement global Rest Assured configuration
- Structure the project in layers (base, endpoints, payloads, tests)
- Evolve toward authentication, parameterized tests, and reporting

## Prerequisites
- JDK 21 installed and set in `JAVA_HOME`
- Maven 3.9+

## How to Run
```bash
mvn clean test
```

## Readable Output (PowerShell)
If the raw VS Code log is hard to read, run:

```powershell
./scripts/run-training.ps1
```

For a specific class:

```powershell
./scripts/run-training.ps1 -TestClass PostsCrudTest
```

## CI
Every push compiles the project. The tests run when the workflow is started manually in the Actions tab.

## Configuration
File: `src/test/resources/config/config.properties`

```properties
api.content.type=application/json
api.practice.base.url=https://jsonplaceholder.typicode.com
```

- No API key is required for JSONPlaceholder.

## Implemented Scenarios
- `PostsCrudTest`: full flow using `JSONPlaceholder`
    - `GET /posts`
    - `GET /posts/1`
    - `GET /posts/99999` (not found)
    - `POST /posts`
    - `PUT /posts/1`
    - `PATCH /posts/1`
    - `DELETE /posts/1`
    - `GET /posts?userId=1` (filter)
    - `GET /posts/1/comments` (nested route)

- `UsersCrudTest`: full CRUD + filter by username
    - `GET /users`
    - `GET /users/1`
    - `GET /users/99999` (not found)
    - `POST /users`
    - `PUT /users/1`
    - `PATCH /users/1`
    - `DELETE /users/1`
    - `GET /users?username=Bret` (filter)

- `TodosCrudTest`: full CRUD + filter by completion
    - `GET /todos`
    - `GET /todos/1`
    - `GET /todos/99999` (not found)
    - `POST /todos`
    - `PUT /todos/1`
    - `PATCH /todos/1`
    - `DELETE /todos/1`
    - `GET /todos?completed=true` (filter)

- `CommentsCrudTest`: full CRUD + filter by post
    - `GET /comments`
    - `GET /comments/1`
    - `GET /comments/99999` (not found)
    - `POST /comments`
    - `PUT /comments/1`
    - `PATCH /comments/1`
    - `DELETE /comments/1`
    - `GET /comments?postId=1` (filter)

- `AlbumsCrudTest`: full CRUD + filter by user
    - `GET /albums`
    - `GET /albums/1`
    - `GET /albums/99999` (not found)
    - `POST /albums`
    - `PUT /albums/1`
    - `PATCH /albums/1`
    - `DELETE /albums/1`
    - `GET /albums?userId=1` (filter)

- `PhotosCrudTest`: full CRUD + filter by album
    - `GET /photos`
    - `GET /photos/1`
    - `GET /photos/99999` (not found)
    - `POST /photos`
    - `PUT /photos/1`
    - `PATCH /photos/1`
    - `DELETE /photos/1`
    - `GET /photos?albumId=1` (filter)

## Routes by Resource

| Resource | List | By Id | Filter | Nested Route |
|---|---|---|---|---|
| posts | `/posts` | `/posts/{id}` | `/posts?userId={userId}` | `/posts/{id}/comments` |
| comments | `/comments` | `/comments/{id}` | `/comments?postId={postId}` | n/a |
| albums | `/albums` | `/albums/{id}` | `/albums?userId={userId}` | n/a |
| photos | `/photos` | `/photos/{id}` | `/photos?albumId={albumId}` | n/a |
| todos | `/todos` | `/todos/{id}` | `/todos?completed={completed}` | n/a |
| users | `/users` | `/users/{id}` | `/users?username={username}` | n/a |

- `PostPayloadTest`: validates payload assembly for create and update
- `TestDataTest`: validates reading test data from JSON
- `TestConfigTest`: validates reading project configuration

> Note: JSONPlaceholder simulates persistence for POST/PUT/PATCH/DELETE.

## Testing Strategy (Didactic)
- `config/data/payload` tests run offline and ensure framework fundamentals
- `PostsCrudTest` tests validate real API endpoints
- This approach helps you learn structure first, then HTTP behavior

## Structure
```text
src
 └── test
      ├── java/com/jsonplaceholder
      │   ├── base
      │   ├── config
      │   ├── endpoints
      │   ├── payloads
      │   └── tests
      └── resources
          ├── config
          └── data
```

## Playwright Equivalence
- `pages` (UI) -> `endpoints` (API)
- `BaseTest` still exists for global setup
- `config` and `resources/data` keep the same role

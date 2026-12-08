# exp3-git-ci

Spring Boot 3 + MyBatis + MySQL user CRUD service, used in Experiment 3 of *Team Project Training*
to practise a Git collaboration workflow (feature branches, merges, conflict resolution, Pull Requests,
code review) and continuous integration with GitHub Actions.

## Quick start
1. Create the database: run `schema.sql` in MySQL (creates `exp1_db` and the `user` table).
2. Set the password: `set DB_PASSWORD=your-password` (Windows cmd) or `export DB_PASSWORD=...` (Linux/macOS).
3. Run the unit tests: `mvn test`
4. Start the service: `mvn spring-boot:run` (http://localhost:8080)

## REST API
| Method | URL | Result |
|---|---|---|
| POST | `/api/users` | create a user (201) |
| GET | `/api/users` | list all users |
| GET | `/api/users/{id}` | get a user (404 if missing) |
| PUT | `/api/users/{id}` | update a user |
| DELETE | `/api/users/{id}` | delete a user (204) |

## Continuous integration
`.github/workflows/ci.yml` builds the project with JDK 17 and runs the unit tests on every push to `main`
and on every Pull Request. See [CONTRIBUTING.md](CONTRIBUTING.md) for the branch strategy, commit messages,
review rules and AI usage rules.

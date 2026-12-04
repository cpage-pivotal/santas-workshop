# Santa's Workshop: notes for agents

A small Spring Boot 4 web app (Java 21, Thymeleaf, Spring Data JDBC, H2 in memory).

## Build and test

- `./mvnw verify` builds the app and runs every test. It must pass before a change is done.
- `./mvnw spring-boot:run` starts it on http://localhost:8080.
- The database is H2 in memory, created from `src/main/resources/schema.sql` and filled from `data.sql` on every start. There is no other database and no migration tool: change `schema.sql` directly.

## Layout

Packages are by feature under `org.northpole.workshop`:

| Package | What it holds | Pages |
|---|---|---|
| `children` | children on the list, nice or naughty | `/children`, `/children/{id}` |
| `toys` | the toy catalog and its stock | `/toys` |
| `wishes` | what each child asked for, and how far the elves have got | (on a child's page) |
| `home` | the front page's summary | `/` |

- Templates are in `src/main/resources/templates/<feature>/`; every page uses the `head` and `header` fragments of `templates/fragments/layout.html`.
- Styles are in `src/main/resources/static/css/workshop.css`.
- Tests mirror the packages. Controller tests use `@WebMvcTest` with `MockMvcTester`; data tests use `@DataJdbcTest` against the seed data.

## Conventions in this repository

- Seed data is part of the tests: a test that counts or orders rows relies on `data.sql`. Update both together.
- Keep the app runnable with no bound services: it is deployed as-is to a Cloud Foundry dev space for review.

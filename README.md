# ReadSphere

The backend for a digital library. It tracks what you read, recommends what to read next, and says why.

**Stack:** Java 21, Spring Boot 3.5, Spring Security, Firebase Authentication, JPA, PostgreSQL, Liquibase

## How recommendations work

Each available book you haven't read gets a score from your reading history:

| Signal | Points |
|---|---|
| Same genre as a book you read at least 80% of | 30 |
| Same author as a book you read | 20 |
| Popular (more than 100 reads) | 15 |
| Your most-read language | 10 |
| Rated above 4.0 | 10 |

The top 10 are saved with a reason, such as "Because you finished *Dune*". These are fixed rules, not machine learning, so every result can be explained.

## What else it does

- **Login:** Firebase checks the token, so no passwords are stored here.
- **Plans:** five plans from FREE (2 books a month) to PREMIUM (unlimited), with a discount on physical books.
- **Reading:** sessions, progress and history.
- **Catalogue:** search and import books from Open Library.
- **Database:** every table change is a Liquibase migration.

## Main endpoints

| Method | Path | Purpose |
|---|---|---|
| POST | `/auth/sync` | Save the Firebase user |
| GET | `/books`, `/books/{id}` | Browse books |
| GET | `/books/{id}/read` | Read, within your monthly limit |
| POST, PUT | `/reading/start/{bookId}`, `/reading/end/{sessionId}` | Track a session |
| POST | `/recommendations/refresh` | Build new recommendations |
| GET | `/subscriptions/plans` | See the plans |
| GET | `/library/search?q=` | Search Open Library |

## Run it

You need Java 21, PostgreSQL and a Firebase project.

1. Put your Firebase key at `src/main/resources/firebase/firebase-service-account.json`. Never commit it.
2. Create `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/readsphere
    username: your_username
    password: your_password
  jpa:
    hibernate:
      ddl-auto: none
  liquibase:
    change-log: classpath:db/changelog/db.changelog-master.xml
```

3. Start it with `./mvnw spring-boot:run`.

## What I'd improve next

- Verify the Firebase token in `/auth/sync` too, and require login for adding or importing books.
- Add tests for scoring and monthly limits.
- Add payments. Changing plan is free right now.

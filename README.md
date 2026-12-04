# Santa's Workshop

A small Spring Boot web app for the elves: the children on Santa's list, their wishlists, and the toy catalog.

```shell
./mvnw verify            # build and test
./mvnw spring-boot:run   # http://localhost:8080
```

Java 21, Spring Boot 4.2, Thymeleaf, Spring Data JDBC, H2 in memory (seeded from `data.sql` on every start). It needs no bound services.

See [AGENTS.md](AGENTS.md) for the layout and conventions.

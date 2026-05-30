# Library Management System

A complete in-memory Java Library Management System demonstrating OOP, SOLID principles, MVC architecture, Repository layer, JUnit tests, and design patterns.

## Features

- Book management: add, remove, update, and search by title, author, or ISBN.
- Patron management: add and update patrons, preferences, and borrowing history.
- Lending process: checkout and return books.
- Inventory management: available and borrowed copy tracking.
- Multi-branch support: create branches and transfer book copies between branches.
- Reservation system: reserve checked-out books and notify patrons when a copy becomes available.
- Recommendation system: strategy-based recommendations from borrowing history and patron preferences.
- Logging: Java Util Logging is used by services for important events and errors.

## Architecture

The project follows MVC with a repository-backed service layer:

- `model`: domain entities and enums.
- `repository`: interfaces plus in-memory implementations.
- `service`: business rules and use cases.
- `controller`: thin orchestration layer for UI/API callers.
- `view`: console-oriented output formatting.
- `pattern`: Observer and Strategy pattern contracts/implementations.

## Design Patterns

- Repository Pattern: separates persistence contracts from business logic.
- Observer Pattern: reservation notifications are emitted to subscribed observers.
- Strategy Pattern: recommendation algorithms are interchangeable through `RecommendationStrategy`.

## SOLID Notes

- Single Responsibility: repositories store, services enforce business rules, controllers coordinate.
- Open/Closed: recommendation behavior can be extended with a new strategy without editing `RecommendationService`.
- Liskov Substitution: repository interfaces can be replaced by another implementation.
- Interface Segregation: focused repository and notification interfaces.
- Dependency Inversion: services depend on abstractions instead of concrete storage classes.

## Run

```bash
mvn test
mvn exec:java -Dexec.mainClass="com.example.library.Main"
```

If Maven is not installed, import the project in IntelliJ/Eclipse as a Maven project and run `Main`.

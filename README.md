# JavaWeb JDBC + H2 Database Project

A plain Java/JDBC application demonstrating database access with an embedded H2
database, without any ORM or DI framework. It manages a small domain of
clients, workers, and projects, and exposes a set of typed query methods
backed by SQL files on disk.

## Overview

The project is split into three independent entry points:

- **`DatabaseInitService`** — creates the database schema.
- **`DatabasePopulateService`** — fills the schema with sample data.
- **`DatabaseQueryService`** — runs a set of SELECT queries and returns
  strongly-typed Java objects (no `Map<String, Object>`, no reflection).

All SQL lives under [`sql/`](sql/) as `.sql` files — nothing is hardcoded in
Java source.

## Technologies

- Java 17
- Gradle 8.10 (wrapper included)
- JDBC (`java.sql`)
- H2 Database (embedded, file-based)

No Spring, Spring Boot, Hibernate, JPA, MyBatis, Lombok, or Commons DbUtils.

## Project structure

```
javaweb_2/
├── build.gradle
├── settings.gradle
├── gradlew, gradlew.bat
├── sql/
│   ├── init_db.sql              # schema (tables + foreign keys)
│   ├── populate_db.sql          # sample data
│   └── select/                  # one .sql file per query
│       ├── find_all_clients.sql
│       ├── find_all_projects.sql
│       ├── find_max_projects_client.sql
│       ├── find_workers_by_project.sql
│       ├── find_average_salary_by_position.sql
│       ├── find_projects_without_workers.sql
│       └── find_client_project_counts.sql
└── src/main/java/com/example/db/
    ├── Database.java                 # connection singleton
    ├── DatabaseInitService.java      # runs sql/init_db.sql
    ├── DatabasePopulateService.java  # runs sql/populate_db.sql
    ├── DatabaseQueryService.java     # typed query methods
    ├── model/                        # DTOs returned by queries
    │   ├── Client.java
    │   ├── Project.java
    │   ├── Worker.java
    │   ├── MaxProjectCountClient.java
    │   ├── PositionAverageSalary.java
    │   ├── ProjectWithoutWorkers.java
    │   └── ClientProjectCount.java
    └── util/
        ├── SqlFileReader.java         # reads .sql files into Strings
        └── SqlScriptExecutor.java     # executes multi-statement scripts
```

## Domain model

```
clients (1) ───< (N) projects (N) >─── (N) workers
                        via project_workers
```

- `clients` — customers commissioning projects
- `workers` — employees who can be assigned to projects
- `projects` — belongs to one client
- `project_workers` — many-to-many assignment table

## Requirements

- JDK 17+
- No local Gradle installation needed — use the bundled wrapper (`gradlew`)
- Internet access on first run (Gradle wrapper downloads the H2 dependency)

## How to build

```bash
./gradlew clean build
```

On Windows:

```powershell
.\gradlew.bat clean build
```

## How to initialize the database

Creates all tables and relationships from `sql/init_db.sql`:

```bash
./gradlew initDb
```

## How to populate the database

Loads sample data from `sql/populate_db.sql`:

```bash
./gradlew populateDb
```

## How to run the queries

Executes every query in `DatabaseQueryService` and prints the typed results:

```bash
./gradlew queryDb
```

## Example Gradle commands

```bash
./gradlew clean build   # compile and package
./gradlew initDb        # create schema
./gradlew populateDb    # insert sample data
./gradlew queryDb       # run all SELECT queries and print results
```

Run them in order (`initDb` → `populateDb` → `queryDb`) for a fresh database.

## Notes

- The H2 database is stored as a local file under `data/` (created on first
  run, ignored by git).
- Every parameterized query uses `PreparedStatement`; the static
  init/populate scripts use `Statement`.
- `ResultSet` rows are mapped manually to DTOs in `model/` — no reflection,
  no ORM.

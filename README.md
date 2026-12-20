# Java API Integration Testing Framework

A beginner-friendly API automation project using Java, REST Assured, TestNG and Maven.

## Tech stack
- Java 21
- REST Assured
- TestNG
- Maven
- JSONPlaceholder public REST API
- GitHub Actions (CI workflow)

## Coverage
- GET a single post and validate status code, content type and JSON fields
- GET a collection and validate the response structure
- POST a new post and validate the created response
- PUT an existing post and validate updated response fields
- DELETE a post and validate the response status
- Negative test: request a non-existent post and validate 404

## Prerequisites
- JDK 21+
- Maven 3.8+
- Internet connection

Check installation:
```bash
java -version
mvn -version
```

## Run tests
```bash
mvn clean test
```

TestNG/Surefire reports are generated under `target/surefire-reports/`.

## Change API base URL
```bash
mvn clean test -DbaseUrl=https://jsonplaceholder.typicode.com
```

## Important limitation
JSONPlaceholder is a demo API. POST, PUT and DELETE responses simulate write operations; they do not persist changes to a real database. SQL/JDBC database validation is not implemented in this initial version.

## Project structure
```text
java-api-integration-testing-framework/
├── pom.xml
├── testng.xml
├── README.md
├── .gitignore
└── src/test/java/
    ├── base/BaseTest.java
    └── tests/PostApiTests.java
```

## Next improvements
- Add reusable request specifications and configuration management
- Add data-driven tests using TestNG DataProvider
- Add request/response logging on failure
- Add a real local database and JDBC validation
- Publish automated test execution through GitHub Actions

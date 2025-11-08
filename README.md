# Address Book Backend Service

A Spring Boot backend service for managing address book entries, providing RESTful APIs for CRUD operations on contact information.

## Features

- RESTful API endpoints for managing contacts (create, read, update, delete)
- MySQL database integration using MyBatis-Plus for data access
- Proper error handling and request validation
- UTF-8 encoding support for international characters
- Follow Google Java Style Guide with Spring Boot best practices

## Tech Stack

- **Framework**: Spring Boot 3.5.7
- **Language**: Java 17
- **ORM**: MyBatis-Plus 3.5.14
- **Database**: MySQL
- **Build Tool**: Maven

## Prerequisites

- JDK 17 or higher
- Maven 3.6+
- MySQL 8.0 or compatible version

## Configuration

Database configuration can be modified in `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/123?useUnicode=true&characterEncoding=utf-8&serverTimezone=GMT%2B8&allowPublicKeyRetrieval=true
    username: root
    password: your_password
```

## Project Structure

```
src/main/java/com/pizhai/addressbook/
├── controller/    # REST API controllers
├── service/       # Business logic
│   └── impl/      # Service implementations
├── mapper/        # MyBatis mapper interfaces
├── po/            # Persistent objects (entities)
├── config/        # Configuration classes
└── common/        # Common utilities and constants

src/main/resources/
├── application.yml   # Main configuration
└── mapper/           # MyBatis XML mapper files
```

## Build & Run

### Build with Maven

```bash
mvn clean package
```

### Run the application

```bash
java -jar target/addressbook-0.0.1-SNAPSHOT.jar
```

Or using Maven:

```bash
mvn spring-boot:run
```

The service will start on port 8080 by default.

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/contacts` | Get all contacts |
| GET | `/api/contacts/{id}` | Get contact by ID |
| POST | `/api/contacts` | Create new contact |
| PUT | `/api/contacts/{id}` | Update contact |
| DELETE | `/api/contacts/{id}` | Delete contact |

## Code Style

This project follows the [Google Java Style Guide](https://google.github.io/styleguide/javaguide.html) with additional conventions for Spring Boot and MyBatis-Plus. See `codestyle.md` for details.

## Testing

Run tests with Maven:

```bash
mvn test
```

## License

[MIT](LICENSE)
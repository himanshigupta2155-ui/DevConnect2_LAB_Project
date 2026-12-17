# DevConnect

DevConnect is a Spring Boot REST API application designed to connect developers and manage collaborative projects.
It allows developers to create profiles, manage their skills, and create or discover projects.

## Tech Stack

- **Java**
- **Spring Boot**
- **Spring Data JPA**
- **Hibernate**
- **PostgreSQL**
- **Maven**
- **REST APIs**

## Features

### Developer Module
- Create a developer profile.
- Retrieve all developers.
- Retrieve a developer by ID.
- Update developer details using PUT.
- Partially update developer details using PATCH.
- Search developers by skill.
- Manage developer skills.
- Check for duplicate email addresses and phone numbers.

### Project Module
- Create projects.
- Retrieve all projects.
- Retrieve a project by ID.
- Update project details using PUT.
- Partially update project details using PATCH.
- Search projects by technology/skill.
- Retrieve projects owned by a particular developer.
- Manage project ownership and membership.

## Project Structure

```text
src/main/java/com/devconnect/DevConnect/
├── controller/
├── dto/
│   ├── developer/
│   └── project/
├── exception/
├── model/
├── repository/
└── service/
    └── Impl/
```

## Database Configuration

This application uses PostgreSQL.

Configure your database credentials in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/devconnect
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace the database name and credentials with your local configuration.

## Running the Application

1. Clone the repository.
2. Open the project in IntelliJ IDEA or another Java IDE.
3. Ensure Java and Maven are installed.
4. Configure your PostgreSQL database.
5. Run the main Spring Boot application class.

The application runs at:

```text
http://localhost:8080
```

## API Endpoints

### Developer APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/developers` | Get all developers |
| GET | `/api/v1/developers/{id}` | Get developer by ID |
| GET | `/api/v1/developers/search?skill={skill}` | Search developers by skill |
| POST | `/api/v1/developers` | Create developer |
| PUT | `/api/v1/developers/{id}` | Update developer |
| PATCH | `/api/v1/developers/{id}` | Partially update developer |

### Project APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/projects` | Get all projects |
| GET | `/api/v1/projects/{id}` | Get project by ID |
| GET | `/api/v1/projects/search?skill={skill}` | Search projects by skill |
| GET | `/api/v1/projects/developers/{id}` | Get projects by developer |
| POST | `/api/v1/projects` | Create project |
| PUT | `/api/v1/projects/{id}` | Update project |
| PATCH | `/api/v1/projects/{id}` | Partially update project |

## Database Relationships

- Developer and Skill: Many-to-Many.
- Developer and Project: One-to-Many (project ownership).
- Project and ProjectMember: One-to-Many.
- ProjectMember connects developers with projects and stores membership details.

## Future Improvements

- Complete centralized exception handling.
- Add comprehensive API testing.
- Improve API documentation.

## Author

Developed as part of the DevConnect Spring Boot Lab project.
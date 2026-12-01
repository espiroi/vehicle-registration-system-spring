# Vehicle Registration System

A web-based vehicle registration application built with Java and Spring Boot. The system allows users to register, view, search, and manage different categories of vehicles through a web interface.

## Features

## Application Preview
![Vehicle Registration System Dashboard](screenshots/dashboard.png)

- **Automobiles:** Register, view, and manage automobiles.
- **Motorcycles:** Register, view, and manage motorcycles.
- **Utility Vehicles:** Register, view, and manage utility vehicles.
- **Data persistence:** Store vehicle records in a PostgreSQL database.
- **Input validation:** Validate submitted vehicle information.
- **Duplicate prevention:** Prevent duplicate vehicle registrations.
- **Automated testing:** Unit and integration tests for application components.

## Technologies

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- Thymeleaf
- PostgreSQL
- Maven
- JUnit

## Project Structure

```text
src/
├── main/
│   ├── java/demo/example/demo/
│   │   ├── controller/
│   │   ├── model/
│   │   ├── repository/
│   │   └── service/
│   └── resources/
│       ├── templates/
│       └── application.properties
└── test/
    └── java/demo/example/demo/
```

## Requirements

- Java 21 or later
- PostgreSQL
- Git

## Database Configuration

Create a PostgreSQL database named:

```sql
CREATE DATABASE vehicle_registration_db;
```

Configure your database credentials using environment variables:

```text
DB_USERNAME=postgres
DB_PASSWORD=your_database_password
```

The application uses the following database configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/vehicle_registration_db
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD}
```

**Important:** Never commit your actual database password to GitHub.

## Running the Application

Clone the repository:

```bash
git clone https://github.com/espiroi/vehicle-registration-system-spring.git
```

Navigate into the project directory:

```bash
cd vehicle-registration-system-spring
```

Run the application using Maven Wrapper on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Open the application in your browser:

```text
http://localhost:8080
```

## Running Tests

Execute the automated test suite:

```powershell
.\mvnw.cmd test
```

## Future Improvements

- Desktop application packaging
- Improved user interface and experience
- Additional automated tests
- Application screenshots and documentation

## Author

**Emil**

GitHub: [@espiroi](https://github.com/espiroi)
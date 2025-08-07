# Customer CRUD Application

A simple full-stack Customer CRUD (Create, Read, Update, Delete) application built with **Spring Boot** and optionally a frontend (React/HTML) to demonstrate basic web development principles including RESTful API design and database interaction.

## Features

- Add new customers
- View all customers
- Update customer details
- Delete customer records
- RESTful API integration
- Exception handling and validation

### Backend:
- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL / H2 (for development)
- Maven

### Frontend (Optional):
- React.js and also AngularCRUD
- Axios or Fetch API for API calls

### Prerequisites
- Java JDK 17 or above
- Maven
- MySQL or any preferred DB
- IDE (e.g., IntelliJ IDEA, VS Code)

### Project Structure

CustomerCRUD-Application/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com.example.customer/
│   │   │       ├── controller/
│   │   │       ├── model/
│   │   │       ├── repository/
│   │   │       └── service/
│   │   └── resources/
│   │       └── application.properties
├── pom.xml

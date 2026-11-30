# 🍔 QuickBite – Food Delivery Application

## 📌 Project Overview

QuickBite is a backend-based Food Delivery Application developed using Java and Spring Boot. It provides RESTful APIs to manage customer registration, login, restaurants, menu items, and food orders.

The project follows a layered architecture to maintain separation of concerns, code reusability, and maintainability.

## 🛠️ Technologies Used

- **Programming Language:** Java 17
- **Framework:** Spring Boot, Spring MVC
- **ORM:** Hibernate
- **Persistence:** Spring Data JPA
- **Database:** MySQL
- **Build Tool:** Maven
- **API Testing:** Postman

## ✨ Key Features

- **Customer Management:** Customer registration and login.
- **Restaurant Management:** Restaurant creation and management.
- **Menu Management:** Manage restaurant menu items.
- **Order Management:** Place, retrieve, and manage food orders.
- **Database Integration:** MySQL integration using Spring Data JPA and Hibernate.
- **Input Validation:** Validate incoming request data.
- **Exception Handling:** Handle application errors appropriately.
- **DTO Pattern:** Separate request and response data from entity classes.

## 🏗️ Project Architecture

The application follows a layered architecture:

```text
Controller Layer
       |
       v
Service Layer
       |
       v
Repository Layer
       |
       v
MySQL Database
```

### Layer Responsibilities

- **Controller:** Handles incoming HTTP requests and returns responses.
- **Service:** Contains business logic and application operations.
- **Repository:** Performs database operations using Spring Data JPA.
- **Entity:** Represents database tables and relationships.
- **DTO:** Handles request and response data transfer.

## 🗄️ Database

The application uses MySQL as its relational database.

Hibernate and Spring Data JPA are used for object-relational mapping and database interaction.

## 🧪 API Testing

REST APIs are tested using Postman to verify request handling, responses, and application functionality.

## ⚙️ How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/Prathamesh1347/QuickBite-Food_Delivery_Application.git
```

2. Navigate to the project directory:

```bash
cd QuickBite-Food_Delivery_Application
```

3. Configure your MySQL database connection in:

```text
src/main/resources/application.properties
```

4. Build the project:

```bash
mvn clean install
```

5. Run the application:

```bash
mvn spring-boot:run
```

For Windows, you can also use the Maven wrapper:

```bash
mvnw.cmd spring-boot:run
```

## 🚀 Future Enhancements

- Payment Gateway Integration
- Delivery Tracking
- Improved Authentication and Authorization
- Frontend Integration

## 👨‍💻 Developer

**Prathamesh Kore**

- GitHub: https://github.com/Prathamesh1347
- LinkedIn: www.linkedin.com/in/prathamesh-kore

---

*Developed as a backend development project using Java and Spring Boot.*

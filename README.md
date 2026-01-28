Budget Allocation and Control System

Overview
This project is a Spring Boot based Budget Allocation and Control System that helps track departmental budgets, monitor expenses, and prevent overspending.

Features
- Budget allocation
- Expense tracking
- Utilization monitoring
- Overspend prevention

Tech Stack
- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Postman
- Swagger (OpenAPI)

Architecture
- Controller layer for REST APIs
- Service layer for business logic
- Repository layer for database interaction
- Exception handling using ControllerAdvice

API Testing
- APIs tested using Postman
- APIs documented and executed using Swagger UI

Database
- Two tables: `budgets` and `expenses`
- One-to-many relationship between Budget and Expense

How to Run
1. Configure MySQL in `application.properties`
2. Run `BudgetmanagementApplication`
3. Access Swagger at: http://localhost:8082/swagger-ui/index.html


## Author
Sreekishore R


# 📈 InvestiTrack-Spring-API

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.4-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

A high-performance **Spring Boot REST API** designed for portfolio management and financial analysis. This project features a robust relational database architecture, comprehensive unit testing, and professional error handling.

## 🚀 Key Features
- **Relational Data Modeling:** Implements `@ManyToOne` relationships between Users and Assets for realistic data management.
- **Financial Analysis Engine:** Real-time calculation of total portfolio cost, current market value, and dynamic profit/loss percentages.
- **Global Exception Handling:** Centralized error management providing standardized JSON responses for `RuntimeException` and `Validation` errors.
- **Modern Clean Architecture:** Utilizes **MapStruct** for DTO mapping and **Lombok** for boilerplate-free, maintainable code.
- **Data Validation:** Strict input control using Hibernate Validator constraints.

## 🛠️ Technology Stack
- **Backend:** Java 21, Spring Boot 3.3.4
- **Persistence:** Spring Data JPA, H2 Database (In-Memory)
- **Mapping & Tooling:** MapStruct, Lombok
- **Documentation:** Swagger UI / OpenAPI 3.0
- **Testing:** JUnit 5, Mockito

## 🧪 Testing Strategy
The project maintains high reliability through a comprehensive test suite using **JUnit 5** and **Mockito**:
- ✅ **Positive Scenarios:** Validating successful data persistence and relational integrity.
- ✅ **Negative Scenarios:** Verifying error handling (e.g., `EntityNotFound`) and custom error messages.

## 🏁 Getting Started
1. Clone the repository: `git clone https://github.com/em1rhankose/InvestiTrack-Spring-API.git`
2. Install dependencies: `mvn clean install`
3. Run the application: `mvn spring-boot:run`
4. Access API Documentation: `http://localhost:8080/swagger-ui/index.html`

---
*Disclaimer: This project is for educational purposes and does not constitute financial advice.*

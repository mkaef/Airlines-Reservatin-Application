
# Airline Reservation Web Application

A secure, role-based **Airline Reservation Web Application** built with **Java**, **Spring MVC**, **Hibernate**, and **JPA**. This system allows **customers** to book flights, while **staff** can manage customer and flight information. The application is modular, scalable, and follows best practices for web development and layered architecture.

## Features

### Customer Features

- Register and log in securely
- Search for available flights
- Make and manage reservations
- View reservation history
- View personal profile

### Staff/Admin Features

- Manage flight schedules and details
- Add or update airline and airport information
- Manage passengers and reservations
- Manage user roles and access permissions

### Security Features

- Spring Security-based role management
- Secure login/logout
- Custom access denied and authentication success handlers
- Password encryption using BCrypt
- Role-based access control (Customer, Staff, Admin)

## Technologies Used

| Layer             | Technology                      |
|------------------|----------------------------------|
| Backend           | Java, Spring MVC, Spring Security |
| ORM               | Hibernate, JPA                  |
| Database          | MySQL / PostgreSQL              |
| Build Tool        | Maven                           |
| View Layer        | JSP, HTML, CSS (Bootstrap optional) |
| Validation        | Spring Validators, Hibernate Validator |

## Project Structure

src/main/java/com/yourapp
├── config/
│   ├── AppConfig.java
│   ├── SecurityConfig.java
│   ├── AccessDeniedHandlerImpl.java
│   └── AuthenticationSuccessHandlerImpl.java
│
├── controllers/
│   ├── AirlineController.java
│   ├── AirportController.java
│   ├── FlightController.java
│   ├── LoginController.java
│   ├── PassengerController.java
│   ├── ReservationController.java
│   ├── RoleController.java
│   └── UserController.java
│
├── domains/
│   ├── Address.java
│   ├── Role.java
│   ├── User.java
│   ├── Gender.java
│   ├── Airline.java
│   ├── Airport.java
│   ├── Flight.java
│   ├── Passenger.java
│   └── Reservation.java
│
├── repositories/
│   ├── RoleRepository.java
│   ├── UserRepository.java
│   ├── AirlineRepository.java
│   ├── AirportRepository.java
│   ├── FlightRepository.java
│   ├── PassengerRepository.java
│   └── ReservationRepository.java
│
├── services/
│   ├── AirlineService.java
│   ├── AirlineImpl.java
│   ├── AirportService.java
│   ├── AirportImpl.java
│   ├── FlightService.java
│   ├── FlightImpl.java
│   ├── PassengerService.java
│   ├── PassengerImpl.java
│   ├── ReservationService.java
│   ├── ReservationImpl.java
│   ├── UserService.java
│   ├── UserImpl.java
│   ├── RoleService.java
│   ├── RoleImpl.java
│   └── UserDetailsImpl.java
│
├── validators/
│   ├── UserValidator.java
│   ├── AirlineValidator.java
│   ├── AirportValidator.java
│   ├── FlightValidator.java
│   ├── PassengerValidator.java
│   └── ReservationValidator.java

## Configuration - application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/airline_db
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update

# Security
spring.security.user.name=admin
spring.security.user.password=admin123

## Security Overview

Uses Spring Security for authentication and authorization
Custom handlers:
AccessDeniedHandlerImpl: Redirects unauthorized users
AuthenticationSuccessHandlerImpl: Redirects users based on role
Roles:
ROLE_CUSTOMER: Booking and viewing reservations
ROLE_STAFF: Manage flights and customer data
ROLE_ADMIN: Full access including role management

## Testing

JUnit for unit testing

Spring Boot Test for integration testing

Form validation using Hibernate Validator

Manual testing via Postman or browser forms

## Author

GitHub: @mkaef

## License

This project is licensed under the MIT License



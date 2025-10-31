# Sports Facility Booking API

A Spring Boot REST API for managing sports facility bookings with Swagger documentation.

## Features
- Customer management (CRUD operations)
- Facility management (CRUD operations)  
- Booking management (CRUD operations)
- Swagger UI for API documentation
- H2 in-memory database for easy setup
- Sample data initialization

## How to Run

1. **Using Maven:**
   ```bash
   mvn spring-boot:run
   ```

2. **Using Maven Wrapper:**
   ```bash
   ./mvnw spring-boot:run
   ```

3. **Using IDE:**
   - Run the `DemoApplication.java` main method

## Access Points

- **Application:** http://localhost:8082
- **Swagger UI:** http://localhost:8082/swagger-ui.html
- **H2 Database Console:** http://localhost:8082/h2-console
  - JDBC URL: `jdbc:h2:mem:testdb`
  - Username: `sa`
  - Password: `password`

## API Endpoints

### Customers
- GET `/api/customers` - Get all customers
- GET `/api/customers/{id}` - Get customer by ID
- POST `/api/customers` - Create new customer
- PUT `/api/customers/{id}` - Update customer
- DELETE `/api/customers/{id}` - Delete customer

### Facilities
- GET `/api/facilities` - Get all facilities
- GET `/api/facilities/{id}` - Get facility by ID
- POST `/api/facilities` - Create new facility
- PUT `/api/facilities/{id}` - Update facility
- DELETE `/api/facilities/{id}` - Delete facility

### Bookings
- GET `/api/bookings` - Get all bookings
- GET `/api/bookings/{id}` - Get booking by ID
- POST `/api/bookings` - Create new booking
- PUT `/api/bookings/{id}` - Update booking
- DELETE `/api/bookings/{id}` - Delete booking

## Sample Data

The application automatically creates sample data on startup:
- 2 customers (John Doe, Jane Smith)
- 2 facilities (Tennis Court A, Basketball Court)
- 1 booking

## Technology Stack
- Spring Boot 2.7.18
- Spring Security
- Spring Data JPA
- H2 Database
- Swagger/OpenAPI 3
- Lombok
- Maven
# Project Profile

Spring Boot REST API for managing users, customers, and products. Flyway manages the MySQL schema.

## Project Structure

```
src/main/java/com/example/projectProfile/
â”œâ”€â”€ controller/             # REST API controllers
â”œâ”€â”€ dto/                    # Data Transfer Objects
â”œâ”€â”€ entity/                 # JPA Entities
â”œâ”€â”€ exception/              # Global exception handlers
â”œâ”€â”€ repository/             # JPA Repositories
â””â”€â”€ service/                # Business logic layer
```

## Prerequisites

- Java 17 or later
- MySQL 8.0 or later
- The Maven Wrapper included in this project

## Run locally

1. Create an empty MySQL database named `projectprofile_dev` and a MySQL account with access to it.
2. Copy `.env.example` to `.env` and set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`.
3. Run the application.

```powershell
.\mvnw.cmd spring-boot:run
```

Use `./mvnw spring-boot:run` on Linux or macOS. The default `dev` profile listens on `127.0.0.1:8080`. Use `SERVER_PORT` to change the port. Existing `.env.dev` and `.env.prod` files remain supported. The shared `.env` overrides those files, and operating-system environment variables override both. These files use Java properties syntax.

## Run in production

Set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` in the deployment environment. Flyway runs migrations at startup, and Hibernate validates the resulting schema. The API accepts unauthenticated requests, so restrict access to trusted networks or callers at the deployment boundary.

```powershell
.\mvnw.cmd clean verify
java -jar target/projectProfile-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

Set `SPRING_PROFILES_ACTIVE` in the process environment if you prefer to select the profile there. Keep environment files containing credentials out of version control.

To run the production profile locally, point `.env.prod` at an empty local MySQL database such as `projectprofile_prod`, set the matching database credentials, and set `SERVER_ADDRESS=127.0.0.1`. Start it from the project directory with `./mvnw spring-boot:run "-Dspring-boot.run.profiles=prod"`. For deployment, set the database variables for the actual MySQL server in the deployment environment.

## Testing

Run `.\mvnw.cmd test` on Windows or `./mvnw test` on Linux or macOS. The integration tests use an in-memory database by default. To exercise MySQL too, set `TEST_DB_URL`, `TEST_DB_USERNAME`, and `TEST_DB_PASSWORD` for a dedicated empty test database.

## API Endpoints

Invalid requests return `400`, missing resources return `404`, and conflicting records return `409`. User responses omit passwords. Creating or updating a user stores the submitted password as a PBKDF2 hash.

### Users

- `POST /api/users` - Create a user
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Customers

- `POST /api/customers` - Create a customer
- `GET /api/customers` - Get all customers
- `GET /api/customers/{id}` - Get customer by ID
- `PUT /api/customers/{id}` - Update customer
- `DELETE /api/customers/{id}` - Delete customer

### Products

- `POST /api/products` - Create a product
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `GET /api/products/customer/{customerId}` - Get products by customer
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product

## API Usage Examples

### Create a User

```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "password123",
    "email": "admin@example.com",
    "role": "ADMIN"
  }'
```

### Create a Customer

```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "phone": "1234567890",
    "address": "123 Main St",
    "companyName": "Acme Corp"
  }'
```

### Create a Product

Use the ID returned when you create a customer as `customerId`.

```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Widget",
    "description": "A useful widget",
    "price": 19.99,
    "stockQuantity": 100,
    "sku": "WIDGET-001",
    "status": "AVAILABLE",
    "customerId": 1
  }'
```

### Get All Products

```bash
curl http://localhost:8080/api/products
```

## Database Schema

### Users Table
- id, username, password, email, role, created_at, updated_at, is_active

### Customers Table
- id, name, email, phone, address, company_name, created_at, updated_at, is_active

### Products Table
- id, name, description, price, stock_quantity, sku, status, customer_id, created_at, updated_at

## Database migrations

Flyway runs migrations at startup. For an empty database, `B2__schema.sql` creates the schema without sample rows. Existing databases that have applied version 2 keep their original migration history and data. The legacy `V1__schema.sql` and `V2__seed_data.sql` files must retain their original checksums.

If an existing database stopped at version 1, review the pending legacy seed migration before upgrading. For a pre-existing schema without Flyway history, verify its schema and use Flyway's explicit baseline operation before startup.

Add future schema changes as versioned migrations starting with `V3__description.sql`.



hiii
kkkk
# First REST API

## Java Programming – Exercise 16 – Task 2

### Project Description

A RESTful web application developed using Spring Boot for the Java Programming course at Vistula University. The application provides CRUD operations for product management using a relational database.

### Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- Swagger / OpenAPI
- Maven
- IntelliJ IDEA

### Implemented Features

- Create a new product (POST)
- Retrieve a product by ID (GET)
- Retrieve all products (GET)
- Update an existing product (PUT)
- Delete a product (DELETE)
- Exception handling with HTTP 404 responses
- Database integration using Spring Data JPA
- Interactive API documentation using Swagger UI

### How to Run

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Load the Maven dependencies.
4. Run FirstRestApApplication.java.

### Application URLs

- Swagger UI: http://localhost:8080/swagger-ui/index.html
- H2 Console: http://localhost:8080/console

### Database Configuration

- Database: H2
- JDBC URL: jdbc:h2:mem:testdb
- Storage: In-memory database

### Theoretical Question – JpaRepository

ProductRepository extends JpaRepository<Product, Long>.

JpaRepository provides standard CRUD methods such as save(), findById(), findAll(), and deleteById().

Spring Data JPA automatically creates the repository implementation at runtime. Therefore, these methods do not need to be implemented manually.

### Testing

The following operations were tested successfully:

- POST – Create product
- GET – Retrieve product by ID
- GET – Retrieve all products
- PUT – Update product
- DELETE – Remove product
- HTTP 404 – Product not found
- H2 database verification

### Project Status

Completed and tested successfully.

### University

Vistula University, Warsaw, Poland.
## Testing Screenshots

### 1. Swagger UI
![Swagger UI](swagger.png)

### 2. Create Product - POST
![Create Product](post.png)

### 3. Get Product by ID - GET
![Get Product](get-product.png)

### 4. Get All Products - GET
![Get All Products](get-all-products.png)

### 5. Update Product - PUT
![Update Product](update-product.png)

### 6. Delete Product - DELETE
![Delete Product](delete-product.png)

### 7. H2 Database
![H2 Database](h2-database.png)

### 8. Exception Handling - 404 Not Found
![Exception Handling](exception-404.png)

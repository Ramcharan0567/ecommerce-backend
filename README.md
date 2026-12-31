# E-Commerce Backend API

A RESTful E-Commerce Backend application developed using **Java 21, Spring Boot 3.4.2, Spring Data JPA, Hibernate, Spring Security, JWT, and MySQL 9.5**.

The application provides product and category management, user registration and authentication, JWT-based security, relational database integration, search, filtering, pagination, sorting, and interactive API documentation.

## Technologies Used

- Java 21
- Spring Boot 3.4.2
- Spring Web
- Spring Data JPA
- Hibernate ORM 6.6.5
- Spring Security
- JWT Authentication (JJWT 0.12.6)
- BCrypt Password Encoding
- MySQL 9.5
- Maven
- Jakarta Bean Validation
- Swagger / OpenAPI
- Postman
- Git and GitHub

## Features

### 1. Product Management

- Create new products.
- Retrieve all products.
- Retrieve products by ID.
- Update existing products.
- Delete products.
- Search products by name.

### 2. Category Management

- Create categories.
- Retrieve all categories.
- Retrieve categories by ID.
- Update category details.

### 3. Product and Category Relationship

Implemented using Spring Data JPA with a Many-to-One and One-to-Many relationship.

- One category can contain multiple products.
- Each product belongs to a category.
- Products reference categories using `category_id`.
- Category information can be retrieved along with product details.
- Foreign-key constraints maintain database referential integrity.

### 4. Advanced Repository Features

- Search products by name.
- Filter products by category ID.
- Filter products by minimum and maximum price.
- Pagination.
- Sorting by supported fields.
- Ascending and descending sorting.

### 5. User Authentication and Security

Implemented using Spring Security and JSON Web Tokens (JWT).

- User registration.
- User login using email and password.
- BCrypt password hashing.
- Duplicate email checking.
- JWT token generation after successful login.
- JWT token validation.
- Bearer token authentication.
- Stateless session management.
- Custom UserDetailsService for loading users from MySQL.
- Public registration and login endpoints.
- Protected application API endpoints.

**JWT Token Configuration:**

- Token type: Bearer
- Signing algorithm: HS256
- Token expiration: 1 hour
- JWT secret: Configured using an environment variable.

### 6. Validation and Exception Handling

- Product name validation.
- Price validation.
- Quantity validation.
- Category ID validation.
- Registration request validation.
- Login request validation.
- Resource-not-found error handling.

### 7. API Documentation

Swagger UI provides interactive API documentation and allows testing endpoints directly from the browser.

**Swagger URL:**

http://localhost:8080/swagger-ui/index.html

---

## Project Structure

```text
ecommerce-backend/
│
├── src/
│   └── main/
│       ├── java/com/student/shop/
│       │   ├── category/
│       │   │   ├── Category.java
│       │   │   ├── CategoryController.java
│       │   │   └── CategoryRepository.java
│       │   │
│       │   ├── product/
│       │   │   ├── Product.java
│       │   │   ├── ProductController.java
│       │   │   ├── ProductRepository.java
│       │   │   ├── ProductRequest.java
│       │   │   └── ProductService.java
│       │   │
│       │   ├── user/
│       │   │   ├── User.java
│       │   │   ├── UserRepository.java
│       │   │   ├── RegisterRequest.java
│       │   │   ├── LoginRequest.java
│       │   │   ├── LoginResponse.java
│       │   │   ├── UserResponse.java
│       │   │   ├── UserService.java
│       │   │   ├── AuthService.java
│       │   │   └── AuthController.java
│       │   │
│       │   ├── security/
│       │   │   ├── JwtService.java
│       │   │   ├── JwtAuthenticationFilter.java
│       │   │   └── CustomUserDetailsService.java
│       │   │
│       │   ├── config/
│       │   │   └── SecurityConfig.java
│       │   │
│       │   ├── fakestore/
│       │   ├── shared/
│       │   └── ShopApplication.java
│       │
│       └── resources/
│           └── application.properties
│
├── postman/
├── pom.xml
└── README.md
```

---

## Database Configuration

**Database:** MySQL

**Database Name:** `ecommerce_db`

Create the database:

```sql
CREATE DATABASE ecommerce_db;
```

Select the database:

```sql
USE ecommerce_db;
```

### Database Tables

The application uses the following main tables:

1. `categories`
2. `products`
3. `users`

Hibernate JPA automatically manages entity table updates using the configured schema-generation strategy.

### Categories Table

|  ID | Name        | Description                        |
| --: | ----------- | ---------------------------------- |
|   1 | Electronics | Electronic devices and accessories |
|   2 | Smartphones | Smartphones and mobile accessories |

### Products Table

Final verified database snapshot:

|  ID | Product Name       | Description        | Price (INR) | Quantity | Category ID |
| --: | ------------------ | ------------------ | ----------: | -------: | ----------: |
|   3 | Samsung Galaxy S25 | Samsung smartphone |   85,000.00 |       15 |           1 |

### Users Table

Stores registered user information.

| Field      | Description                 |
| ---------- | --------------------------- |
| id         | Primary key                 |
| name       | Registered user's name      |
| email      | Unique email address        |
| password   | BCrypt-hashed password      |
| role       | User role, default CUSTOMER |
| created_at | Account creation timestamp  |

**Important:** Passwords are stored as BCrypt hashes, not plain text.

### Database Relationship

```text
       CATEGORIES
   -------------------
   id (Primary Key)
   name
   description
          |
          | One-to-Many
          |
          v
        PRODUCTS
   -------------------
   id (Primary Key)
   name
   description
   price
   quantity
   image_url
   category_id (Foreign Key)


          USERS
   -------------------
   id (Primary Key)
   name
   email (Unique)
   password
   role
   created_at
```

### Verify Product and Category Relationship

```sql
SELECT
    p.id,
    p.name,
    p.price,
    p.quantity,
    c.name AS category_name
FROM products p
JOIN categories c
ON p.category_id = c.id;
```

---

## Run the Application

### Prerequisites

- Java 21 or later
- Maven
- MySQL Server
- Postman

### Step 1: Clone the Repository

```bash
git clone https://github.com/Ramcharan0567/ecommerce-backend.git
```

### Step 2: Navigate to the Project

```bash
cd ecommerce-backend
```

### Step 3: Configure MySQL

Open:

`src/main/resources/application.properties`

Configure the MySQL connection using your local credentials.

Do not commit database passwords or private credentials to GitHub.

### Step 4: Configure JWT Secret

Generate a secure Base64 secret:

```bash
openssl rand -base64 32
```

Set it as an environment variable:

```bash
export JWT_SECRET="YOUR_GENERATED_SECRET"
```

The application expects these properties in `application.properties`:

```properties
app.jwt.secret=${JWT_SECRET}
app.jwt.expiration-ms=3600000
```

Keep the environment variable configured in the same Terminal session used to start Spring Boot.

### Step 5: Compile the Project

```bash
mvn clean compile
```

### Step 6: Run the Application

```bash
mvn spring-boot:run
```

The application runs at:

http://localhost:8080

---

## REST API Endpoints

### Authentication APIs

| Method | Endpoint             | Description                        | Authentication |
| ------ | -------------------- | ---------------------------------- | -------------- |
| POST   | `/api/auth/register` | Register a new user                | Public         |
| POST   | `/api/auth/login`    | Authenticate user and generate JWT | Public         |

### Product APIs

| Method | Endpoint                                                   | Description            |
| ------ | ---------------------------------------------------------- | ---------------------- |
| POST   | `/api/products`                                            | Create product         |
| GET    | `/api/products`                                            | Get paginated products |
| GET    | `/api/products/{id}`                                       | Get product by ID      |
| PUT    | `/api/products/{id}`                                       | Update product         |
| DELETE | `/api/products/{id}`                                       | Delete product         |
| GET    | `/api/products/search?name=Samsung`                        | Search products        |
| GET    | `/api/products/category/{categoryId}`                      | Filter by category     |
| GET    | `/api/products/price-range?minPrice=50000&maxPrice=100000` | Filter by price        |

### Category APIs

| Method | Endpoint               | Description        |
| ------ | ---------------------- | ------------------ |
| POST   | `/api/categories`      | Create category    |
| GET    | `/api/categories`      | Get all categories |
| GET    | `/api/categories/{id}` | Get category by ID |
| PUT    | `/api/categories/{id}` | Update category    |

**Note:** Product and category endpoints require authentication under the current Spring Security configuration. Role-based restrictions for administrative operations are a planned improvement.

---

## JWT Authentication Guide

### 1. Register a New User

**POST** `/api/auth/register`

```json
{
  "name": "Rahul",
  "email": "rahul@example.com",
  "password": "Rahul@123"
}
```

A successful registration returns `201 Created`.

Example response:

```json
{
  "id": 1,
  "name": "Rahul",
  "email": "rahul@example.com",
  "role": "CUSTOMER",
  "createdAt": "2026-12-31T12:00:00"
}
```

### 2. Login

**POST** `/api/auth/login`

```json
{
  "email": "rahul@example.com",
  "password": "Rahul@123"
}
```

A successful login returns `200 OK`.

Example response:

```json
{
  "token": "YOUR_JWT_TOKEN",
  "tokenType": "Bearer",
  "expiresIn": 3600000
}
```

### 3. Access Protected APIs

After successful login, copy the JWT token.

In Postman:

1. Open a protected API request.
2. Select the Authorization tab.
3. Choose Bearer Token.
4. Paste the JWT token.
5. Send the request.

Example:

```http
GET /api/products
Authorization: Bearer YOUR_JWT_TOKEN
```

A valid token allows the authenticated request to proceed.

### Authentication Testing

| Test                                     | Expected Result        |
| ---------------------------------------- | ---------------------- |
| Register a new user                      | 201 Created            |
| Login with valid credentials             | 200 OK                 |
| Login with incorrect credentials         | Authentication failure |
| Access protected endpoint with valid JWT | Successful response    |
| Access protected endpoint without JWT    | 401 Unauthorized       |

---

## Product API Examples

### 1. Create Category

**POST** `/api/categories`

```json
{
  "name": "Electronics",
  "description": "Electronic devices and accessories"
}
```

### 2. Create Product

**POST** `/api/products`

```json
{
  "name": "Samsung Galaxy S25",
  "description": "Samsung smartphone",
  "price": 85000,
  "categoryId": 1,
  "imageUrl": "https://example.com/samsung.jpg",
  "quantity": 15
}
```

### 3. Update Product

**PUT** `/api/products/3`

```json
{
  "name": "Samsung Galaxy S25 Updated",
  "description": "Updated Samsung smartphone",
  "price": 82000,
  "categoryId": 1,
  "imageUrl": "https://example.com/samsung.jpg",
  "quantity": 20
}
```

### 4. Retrieve All Products

**GET** `/api/products`

### 5. Search Products

**GET** `/api/products/search?name=Samsung`

### 6. Filter Products by Category

**GET** `/api/products/category/1`

### 7. Filter Products by Price

**GET** `/api/products/price-range?minPrice=50000&maxPrice=100000`

### 8. Pagination

```http
GET /api/products?page=0&size=5
```

### 9. Sorting

```http
GET /api/products?page=0&size=5&sortBy=price&direction=asc
```

### 10. Delete Product

**DELETE** `/api/products/3`

---

## API Testing

The application APIs have been tested using Postman.

### Product CRUD Testing

| Operation              | HTTP Method | Result |
| ---------------------- | ----------- | ------ |
| Create Product         | POST        | Passed |
| Retrieve Products      | GET         | Passed |
| Retrieve Product by ID | GET         | Passed |
| Update Product         | PUT         | Passed |
| Delete Product         | DELETE      | Passed |

### Authentication Testing

| Operation                      | Result      |
| ------------------------------ | ----------- |
| User registration              | Passed      |
| BCrypt password hashing        | Implemented |
| User login                     | Passed      |
| JWT generation                 | Passed      |
| JWT Bearer authentication      | Passed      |
| Protected product API with JWT | Passed      |
| Swagger UI access              | Passed      |

### Verified Product Testing

**Samsung Galaxy S25**

- Product ID: 3
- Price: ₹85,000
- Quantity: 15
- Category: Electronics

**iPhone 16**

- Product ID: 4
- Initial price: ₹79,999
- Initial quantity: 20
- Updated name: iPhone 16 Updated
- Updated price: ₹74,999
- Updated quantity: 25
- Subsequently deleted successfully.

Final verified database state: Samsung Galaxy S25 remains in the products table.

---

## Build Verification

The project was successfully compiled using:

```bash
mvn clean compile
```

Build result:

```text
BUILD SUCCESS
```

The application also started successfully on port `8080`, connected to MySQL, and successfully generated and validated JWT tokens during API testing.

---

## Future Improvements

- Role-based authorization for administrators and customers.
- Swagger JWT Authorize configuration.
- Shopping cart management.
- Order management.
- Payment gateway integration using Razorpay.
- Automated unit and integration testing.
- Improved centralized exception handling.
- Cloud deployment using Railway or another cloud platform.

---

## Author

**Sri Ram Charan**

GitHub: https://github.com/Ramcharan0567

Repository: https://github.com/Ramcharan0567/ecommerce-backend

## License

This project is developed for educational and learning purposes.

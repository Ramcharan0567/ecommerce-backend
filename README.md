# E-Commerce Backend API

A RESTful E-Commerce Backend application developed using **Java 21, Spring Boot, Spring Data JPA, Hibernate and MySQL**. The application provides product and category management, database relationships, search, filtering, pagination, sorting and interactive API documentation.

## Technologies Used

- Java 21
- Spring Boot 3.4.2
- Spring Web
- Spring Data JPA
- Hibernate ORM
- MySQL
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
- Delete categories.

### 3. Product and Category Relationship

Implemented a one-to-many and many-to-one relationship using Spring Data JPA.

- One category can contain multiple products.
- Each product belongs to a category.
- Products store the category reference using `category_id`.
- Category information can be retrieved along with product details.

### 4. Advanced Repository Features

- Search products by name.
- Filter products by category ID.
- Filter products using minimum and maximum prices.
- Pagination.
- Sorting.

### 5. Validation and Exception Handling

- Product name validation.
- Price validation.
- Quantity validation.
- Category ID validation.
- Centralized exception handling.
- Resource-not-found error handling.

### 6. API Documentation

Swagger UI provides interactive API documentation and allows testing endpoints directly from the browser.

Swagger URL:

`http://localhost:8080/swagger-ui/index.html`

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
│       │   │   ├── CategoryRepository.java
│       │   │   └── CategoryService.java
│       │   │
│       │   ├── product/
│       │   │   ├── Product.java
│       │   │   ├── ProductController.java
│       │   │   ├── ProductRepository.java
│       │   │   ├── ProductRequest.java
│       │   │   └── ProductService.java
│       │   │
│       │   ├── fakestore/
│       │   ├── config/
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

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE ecommerce_db;
```

Configure the database connection in:

`src/main/resources/application.properties`

Set your MySQL username and password using the configuration expected by your application. Do not commit private credentials to GitHub.

## Run the Application

### Prerequisites

- Java 21 or later
- Maven
- MySQL Server
- Postman (for API testing)

### Step 1: Clone the repository

```bash
git clone https://github.com/Ramcharan0567/ecommerce-backend.git
```

### Step 2: Navigate to the project

```bash
cd ecommerce-backend
```

### Step 3: Compile the project

```bash
mvn clean compile
```

### Step 4: Run the application

```bash
mvn spring-boot:run
```

The application runs at:

`http://localhost:8080`

## REST API Endpoints

### Product APIs

| Method | Endpoint                                                   | Description            |
| ------ | ---------------------------------------------------------- | ---------------------- |
| POST   | `/api/products`                                            | Create product         |
| GET    | `/api/products`                                            | Get paginated products |
| GET    | `/api/products/{id}`                                       | Get product by ID      |
| PUT    | `/api/products/{id}`                                       | Update product         |
| DELETE | `/api/products/{id}`                                       | Delete product         |
| GET    | `/api/products/search?term=Samsung`                        | Search products        |
| GET    | `/api/products/category/{categoryId}`                      | Filter by category     |
| GET    | `/api/products/price-range?minPrice=50000&maxPrice=100000` | Filter by price        |

### Category APIs

| Method | Endpoint               | Description        |
| ------ | ---------------------- | ------------------ |
| POST   | `/api/categories`      | Create category    |
| GET    | `/api/categories`      | Get all categories |
| GET    | `/api/categories/{id}` | Get category by ID |
| PUT    | `/api/categories/{id}` | Update category    |
| DELETE | `/api/categories/{id}` | Delete category    |

## Sample API Requests

### Create Category

**POST** `/api/categories`

```json
{
  "name": "Electronics",
  "description": "Electronic devices and accessories"
}
```

### Create Product

**POST** `/api/products`

```json
{
  "name": "Samsung Galaxy S25",
  "description": "Samsung smartphone",
  "price": 82000,
  "categoryId": 1,
  "imageUrl": "https://example.com/samsung.jpg",
  "quantity": 20
}
```

## API Testing

The APIs were tested using Postman.

Testing includes:

- Product creation, retrieval, updating and deletion.
- Category creation, retrieval and updating.
- Product-category relationship.
- Category-based filtering.
- Price-range filtering.
- Product search.
- API response status verification.

## Build Verification

The project was successfully compiled using:

```bash
mvn clean compile
```

Expected result:

```text
BUILD SUCCESS
```

## Future Improvements

- User registration and authentication.
- Role-based authorization.
- Shopping cart management.
- Order management.
- Payment gateway integration.
- Automated unit and integration testing.
- Cloud deployment using Railway.

## Author

**Sri Ram Charan**

GitHub: https://github.com/Ramcharan0567

## License

This project is developed for educational and learning purposes.

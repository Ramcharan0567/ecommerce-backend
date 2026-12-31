# E-Commerce Backend API

A RESTful E-Commerce Backend application developed using **Java 21, Spring Boot 3.4.2, Spring Data JPA, Hibernate, and MySQL 9.5**.

The application provides product and category management, relational database integration, search, filtering, pagination, sorting, validation, exception handling, and interactive API documentation.

## Technologies Used

- Java 21
- Spring Boot 3.4.2
- Spring Web
- Spring Data JPA
- Hibernate ORM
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

### 5. Validation and Exception Handling

- Product name validation.
- Price validation.
- Quantity validation.
- Category ID validation.
- Centralized exception handling.
- Resource-not-found error handling.
- Validation error responses.

### 6. API Documentation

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
│       │   ├── fakestore/
│       │   ├── config/
│       │   ├── shared/
│       │   └── ShopApplication.java
│       │
│       └── resources/
│           └── application.properties
│
├── postman/
│   └── collections/
│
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

The database contains two main tables:

1. `categories`
2. `products`

### Categories Table

|  ID | Name        | Description                        |
| --: | ----------- | ---------------------------------- |
|   1 | Electronics | Electronic devices and accessories |
|   2 | Smartphones | Smartphones and mobile accessories |

### Products Table

The following is the final verified database snapshot:

|  ID | Product Name       | Description        | Price (INR) | Quantity | Category ID |
| --: | ------------------ | ------------------ | ----------: | -------: | ----------: |
|   3 | Samsung Galaxy S25 | Samsung smartphone |   85,000.00 |       15 |           1 |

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
```

**Foreign Key Constraint:**

```sql
FOREIGN KEY (category_id)
REFERENCES categories(id);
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

### Database Verification Results

The database was tested directly using MySQL.

- Two category records were verified.
- Product creation was verified.
- Product update was verified.
- Product deletion was verified.
- Product-category foreign-key relationship was verified.
- The final database snapshot contains one product and two categories.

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

Configure your database connection using your local MySQL credentials.

Do not publish database passwords or other private credentials to GitHub. Use environment variables for sensitive configuration.

### Step 4: Compile the Project

```bash
mvn clean compile
```

### Step 5: Run the Application

```bash
mvn spring-boot:run
```

The application runs at:

http://localhost:8080

---

## REST API Endpoints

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

### Pagination

```http
GET /api/products?page=0&size=5
```

### Sorting

```http
GET /api/products?page=0&size=5&sortBy=price&direction=asc
```

### Category APIs

| Method | Endpoint               | Description        |
| ------ | ---------------------- | ------------------ |
| POST   | `/api/categories`      | Create category    |
| GET    | `/api/categories`      | Get all categories |
| GET    | `/api/categories/{id}` | Get category by ID |
| PUT    | `/api/categories/{id}` | Update category    |

---

## Sample API Requests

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

### 8. Delete Product

**DELETE** `/api/products/3`

---

## API Testing

The application APIs were tested using Postman.

### Product CRUD Testing

| Operation              | HTTP Method | Result |
| ---------------------- | ----------- | ------ |
| Create Product         | POST        | Passed |
| Retrieve Products      | GET         | Passed |
| Retrieve Product by ID | GET         | Passed |
| Update Product         | PUT         | Passed |
| Delete Product         | DELETE      | Passed |

### Verified Product Testing

The following test records were created and verified:

**Samsung Galaxy S25**

- Product ID: 3
- Price: ₹85,000
- Quantity: 15
- Category: Electronics

**iPhone 16**

- Product ID: 4
- Initial price: ₹79,999
- Initial quantity: 20

The iPhone 16 record was successfully updated to:

- Product Name: iPhone 16 Updated
- Price: ₹74,999
- Quantity: 25

The updated record was verified directly in MySQL and subsequently deleted successfully.

**Final database state:** Samsung Galaxy S25 remains in the products table.

### API Response Verification

The following response statuses were observed during testing:

- `200 OK` – Successful GET and PUT requests.
- `201 Created` – Successful POST request.
- Successful DELETE operation, verified by querying MySQL and confirming the deleted record no longer existed.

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

The Spring Boot application also started successfully on port `8080` and connected to MySQL.

---

## Future Improvements

- User registration and authentication.
- Spring Security integration.
- CSRF protection where applicable.
- Role-based authorization.
- Shopping cart management.
- Order management.
- Payment gateway integration.
- Automated unit and integration testing.
- Cloud deployment using Railway or other cloud platforms.

---

## Author

**Sri Ram Charan**

GitHub: https://github.com/Ramcharan0567

Repository: https://github.com/Ramcharan0567/ecommerce-backend

## License

This project is developed for educational and learning purposes.

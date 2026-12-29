# E-commerce Backend — Spring Boot

A fresh Spring Boot implementation of the 29-Dec task: FakeStore API integration, local Product CRUD, validation, centralized exception handling, HTTP status codes, and pagination.

## Requirements
- Java 21
- Maven 3.9+
- MySQL 8+

## Run
1. Create a MySQL user/database, or allow the configured URL to create `ecommerce_db`.
2. Update `DB_USERNAME` and `DB_PASSWORD` if your local MySQL credentials differ.
3. Run:

   ```bash
   ./mvnw spring-boot:run
   ```

   On Windows use `mvnw.cmd spring-boot:run`.

Environment variables:
- `DB_URL` (default `jdbc:mysql://localhost:3306/ecommerce_db?createDatabaseIfNotExist=true`)
- `DB_USERNAME` (default `root`)
- `DB_PASSWORD` (default `root`)

## Local product endpoints

Base URL: `http://localhost:8080/api/products`

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/products` | Create a product |
| GET | `/api/products?page=0&size=5` | Get paginated products |
| GET | `/api/products/{id}` | Get one product |
| PUT | `/api/products/{id}` | Replace product details |
| DELETE | `/api/products/{id}` | Delete a product |
| GET | `/api/products/search?name=phone` | Search product names |

Example POST/PUT JSON:

```json
{
  "name": "Wireless Mouse",
  "description": "Bluetooth mouse",
  "price": 799.00,
  "category": "Electronics",
  "imageUrl": "https://example.com/mouse.jpg",
  "quantity": 12
}
```

## FakeStore API endpoints

These read from the public FakeStore API; they do not save records into your MySQL database.

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/fakestore/products` | Get all FakeStore products |
| GET | `/api/fakestore/products/{id}` | Get one FakeStore product |

## Postman checks
1. Start the Spring Boot app.
2. Send the sample POST request above.
3. Call GET `/api/products` and note the generated ID.
4. Call GET `/api/products/{id}`.
5. Send PUT `/api/products/{id}` with changed values.
6. Call GET `/api/products/search?name=mouse`.
7. Call GET `/api/products?page=0&size=2`.
8. Call DELETE `/api/products/{id}`; expect HTTP 204.
9. Send a POST with a blank `name` or negative `price`; expect HTTP 400.
10. Call GET `/api/products/999999`; expect HTTP 404.
11. Call GET `/api/fakestore/products`; expect data from FakeStore.

## Before submitting
- Replace the sample database password with your own local credentials; do not commit passwords.
- Run the app and test every endpoint in Postman.
- Understand the controller, service, repository, and exception-handler flow.
- Add your own explanation/screenshots and make any changes required by your trainer's exact instructions.
- Do not claim the project is tested unless you have run it in your environment.

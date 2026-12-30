# 🎮 Video Game Store API

**Developer:** Ricardo Rios  
**Program:** Year Up United  
**Project:** Capstone 3 – E-Commerce API and Site

## 📖 Project Overview

The Video Game Store API is a RESTful e-commerce backend built using
Java, Spring Boot, and MySQL.

For this project, I assumed the role of a backend developer working
with an existing e-commerce application. My responsibilities included
fixing existing bugs, implementing new features, managing database
operations, and testing API endpoints.

I successfully completed all five development phases, including the
optional features and bonus shopping cart functionality.

![Homepage](screenshots/homepage.png)

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Backend development |
| Spring Boot | Application framework |
| Spring Data JPA | Database operations |
| Spring Security | Authentication and authorization |
| JWT | Token-based authentication |
| MySQL | Database management |
| Maven | Dependency management |
| JUnit 5 | Unit testing |
| Mockito | Mocking dependencies |
| Insomnia | API testing |
| Git and GitHub | Version control |
| IntelliJ IDEA | Development environment |

---

## 🚀 Features

### Phase 1 – Category Management

- Retrieve all categories.
- Retrieve a category by ID.
- Retrieve products by category.
- Create new categories.
- Update existing categories.
- Delete categories.
- Restrict category modifications to administrators.

### Phase 2 – Bug Fixes

- Fixed product searches excluding non-featured products.
- Fixed product inventory quantities failing to update.
- Created regression tests using JUnit and Mockito.

### Phase 3 – Shopping Cart

- Retrieve the authenticated user's shopping cart.
- Add products to the cart.
- Automatically increase quantities for existing products.
- Update product quantities.
- Calculate individual line totals and cart totals.
- Clear the shopping cart.
- Persist shopping cart information between sessions.

### Phase 4 – User Profiles

- Retrieve authenticated user information.
- Update personal information.
- Update shipping information.
- Restrict users to their own profiles.

### Phase 5 – Checkout

- Convert shopping cart items into an order.
- Retrieve shipping information from the customer's profile.
- Generate and save order records.
- Create individual order line items.
- Automatically clear the shopping cart after checkout.
- Prevent checkout when the cart is empty.
- Use transactional processing to maintain database consistency.

---

## 🏗️ Application Architecture

The application follows a layered architecture that separates
responsibilities between different components.

```mermaid
flowchart TD
    A[Website or Insomnia] --> B[Controller]
    B --> C[Service]
    C --> D[Repository]
    D --> E[(MySQL Database)]
    E --> D
    D --> C
    C --> B
    B --> A
```

| Layer | Responsibility |
|---|---|
| Controller | Handles HTTP requests and responses |
| Service | Contains business logic |
| Repository | Communicates with the database |
| Model | Represents application data |

---

## 📸 Application Screenshots

### Product Filtering

Customers can filter products by category, minimum price,
maximum price, and subcategory.

![Product Filtering](screenshots/product-filter.png)

### Shopping Cart

Customers can add products to their shopping cart and
maintain individual product quantities.

![Shopping Cart](screenshots/shopping-cart.png)

### User Profile

Authenticated customers can view and update their
personal information.

![User Profile](screenshots/user-profile.png)

### Shopping Cart Total

The backend calculates individual line totals and
the overall shopping cart total.

![Cart Total](screenshots/cart-total.png)

### Successful Checkout

A successful checkout creates an order and returns
a 201 Created response.

![Checkout](screenshots/checkout.png)

### Empty Cart Validation

Attempting to checkout with an empty cart returns
a 400 Bad Request response.

![Empty Cart](screenshots/empty-cart.png)

### Database Records

Orders and order line items are stored in MySQL.

![Order Records](screenshots/order-records.png)

---

## 🔗 API Endpoints

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/register` | Register a new user |
| POST | `/login` | Authenticate a user |

### Categories

| Method | Endpoint | Access |
|---|---|---|
| GET | `/categories` | Public |
| GET | `/categories/{id}` | Public |
| GET | `/categories/{id}/products` | Public |
| POST | `/categories` | Admin |
| PUT | `/categories/{id}` | Admin |
| DELETE | `/categories/{id}` | Admin |

### Products

| Method | Endpoint | Access |
|---|---|---|
| GET | `/products` | Public |
| GET | `/products/{id}` | Public |
| POST | `/products` | Admin |
| PUT | `/products/{id}` | Admin |
| DELETE | `/products/{id}` | Admin |

### Shopping Cart

| Method | Endpoint | Description |
|---|---|---|
| GET | `/cart` | Retrieve shopping cart |
| POST | `/cart/products/{productId}` | Add product |
| PUT | `/cart/products/{productId}` | Update quantity |
| DELETE | `/cart` | Clear shopping cart |

### User Profile

| Method | Endpoint | Description |
|---|---|---|
| GET | `/profile` | Retrieve profile |
| PUT | `/profile` | Update profile |

### Orders

| Method | Endpoint | Description |
|---|---|---|
| POST | `/orders` | Complete checkout |

Shopping cart, profile, and order endpoints require authentication.

---

## 💡 Interesting Piece of Code

One of the most interesting pieces of code I implemented was
the checkout process inside my OrderService class.

```java
Order savedOrder = orderRepository.save(order);

for (ShoppingCartItem item : cart.getItems().values()) {
    OrderLineItem lineItem = new OrderLineItem();

    lineItem.setOrderId(savedOrder.getOrderId());
    lineItem.setProductId(item.getProductId());
    lineItem.setSalesPrice(item.getProduct().getPrice());
    lineItem.setQuantity(item.getQuantity());
    lineItem.setDiscount(item.getDiscountPercent());

    orderLineItemRepository.save(lineItem);
}

shoppingCartService.clearCart(userId);

return savedOrder;
```

### Why I chose this code

This section challenged me to combine multiple concepts that I
learned throughout the program.

- Object-oriented programming
- Dependency injection
- Enhanced for-each loops
- HashMaps and collections
- Database relationships
- Spring Data JPA
- Transaction management

The order is saved first so that MySQL generates a unique order ID.
That ID is then assigned to every order line item created during
checkout.

Once all products have been saved, the customer's shopping cart
is cleared.

I also used the `@Transactional` annotation on the checkout method
to allow database operations to roll back if a runtime exception
occurs during checkout.

---

## 🐛 Challenges and Solutions

### Challenge 1 – Missing Products

The product search endpoint returned only featured products,
even when customers did not specify any search filters.

| Measurement | Before Fix | After Fix |
|---|---:|---:|
| Featured products | 24 | 24 |
| Non-featured products | 0 | 38 |
| Total products | 24 | 62 |

**Solution**

I identified an unnecessary stream filter that excluded
non-featured products.

```java
.filter(Product::isFeatured)
```

I removed the filter and created a regression test to verify
that both featured and non-featured products were returned.

### Challenge 2 – Product Stock Updates

Administrators could update product information, but inventory
quantities remained unchanged.

**Solution**

I discovered that the stock setter was missing from the product
update method.

```java
existing.setStock(product.getStock());
```

I added the missing setter and created a unit test to verify
that the stock quantity updated correctly.

### Challenge 3 – Checkout and Database Relationships

The checkout process required combining information from
multiple services and database tables.

**Solution**

I created Order and OrderLineItem entities and used the generated
order ID to establish the relationship between an order and
its purchased products.

---

## 🧪 Testing

### Insomnia

I used Insomnia to test API functionality across all five phases.

Testing included:

- Authentication and authorization
- CRUD operations
- Product filtering
- Shopping cart management
- Profile updates
- Checkout processing
- HTTP error handling


## ⚙️ Installation and Setup

### Prerequisites

- Java 17
- MySQL
- IntelliJ IDEA
- Git
- Insomnia

### 1. Clone the Repository

```bash
git clone https://github.com/RicardoR1210/video-game-store-api.git
```

### 2. Configure the Database

Open MySQL Workbench and execute the following database script.

```text
database/create_database_videogamestore.sql
```

> Warning: This script drops and recreates the videogamestore
> database. Back up any existing data before running it.

### 3. Configure Application Properties

Navigate to:

```text
src/main/resources/application.properties
```

Example configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/videogamestore
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

Configure the `DB_PASSWORD` environment variable in IntelliJ
using your local MySQL password.

### 4. Run the Application

Open the project in IntelliJ, load the Maven dependencies,
and run the Spring Boot application.

The API will be available at:

```text
http://localhost:8080
```

### 5. Test the API

Use Insomnia to send requests to the available endpoints.

The frontend client and Insomnia collection are provided
separately in the Year Up capstone starter files.

---

## 📚 What I Learned

Throughout this project, I strengthened my understanding of:

- RESTful API development
- Spring Boot and dependency injection
- Layered application architecture
- Authentication and authorization
- Spring Data JPA
- Relational databases
- Java streams and collections
- Unit testing with JUnit and Mockito
- Debugging existing applications
- Transaction management
- GitHub project management

This project gave me experience working with an existing codebase,
identifying bugs, and implementing new features while maintaining
the application's existing structure.

---

## 🔮 Future Improvements

- Display shopping cart totals on the frontend.
- Implement a frontend checkout button.
- Add customer order history.
- Add inventory validation during checkout.
- Implement low-stock notifications.
- Expand automated test coverage.
- Add product reviews and ratings.

---

## 👨‍💻 Author

**Ricardo Rios**

Year Up United – Software Development

[GitHub Profile](https://github.com/RicardoR1210)

---

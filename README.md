# Foodstore — Smart Grocery Shopping Platform

## Overview

**Foodstore** is a Spring Boot-based online grocery store that allows users to purchase food products based on their personal daily calorie requirements.

The application calculates each user's estimated daily calorie needs based on their gender, age, height, weight, and physical activity level. Users can browse products, manage their shopping carts, track nutritional information, and estimate how many days their selected groceries will last.

The application also provides user authentication, role-based access control, order management, and purchase history.

The project was developed as a personal portfolio project to practice Java, Spring Boot, Spring Security, database management, and backend application development.

## Key Features

### 1. User Registration and Authentication

Users can create an account by providing personal information:

| Field | Description |
|---|---|
| Name | User's name |
| Email | Unique email address |
| Password | Account password |
| Gender | User's gender |
| Date of Birth | User's date of birth |
| Height | Height in centimeters |
| Weight | Weight in kilograms |
| Physical Activity | Activity level selected from a dropdown list |

The application uses this information to calculate the user's Basal Metabolic Rate (BMR) and estimate their daily calorie requirements based on physical activity.

Users can also access their profiles and update their personal information.

### 2. User Roles and Permissions

The application supports three user roles:

- **Anonymous** — users who are not logged in.
- **USER** — registered and authenticated customers.
- **ADMIN** — administrators with access to all application pages.

#### Anonymous Users

- Browse available products.
- Search for products.
- Sort products by name, price, and calorie content.
- Browse different product categories.

#### Registered Users

In addition to anonymous user features:

- Add products to the shopping cart.
- Increase and decrease product quantities.
- Remove individual products or clear the entire cart.
- View their shopping cart.
- Complete the checkout process.
- View order confirmation details.
- Access their order history.
- View their personal profile and update registration information.
- See their recommended daily calorie intake in the application header.

#### Administrators

Administrators have access to all application pages. Additional administrative functionality is planned for future development.

### 3. Personalized Calorie Calculation

One of the main features of Foodstore is personalized calorie calculation.

The application estimates the user's daily calorie requirements using the following information:

- Gender
- Age
- Weight
- Height
- Physical activity level

The calculation is based on BMR (Basal Metabolic Rate), adjusted according to the user's physical activity level.

The recommended daily calorie intake is displayed in the application header.

### 4. Product Catalog

Users can browse the available grocery products.

Product catalog functionality includes:

- Product search.
- Sorting by name.
- Sorting by price.
- Sorting by calorie content.
- Product categories.
- Product information, including price, weight, and calorie content.

### 5. Smart Shopping Cart

The shopping cart is implemented using an individual session-scoped service for each customer.

The cart stores products in a `Map<Product, Integer>`, where each product is associated with its selected quantity.

Shopping cart functionality:

- Add products to the cart.
- Increase or decrease product quantities.
- Remove individual products.
- Remove all products.
- Automatically calculate the total price.
- Calculate the total calorie content.
- Estimate how many days the selected groceries will last based on the user's daily calorie requirements.

The estimated food supply duration is calculated dynamically using the user's personal calorie requirements.

### 6. Checkout and Order Management

Users can place orders directly from their shopping carts.

The checkout process includes:

1. Retrieving the authenticated user.
2. Retrieving the products from the shopping cart.
3. Recalculating product prices and calorie values using current database information.
4. Calculating the total order price and calorie content.
5. Creating a new order.
6. Saving individual products as order items.
7. Clearing the shopping cart after successful order creation.
8. Redirecting the user to the order confirmation page.

**No real payment processing is integrated.** The checkout process simulates an order placement without performing actual financial transactions.

Each order contains:

- Unique order number (UUID).
- Customer information.
- Order status.
- Total amount.
- Total calorie content.
- Estimated delivery time.
- Order creation and update timestamps.

### 7. Order History

Registered users can access their personal order history.

The order history provides information about previous purchases, including:

- Order number.
- Order creation date.
- Order status.
- Purchased products.
- Product quantities.
- Individual product prices.
- Total order amount.
- Total calorie content.
- Estimated delivery time.

Users can also open individual orders to view their details.

### 8. Data Persistence and Relationships

The application uses a relational MySQL database with Hibernate and Spring Data JPA.

The main database entities include:

| Entity | Description |
|---|---|
| User | Registered users and their personal information |
| Product | Grocery products available in the store |
| Order | General information about customer orders |
| OrderItem | Individual products included in each order |

Entity relationships:

- One `User` can have multiple `Order` records.
- One `Order` can contain multiple `OrderItem` records.
- One `Product` can be associated with multiple `OrderItem` records.

Product information such as name, price, and calorie content is stored in `OrderItem` as a snapshot of the product at the time of purchase. This ensures that historical order information remains available even if the original product is subsequently modified or removed.

Orders are identified by UUID-based order numbers.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Main programming language |
| Spring Boot | Application framework |
| Spring MVC | Web application architecture |
| Spring Security | Authentication and authorization |
| Spring Data JPA | Database access and repository management |
| Hibernate | ORM and entity management |
| MySQL | Relational database |
| Thymeleaf | Server-side HTML rendering |
| HTML5 | Application page structure |
| CSS3 | Styling and responsive layouts |

## Project Structure

The application follows a layered architecture, separating controllers, business logic, database access, and domain entities.

Main components include:

- **Controllers** — handle HTTP requests and coordinate application operations.
- **Services** — contain business logic, including shopping cart management and order creation.
- **Repositories** — provide database access through Spring Data JPA.
- **Entities** — represent database tables and their relationships.
- **Templates** — Thymeleaf HTML pages used to render the application's frontend.

## Future Improvements

The following features are planned for future development:

- **Admin Dashboard** — a dedicated administration panel with store statistics.
- **Product Management** — creating, editing, and deleting products.
- **Category Management** — managing product categories.
- **Inventory Management** — tracking product availability and stock quantities.
- **Automated Order Status Updates** — automatically changing order statuses based on the time elapsed since order creation.
- **Order Cancellation** — allowing users to cancel orders before processing begins.
- **Order Tracking** — displaying order progress and delivery estimates.
- **Nutritional Information** — adding protein, carbohydrates, and fat content to products.
- **Meal Planner** — creating personalized daily and weekly meal plans.
- **Product Reviews and Favorites** — allowing customers to rate and save products.
- **Persistent Shopping Cart** — storing registered users' shopping carts in the database.

## Project Goals

Foodstore is an ongoing personal project focused on developing practical backend programming skills and understanding how real-world web applications are structured.

The main goals are to gain experience with:

- Java and object-oriented programming.
- Spring Boot application development.
- Spring Security and role-based authorization.
- Relational database design and entity relationships.
- Hibernate and Spring Data JPA.
- Business logic implementation.
- Session management.
- Transaction management.
- Server-side rendering with Thymeleaf.

---

**Foodstore — Smart Grocery Shopping Platform**

*A personal Java Spring Boot project focused on personalized nutrition, grocery shopping, and order management.*

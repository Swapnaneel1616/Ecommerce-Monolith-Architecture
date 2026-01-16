🛒 E-Commerce Backend API (Modular Monolith)
📖 Overview
This project is a robust, backend E-commerce application built using Java and Spring Boot. It implements a Modular Monolithic Architecture, designed with distinct boundaries between domain entities (User, Product, Cart, Order).

While currently deployed as a single unit, the code is structured to facilitate an easy migration to a Microservices Architecture in the future. It strictly follows the Controller-Service-Repository pattern with DTOs to ensure clean separation of concerns and data integrity.

🏗️ Technical Architecture
The application is structured into four distinct layers to maintain scalability and testability:

Controller Layer: Handles HTTP requests and maps endpoints (REST API).

Service Layer: Contains business logic and transaction management.

Repository Layer: Interfaces with the database using Spring Data JPA.

DTO (Data Transfer Object) Layer: Decouples the internal database entities from the external API responses.

🗂️ Domain Models
The application manages four primary domains:

User Management: Customer registration and profile management.

Product Catalog: Inventory management and product details.

Shopping Cart: Temporary storage of products prior to purchase.

Order Processing: Lifecycle management of customer orders.

🛠️ Tech Stack
Language: Java 17+

Framework: Spring Boot 3.x

Database: MySQL / PostgreSQL (Configurable in application.properties)

ORM: Hibernate / Spring Data JPA

Build Tool: Maven/Gradle

Tools: Lombok, Postman (for testing)

🚀 Key Features & Endpoints
👤 User Module
POST /api/users/register - Register a new customer.

GET /api/users/{id} - Retrieve user profile via DTO.

📦 Product Module
GET /api/products - Fetch all available products.

POST /api/products - Admin: Add new inventory.

PUT /api/products/{id} - Update product details/stock.

🛒 Cart Module
POST /api/cart/{userId}/add - Add item to cart.

DELETE /api/cart/{userId}/remove/{itemId} - Remove item.

GET /api/cart/{userId} - View current cart state.

🧾 Order Module
POST /api/orders/{userId} - Convert Cart to Order (Checkout).

GET /api/orders/{userId} - View order history.

🛍️ Spring Boot Microservices: Professional E-Commerce Platform
Welcome to the repository of my End-to-End Microservices Capstone Project. This project represents a comprehensive deep-dive into cloud-native architecture. It goes beyond simple CRUD operations to implement real-world distributed system patterns including Service Discovery, API Gateways, Distributed Tracing, and Fault Tolerance.

👨‍💻 About The Developer
Name: Swapnaneel Role: Aspiring Backend Engineer & Java Specialist Mission: To build scalable, resilient, and efficient software solutions.

I built this project to demonstrate my mastery of the Spring Ecosystem. While inspired by advanced coursework (EmbarkX), this implementation reflects my personal coding standards, architectural decisions, and problem-solving capabilities.

🚀 Technical Roadmap & Achievements
This project was built following a structured roadmap to ensure enterprise-grade quality. Here is what I have implemented:

1. Core Microservices Development
Product Service: Managed using MongoDB for flexible schema design.

Order Service: Relational data integrity using PostgreSQL.

Inventory Service: Real-time stock checking and reservation.

Notification Service: Asynchronous messaging via Kafka/RabbitMQ.

2. Distributed Systems Patterns
Service Discovery: Implemented Netflix Eureka so services can find each other dynamically without hardcoded URLs.

API Gateway: Configured Spring Cloud Gateway as the single entry point, handling routing and load balancing.

Circuit Breaking: Integrated Resilience4j to prevent cascading failures when a downstream service (like Inventory) is slow or down.

3. Observability & Monitoring
Distributed Tracing: Implemented Micrometer & Zipkin to trace requests as they travel through multiple microservices.

Centralized Logging: configured to ensure debugging is possible across different containers.


🛠️ Technology Stack
Backend,"Java 17, Spring Boot 3.x"
Spring Cloud,"Gateway, Eureka, Config Server, OpenFeign"
Databases,"PostgreSQL, MongoDB"
Message Broker,Apache Kafka / RabbitMQ
Security,Keycloak (OAuth2 / OIDC)
DevOps,"Docker, Jib, Docker Compose"
Tools,"Postman, Lombok, Maven"


🌟(Project Highlights)
By exploring this codebase, you will see that I don't just write code; I engineer systems.

📝 Clean Code Principles: The code adheres to SOLID principles. Controller, Service, and Repository layers are strictly separated.

🤔 Complex Problem Solving: I handled distributed transactions (SAGA pattern concepts) to ensure that an Order isn't placed if Inventory is missing.

🎥 Scalability Ready: The entire application is containerized. It can be spun up on any machine with Docker, making it Kubernetes-ready.

🔄 Continuous Learning: I actively maintain this repo, upgrading dependencies and refactoring code as I learn new optimization techniques.




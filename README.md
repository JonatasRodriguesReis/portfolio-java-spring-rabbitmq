# Decoupled Product Processing System

A robust, event-driven microservices architecture built with **Java 21**, **Spring Boot 3.5**, and **RabbitMQ**. This project demonstrates best practices in decoupling services using the Strategy Pattern and scaling consumers horizontally.

## 🚀 Architecture Overview

The system consists of two main services that communicate asynchronously through a message broker:

1.  **Producer API**: A REST interface that receives product data and publishes it to a RabbitMQ exchange. It uses a decoupled interface (`MessageQueueProvider`) to ensure it doesn't depend on a specific broker implementation.
2.  **Consumer Worker**: A background service that listens to the `product-queue`, processes incoming JSON payloads, and persists them into a **PostgreSQL** database.
3.  **Infrastructure**: Managed via Docker Compose, including RabbitMQ (with Management Plugin), PostgreSQL, and pgAdmin.

## 🛠 Tech Stack

* **Language:** Java 21 (LTS)
* **Framework:** Spring Boot 3.5+
* **Messaging:** RabbitMQ (AMQP)
* **Database:** PostgreSQL
* **DevOps:** Docker & Docker Compose
* **Persistence:** Spring Data JPA / Hibernate
* **Configuration:** Spring Profiles (Local/Docker)

## 📋 Features

* **Abstraction Layer**: The messaging logic is hidden behind a generic interface, allowing easy switching between AWS SQS, Kafka, or RabbitMQ.
* **Multi-Stage Docker Builds**: Optimized Dockerfiles that separate the build environment from the runtime environment (JRE), reducing image size and increasing security.
* **Resilience**: Auto-declaration of queues and retry mechanisms to handle startup race conditions.
* **Concurrency**: Consumer configured with scalable thread pools (`3-10` concurrent threads) to handle high-volume spikes.

## 🚦 Getting Started

### Prerequisites

* Docker and Docker Compose installed.
* Java 21 (if running outside Docker).
* Maven 3.9+.

### Setup & Execution

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/JonatasRodriguesReis/portfolio-java-spring-rabbitmq.git](https://github.com/JonatasRodriguesReis/portfolio-java-spring-rabbitmq.git)
    cd portfolio-java-spring-rabbitmq
    ```

2.  **Start the entire stack:**
    ```bash
    docker-compose up -d --build
    ```

3.  **Access the Services:**
    * **Producer API**: `http://localhost:8080`
    * **RabbitMQ Management**: `http://localhost:15672` (User: `admin` | Pass: `admin`)
    * **pgAdmin**: `http://localhost:15432` (User: `admin@admin.com` | Pass: `admin`)

### Database Connection (pgAdmin)

To view the persisted data in pgAdmin:
* **Host**: `postgres` (internal Docker network)
* **Port**: `5432`
* **Database**: `product_db`
* **Username/Password**: `admin`/`admin`

## 📈 Next Steps (Roadmap)

- [ ] Implement **KEDA (Kubernetes Event-driven Autoscaling)** for the Consumer.
- [ ] Add **Dead Letter Exchange (DLX)** for failed message handling.
- [ ] Implement unit and integration tests using **Testcontainers**.
- [ ] Add **Spring Actuator** and **Prometheus** for real-time monitoring.

---
Developed by [Jonatas Reis](https://www.linkedin.com/in/jonatas-reis-a500b3199/)
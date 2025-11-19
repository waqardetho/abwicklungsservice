# Abwicklungsservice – Kroschke Coding Task (Task 1)

This project is a simplified implementation of the **Abwicklungsservice** described in the Kroschke coding exercise.  
The focus is on **Task 1**: orchestrating the shipment of license plates after a successful payment and a successful print.

The service is built with **Spring Boot**, uses **OpenFeign** for calling an external ShippingService, and exposes its API via **OpenAPI/Swagger UI**.

---

## 1. Goal / Scope


### Original requirement (Task 1)

> There is an existing landscape of Java Spring Boot microservices:
> - Bestellservice (Order)
> - Bezahlservice (Payment)
> - Druckservice (Print)
> - Versandservice (Shipping)
>
> A new **Abwicklungsservice** has to be integrated.
>
> **Task 1:**  
> As PO I want the shipment of ordered license plates to be executed **after**:
> - the payment process is successfully completed, and
> - the license plate has been successfully printed.

### What this implementation covers

- Provides a new **Abwicklungsservice** as a Spring Boot app.
- Simulates incoming events from:
    - **PaymentService** (`BezahlEvent`)
    - **PrintService** (`DruckEvent`)
    - **OrderService** (`BestellEvent`) simulates new Orders 
- Maintains a minimal **in-memory state** per order (payment + print status).
- Triggers a call to a **ShippingService** via **Feign** **only if**:
    - payment status = `SUCCESS`, and
    - print status = `SUCCESS`.

Non-goals (out of scope for this time-boxed exercise):

- No real message broker (Kafka/RabbitMQ) – events are simulated via HTTP.
- No real persistence – data is kept in an in-memory map.
- No implementation of Task 2 and Task 3 (status list + filtering).

---

## 2. Architecture Overview

### Architecture Diagram
![Architecture Diagram](src/main/resources/static/images/architecture.png)
### High-level flow

1. **Order is created** in the OrderService (`POST /api/orders`).
2. External services send events to the Abwicklungsservice:
    - **PaymentService** → `POST /events/payment` with `BezahlEvent`
    - **PrintService**   → `POST /events/print` with `DruckEvent`
3. The Abwicklungsservice updates the internal state for the corresponding order.
4. If **payment = SUCCESS** and **print = SUCCESS**, the Abwicklungsservice:
    - Builds a `ShipmentCreateRequest`
    - Calls the **ShippingService** via **Feign** (`POST /shipments`)
5. The ShippingService (stub inside the same application) returns the recipient’s
   name and address as confirmation.

### Components

- `OrderController`
    - `POST /api/orders` – create a new order
    - `GET /api/orders/{id}` – fetch status of a single order (for debugging/demo)
- `EventController`
    - `POST /events/payment` – simulate `BezahlEvent`
    - `POST /events/print`   – simulate `DruckEvent`
- `ShippingController` (stub)
    - `POST /shipments` – represents the external Versandservice, returns name & address
- `OrderService`
    - Central orchestration logic
    - Stores `OrderProcess` objects in an in-memory map
    - Triggers Feign call to `ShippingClient` when both payment and print are successful
- `ShippingClient` (Feign)
    - Declarative HTTP client used by `OrderService` to call `/shipments`

---

## 3. Technology Stack

- **Java 17**
- **Spring Boot 3.5.7**
- **Spring Web**
- **Spring Cloud OpenFeign**
- **springdoc-openapi-starter-webmvc-ui** (for Swagger UI)
- (Optional) **Lombok**

---

## 4. Running the Application

### Prerequisites

- Java 17+ installed
- Maven installed (or use IntelliJ Maven support)

### Build and run

```bash
mvn clean package
mvn spring-boot:run

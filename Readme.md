# 🎟️ Locking Strategy & Concurrency Handling

![Java](https://img.shields.io/badge/Java-21-orange) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.1-brightgreen) ![JPA](https://img.shields.io/badge/Spring_Data-JPA-blue) ![License](https://img.shields.io/badge/License-MIT-lightgrey)

A robust backend application for an event ticket booking system designed to handle high-concurrency booking scenarios without overselling tickets.

> **Design Note:** While Node.js is often used for I/O-heavy tasks, this solution intentionally leverages **Java Spring Boot + JPA** to demonstrate that the core principles of concurrency control (ACID properties, locking, transactional isolation) are technology-agnostic.

---

## ⚡ The Core Problem: Overselling

In ticketing systems, "overselling" occurs when multiple users try to book the last remaining tickets simultaneously.

**The Scenario:**
* **VIP Tickets Remaining:** 5
* **Concurrent Requests:** 20 users hit the `/book` endpoint at the exact same millisecond.
* **Without Locking:** All 20 requests might read the value `5`, validation passes for all, and the system attempts to sell 20 tickets.
* **Result:** Remaining count drops to `-15`.

**✅ The Solution:**
This API uses **Transactional Consistency** and **Database Locking strategies** (Pessimistic Locking) to ensure:
1.  Remaining seats never drop below zero.
2.  Total booked tickets never exceed capacity.
3.  Operations are atomic; either a booking is fully complete, or it is fully rolled back.

---

## 🛠️ Tech Stack

| Component | Technology                                  |
| :--- |:--------------------------------------------|
| **Language** | Java 21                                     |
| **Framework** | Spring Boot (4.0.1)                         |
| **Web Layer** | Spring Boot Starter Web                     |
| **ORM / Data Access** | Spring Data JPA (Hibernate)                            |
| **Database** | Relational Database (MySQL via configuration)                                       |
| **Build Tool** | Maven                                       |
| **Utilities** | Lombok, Bean Validation 
---

## 📂 Project Structure

```text
com.example.ticket_booking_api
├── controller      # REST Controllers (API Layer)
├── service         # Business Logic & Transaction Boundaries
├── repository      # Data Access Layer (JPA Interfaces)
├── model           # JPA Entities (Event, Section, Booking)
├── dto             # Data Transfer Objects (Request / Response)
```

---
## ⚙️ Configuration & Environment Variables

The application uses `application.properties` by default. You can override these settings using Environment Variables (useful for Docker/Production).

| Variable | Description | Default (Dev)                            |
| --- | --- |------------------------------------------|
| `SERVER_PORT` | Port the app runs on | `8080`                                   |
| `DB_URL` | JDBC Connection URL | `jdbc:mysql://localhost:3306/ticketmanagementdb` | 
| `DDL_AUTO` | Hibernate DDL strategy | `update`                                 |

---

## 🚀 Instructions to Run

### Prerequisites

* Java 21 SDK installed
* Maven installed

### 1. Build the Project

Clean any previous builds and install dependencies.

```bash
mvn clean install
```

### 2. Run the Application

Start the server.

```bash
mvn spring-boot:run
```

*The server will start on `http://localhost:8080`.*

---

## 🧪 Concurrency Testing (Simulation)

To prove the system handles race conditions correctly, you can run the following script. This simulates **20 users** trying to book tickets simultaneously for a section with only **5 seats**.

### 1. Create Data First

Ensure you have an event and section created.

```bash
curl -X POST http://localhost:8080/events/create \
  -H "Content-Type: application/json" \
  -d '{"name": "test", "sections": [{"name": "VIP", "capacity": 5, "price": 100}]}'
```

*(Assuming the created Event ID is `1` and Section ID is `1`)*

### 2. Run the Stress Test Script

Save the code below as `test_concurrency.sh`, give it permission (`chmod +x test_concurrency.sh`), and run it.

```bash
#!/bin/bash

echo "🚀 Starting Concurrency Test..."
echo "--- Sending 20 parallel booking requests for only 5 available seats ---"

for i in {1..20}
do
   curl -X POST http://localhost:8080/book \
     -H "Content-Type: application/json" \
     -d '{"eventId": 1, "sectionId": 1, "qty": 1}' \
     --silent --write-out "Request $i: HTTP %{http_code}\n" &
done

wait
echo "--- Test Complete ---"
echo "Check the server logs or database. Only 5 bookings should have succeeded."
```

**Expected Result:**

* You will see 20 requests fired instantly.
* **5 Requests** will return `200 OK` (or `201 Created`).
* **15 Requests** will return `400 Bad Request` `404 not found`.
* **Remaining Seats in DB:** 0 (Not negative).

---

## 📡 API Endpoints

### 1. Create Event

* **POST** `/events/create`
* **Body:**

```json
{
  "name": "test",
  "sections": [
    {
      "name": "VIP",
      "price": 1000,
      "capacity": 5
    },
    {
      "name": "General",
      "price": 300,
      "capacity": 20
    }
  ]
}
```

### 2. Get Event Details

* **GET** `/events/{id}`

### 3. Book Ticket (CRITICAL)

The concurrency-safe endpoint.

* **POST** `/book`
* **Body:**

```json
{
  "eventId": 1,
  "sectionId": 1,
  "qty": 1
}
```

### 4. List Bookings

* **GET** `/bookings`

---

## 🔮 Future Improvements

* Implement **Redis Distributed Locks** for multi-instance deployments.
* Add Message Queues (RabbitMQ/Kafka) for asynchronous booking processing.
* Implement Optimistic Locking (`@Version`) for higher throughput in low-conflict scenarios.

---

**Author:** Tapan Manna



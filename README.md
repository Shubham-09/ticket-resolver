# Ticket Resolver API

A Spring Boot REST API application for managing IT support tickets with stateful operations and Spring Security integration.

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Configuration](#configuration)
- [API Endpoints](#api-endpoints)
- [Authentication](#authentication)
- [Examples](#examples)
- [Database Console](#database-console)
- [Troubleshooting](#troubleshooting)

---

## 📌 Project Overview

This application provides a REST API for creating and managing IT support tickets. Key features include:

- **Create Tickets**: Submit new support tickets with title, description, and employee name
- **View Tickets**: Retrieve all tickets or filter by status (OPEN/RESOLVED)
- **Resolve Tickets**: Mark tickets as resolved with state validation
- **State Management**: Prevents invalid state transitions (e.g., resolving an already resolved ticket)
- **Spring Security**: Secured endpoints with form login and HTTP Basic auth
- **H2 Database**: In-memory database for data persistence

---

## Prerequisites

- **Java 21** or higher
- **Maven 3.6+**
- **Git** (optional)

---

## Getting Started

### 1. Clone or Download the Project

```bash
cd /Users/shubhamchaturvedi/Workspace/ticket-resolver
```

### 2. Build the Project

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:

```bash
java -jar target/ticket-resolver-0.0.1-SNAPSHOT.jar
```

### 4. Verify the Application Started

You should see output similar to:
```
Spring Boot application started!
```

The application will be available at: **http://localhost:3000**

---

## Configuration

### Application Properties

Located in `src/main/resources/application.properties`:

```properties
spring.application.name=ticket-resolver
server.port=3000

# H2 Database Configuration
spring.datasource.url=jdbc:h2:mem:helpdeskdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# Spring Security Default Credentials
spring.security.user.name=admin
spring.security.user.password=admin123

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.settings.web-allow-others=true

# Hibernate - Auto-create tables from entities
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
```

### Login Credentials

| Field | Value |
|-------|-------|
| **Username** | `admin` |
| **Password** | `admin123` |

---

## Authentication

All API endpoints (except H2 Console) require **HTTP Basic Authentication**.

### Using curl with Basic Auth

```bash
curl -u admin:admin123 http://localhost:3000/api
```

### Using curl with Authorization Header

```bash
curl -H "Authorization: Basic YWRtaW46YWRtaW4xMjM=" http://localhost:3000/api
```

To generate the Basic Auth header:
1. Concatenate username and password: `admin:admin123`
2. Base64 encode: `YWRtaW46YWRtaW4xMjM=`

### Using Postman

1. Open Postman
2. Set request type to `GET`, `POST`, etc.
3. Go to **Authorization** tab
4. Select **Basic Auth** from dropdown
5. Enter username: `admin`
6. Enter password: `admin123`

---

## API Endpoints

### Base URL

```
http://localhost:3000/api
```

### Endpoints Summary

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api` | Get all tickets (sorted by newest first) |
| `GET` | `/api/open` | Get all open tickets |
| `POST` | `/api` | Create a new ticket |
| `POST` | `/api/{id}/resolve` | Resolve a ticket by ID |

---

## Examples

### 1️⃣ Get All Tickets

**Request:**
```bash
curl -u admin:admin123 \
  -X GET \
  http://localhost:3000/api
```

**Response (200 OK):**
```json
[
  {
    "id": 2,
    "title": "Cannot connect to network",
    "description": "Having trouble connecting to the office WiFi",
    "employeeName": "John Doe",
    "status": "OPEN",
    "createdAt": "2026-02-28T10:30:00"
  },
  {
    "id": 1,
    "title": "Laptop not booting",
    "description": "My laptop won't turn on",
    "employeeName": "Jane Smith",
    "status": "RESOLVED",
    "createdAt": "2026-02-28T09:15:00"
  }
]
```

---

### 2️⃣ Get All Open Tickets

**Request:**
```bash
curl -u admin:admin123 \
  -X GET \
  http://localhost:3000/api/open
```

**Response (200 OK):**
```json
[
  {
    "id": 2,
    "title": "Cannot connect to network",
    "description": "Having trouble connecting to the office WiFi",
    "employeeName": "John Doe",
    "status": "OPEN",
    "createdAt": "2026-02-28T10:30:00"
  }
]
```

---

### 3️⃣ Create a New Ticket

**Request:**
```bash
curl -u admin:admin123 \
  -X POST \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Printer not working",
    "description": "The office printer is not responding to print jobs",
    "employeeName": "Mike Johnson"
  }' \
  http://localhost:3000/api
```

**Response (200 OK):**
```json
{
  "id": 3,
  "title": "Printer not working",
  "description": "The office printer is not responding to print jobs",
  "employeeName": "Mike Johnson",
  "status": "OPEN",
  "createdAt": "2026-02-28T14:45:23"
}
```

---

### 4️⃣ Resolve a Ticket

**Request:**
```bash
curl -u admin:admin123 \
  -X POST \
  http://localhost:3000/api/1/resolve
```

**Response (200 OK):**
```json
{
  "id": 1,
  "title": "Laptop not booting",
  "description": "My laptop won't turn on",
  "employeeName": "Jane Smith",
  "status": "RESOLVED",
  "createdAt": "2026-02-28T09:15:00"
}
```

---

### 5️⃣ Error: Try to Resolve Already Resolved Ticket

**Request:**
```bash
curl -u admin:admin123 \
  -X POST \
  http://localhost:3000/api/1/resolve
```

**Response (409 CONFLICT):**
```json
{
  "timestamp": "2026-02-28T14:50:00.123456",
  "status": 409,
  "error": "Conflict",
  "message": "Ticket is already resolved and cannot be closed again.",
  "path": "/api/1/resolve"
}
```

---

### 6️⃣ Error: Ticket Not Found

**Request:**
```bash
curl -u admin:admin123 \
  -X POST \
  http://localhost:3000/api/999/resolve
```

**Response (404 NOT FOUND):**
```json
(Empty body)
```

---

### 7️⃣ Error: Missing Authentication

**Request (without credentials):**
```bash
curl -X GET \
  http://localhost:3000/api
```

**Response (401 UNAUTHORIZED):**
```html
Browser redirects to login page or returns 401 Unauthorized
```

---

## Database Console

### Access H2 Console

1. Open your browser and navigate to: **http://localhost:3000/h2-console**
2. Leave all default settings
3. Click **Connect**

### H2 Console Settings

| Setting | Value |
|---------|-------|
| **JDBC URL** | `jdbc:h2:mem:helpdeskdb` |
| **User Name** | `sa` |
| **Password** | (leave empty) |

### Useful SQL Queries

**View all tickets:**
```sql
SELECT * FROM TICKET ORDER BY CREATED_AT DESC;
```

**View open tickets:**
```sql
SELECT * FROM TICKET WHERE STATUS = 'OPEN';
```

**View resolved tickets:**
```sql
SELECT * FROM TICKET WHERE STATUS = 'RESOLVED';
```

**Delete all tickets:**
```sql
DELETE FROM TICKET;
```

**View table structure:**
```sql
SELECT * FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_NAME = 'TICKET';
```

---

## Ticket Status Values

The API uses two ticket status values:

| Status | Description |
|--------|-------------|
| `OPEN` | New, unresolved ticket |
| `RESOLVED` | Ticket that has been fixed by IT Support |

**Note:** When you create a ticket, the status is automatically set to `OPEN`.

---

## Request/Response Details

### Ticket Object Structure

```json
{
  "id": 1,
  "title": "string",
  "description": "string",
  "employeeName": "string",
  "status": "OPEN|RESOLVED",
  "createdAt": "2026-02-28T10:30:00"
}
```

### Field Descriptions

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| `id` | Long | Auto-generated | Unique ticket identifier |
| `title` | String | Yes | Brief summary of the issue |
| `description` | String | Yes | Detailed description of the problem |
| `employeeName` | String | Yes | Name of the employee reporting the issue |
| `status` | Enum | Auto-set to OPEN | Current status of the ticket |
| `createdAt` | LocalDateTime | Auto-set | Timestamp when ticket was created |

---

## Advanced Examples

### Using Postman Collection

Create a new Postman Collection with these requests:

#### Request 1: Create Multiple Tickets

```bash
# Ticket 1
curl -u admin:admin123 \
  -X POST \
  -H "Content-Type: application/json" \
  -d '{"title":"Screen flickering","description":"Monitor keeps flickering","employeeName":"Alice Brown"}' \
  http://localhost:3000/api

# Ticket 2
curl -u admin:admin123 \
  -X POST \
  -H "Content-Type: application/json" \
  -d '{"title":"Email not syncing","description":"Outlook not receiving emails","employeeName":"Bob Wilson"}' \
  http://localhost:3000/api

# Ticket 3
curl -u admin:admin123 \
  -X POST \
  -H "Content-Type: application/json" \
  -d '{"title":"Keyboard not working","description":"Keyboard keys are unresponsive","employeeName":"Carol Davis"}' \
  http://localhost:3000/api
```

#### Request 2: Get all tickets and check IDs

```bash
curl -u admin:admin123 \
  -X GET \
  http://localhost:3000/api
```

#### Request 3: Resolve a ticket

```bash
curl -u admin:admin123 \
  -X POST \
  http://localhost:3000/api/1/resolve
```

---

## Troubleshooting

### Issue: Port 3000 Already in Use

**Error:** `Address already in use`

**Solution:** Change the port in `application.properties`:
```properties
server.port=8080
```

Then restart the application.

---

### Issue: 401 Unauthorized

**Problem:** Getting 401 when calling API

**Solution:**
1. Ensure you're providing Basic Auth credentials
2. Username: `admin`
3. Password: `admin123`
4. In curl, use: `-u admin:admin123`

---

### Issue: 409 Conflict on Resolve

**Problem:** Cannot resolve ticket - getting 409

**Solution:**
- The ticket is already resolved
- Only OPEN tickets can be resolved
- Try getting all tickets to check current status: `GET /api`

---

### Issue: 404 Not Found

**Problem:** Getting 404 when resolving

**Solution:**
- The ticket ID doesn't exist
- Check available tickets with: `GET /api`
- Verify the ID you're using

---

### Issue: Application won't start

**Problem:** Error when running `mvn spring-boot:run`

**Solutions:**
1. Ensure Java 21 is installed: `java -version`
2. Clean and rebuild: `mvn clean install`
3. Check if port 3000 is available
4. Review logs for specific error messages

---

## Development

### Project Structure

```
ticket-resolver/
├── src/
│   ├── main/
│   │   ├── java/com/demo/ticketresolver/
│   │   │   ├── TicketResolverApplication.java (Main entry point)
│   │   │   ├── controller/
│   │   │   │   └── TicketController.java (REST endpoints)
│   │   │   ├── model/
│   │   │   │   ├── Ticket.java (Entity)
│   │   │   │   └── TicketStatus.java (Enum)
│   │   │   ├── repository/
│   │   │   │   └── TicketRepository.java (Data access)
│   │   │   ├── exception/
│   │   │   │   └── InvalidTicketStateException.java
│   │   │   └── config/
│   │   │       ├── SecurityConfig.java
│   │   │       └── DataSeeder.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/index.html
│   └── test/
│       └── TicketResolverApplicationTests.java
├── pom.xml
└── README.md
```

---

## Dependencies

- **Spring Boot 4.0.3** - Framework
- **Spring Data JPA** - Database operations
- **Spring Security** - Authentication & authorization
- **H2 Database** - In-memory database
- **Lombok** - Boilerplate code reduction
- **JUnit 5** - Testing framework

---

## License

This project is a learning/tutorial project for Spring Boot REST API development.

---

## Support

For issues or questions:
1. Check the [Troubleshooting](#troubleshooting) section
2. Review the [Configuration](#configuration) settings
3. Check the application logs for error messages

---

**Last Updated:** February 28, 2026


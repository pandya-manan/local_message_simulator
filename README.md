# WhatsApp Message Service

A lightweight REST-based messaging application built using **Java 21 and Spring Boot 4.0.7**. The application provides a Swagger UI interface and a simple web-based frontend to submit messages and process them through a pluggable messaging service.

The project demonstrates REST API development, layered architecture, dependency injection, logging, exception handling, and frontend-backend integration.

> **Note:** This is currently a local messaging prototype. It does not integrate with the official WhatsApp Business API or deliver messages to WhatsApp.

## Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot 4.0.7
- **Build Tool:** Maven
- **API Documentation:** Springdoc OpenAPI 3.0.0 / Swagger UI
- **Logging:** SLF4J / Logback
- **Frontend:** HTML, CSS, JavaScript
- **IDE:** Eclipse

## Features

- RESTful API for submitting messages.
- Interactive API documentation using Swagger UI.
- Simple browser-based messaging interface.
- Layered architecture using Controller, Service and Messaging components.
- Interface-based messaging implementation.
- Centralized exception handling using `@RestControllerAdvice`.
- Application logging using SLF4J.
- Automatic clearing of the message input field after successful submission.
- Automatic clearing of API response messages after two seconds.
- Lightweight implementation without database dependencies.

## Project Architecture

```text
com.manan.whatsapp
│
├── config
│   └── OpenApiConfig.java
│
├── controller
│   └── MessageController.java
│
├── dto
│   ├── MessageRequest.java
│   ├── DeliveryResponse.java
│   └── ApiErrorResponse.java
│
├── exception
│   └── GlobalExceptionHandler.java
│
├── messaging
│   ├── MessagingClient.java
│   └── LocalMessagingClient.java
│
├── service
│   └── MessageService.java
│
└── WhatsAppMessageServiceApplication.java

src/main/resources
│
├── application.properties
└── static
    └── index.html
```

## Application Workflow

1. The user enters a message through the browser interface.
2. JavaScript sends an HTTP POST request to the Spring Boot application.
3. The REST Controller receives the request.
4. The Service layer processes the message.
5. The MessagingClient interface delegates processing to the local implementation.
6. The LocalMessagingClient simulates message processing.
7. The application returns a JSON response to the frontend.

## REST API

### Submit Message

**Endpoint:**

```http
POST /api/messages
```

**Request Body:**

```json
{
  "message": "Hello everyone!"
}
```

**Successful Response:**

```json
{
  "success": true,
  "status": "SUCCESS",
  "description": "Message processed by local simulator"
}
```

## Running the Application

### Prerequisites

- Java Development Kit 21
- Maven
- Eclipse IDE or another Java IDE

### 1. Clone the Repository

```bash
git clone <your-github-repository-url>
```

### 2. Navigate to the Project

```bash
cd whatsapp-message-service
```

### 3. Build the Application

```bash
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

The application starts on port `8080`.

## Access the Application

**Web Interface:**

```text
http://localhost:8080/
```

**Swagger UI:**

```text
http://localhost:8080/swagger-ui/index.html
```

## Logging and Exception Handling

The application uses SLF4J for logging application events, including message processing and execution status.

Centralized exception handling is implemented using Spring's `@RestControllerAdvice` and `@ExceptionHandler`.

## Future Enhancements

- Integration with the official WhatsApp Business Platform API.
- External messaging provider integration.
- Improved delivery status reporting.
- Configuration management for external API credentials.

## Current Limitations

- No direct WhatsApp integration.
- Message processing is simulated locally.
- No database or persistent message storage.
- The application must run locally to access the web interface and REST API.

## License

This project is intended for educational and personal development purposes. 

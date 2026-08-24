# Slicce Message Routing Assessment

A Spring Boot application for identifying the correct destination of messages based on routing rules and analyzing application logs to investigate incorrect message routing.

## Problem Statement

Operations has reported that some messages are being delivered to the wrong destination.

The application uses a set of routing rules to determine where a message should be sent. The assessment focuses on implementing the routing logic and providing an approach for investigating routing issues using the available rules and application logs.

---

## Tech Stack

- Java 17+
- Spring Boot 4.x
- Maven
- REST API


---

## Project Structure

```text
slicceRouting/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/slicceRouting/
│   │   │       ├── SlicceRoutingApplication.java
│   │   │       ├── controllers/
│   │   │       │   └── RoutingController.java
│   │   │       ├── services/
│   │   │       │   └── RoutingService.java
│   │   │       └── models/
│   │   │           └── Message.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│
├── pom.xml
└── README.md


## How to run this application 

1. Open the project directory
cd slicceRouting

2. Clean the project
mvn clean

3. Build the application
mvn clean package

This will compile the application and run the available tests.

4. Start the Spring Boot application
mvn spring-boot:run

Once the application starts successfully, it will be available at:

http://localhost:8080
5. Hit the Routing Endpoint

The routing API is exposed as a POST endpoint:

POST http://localhost:8080/api/routing

You can use Postman or any REST client.

Method:

POST

URL:

http://localhost:8080/api/routing

Header:

Content-Type: application/json

Request Body:

{
  "messageId": "MSG-001",
  "source": "SYSTEM-A",
  "messageType": "PAYMENT",
  "content": "Payment processed successfully"
}

6. Test Using cURL
curl -X POST http://localhost:8080/api/routing \
  -H "Content-Type: application/json" \
  -d '{
    "messageId": "MSG-001",
    "source": "SYSTEM-A",
    "messageType": "PAYMENT",
    "content": "Payment processed successfully"
  }'

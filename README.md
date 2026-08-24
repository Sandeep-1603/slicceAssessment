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

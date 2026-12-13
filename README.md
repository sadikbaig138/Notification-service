# Notification-service
# <img src="https://img.shields.io/badge/Mirza's--AI-Notification%20Service-6366f1?style=for-the-badge&logo=springboot&logoColor=white" />

### Event-Driven Notification Microservice

**A scalable, asynchronous notification service powered by Spring Boot and Apache Kafka.**

The Mirza's-AI Notification Service is an independent microservice responsible for processing and delivering application notifications through an event-driven architecture. It integrates with Apache Kafka to consume notification events from other microservices and handles OTP-based email notifications for secure user authentication workflows.

---

## 🚀 Overview

The Notification Service is designed to decouple notification processing from the core authentication and chat application.

Instead of sending emails directly from the AuthChat Service, notification requests are published as Kafka events. The Notification Service consumes these events asynchronously and processes the corresponding email notifications.

### Key Responsibilities

- **OTP Notifications:** Deliver OTP verification emails during user registration.
- **Forgot Password:** Process OTP notifications for password recovery.
- **Event-Driven Communication:** Consume notification events using Apache Kafka.
- **Asynchronous Processing:** Handle notifications independently of the requesting microservice.
- **Microservice Integration:** Communicate with AuthChat Service through Kafka messaging.
- **Email Integration:** Deliver email notifications using Spring Mail.

---

## 🏗️ Architecture

```mermaid
flowchart LR
    A[Angular Frontend] --> B[AuthChat Service]
    B -->|Publish OTP Event| C[(Apache Kafka)]
    C -->|Consume Event| D[Notification Service]
    D --> E[Email Service]
    E --> F[User Email Inbox]
```

### Event Processing Workflow

1. A user initiates registration or forgot-password functionality.
2. AuthChat Service generates an OTP.
3. AuthChat Service publishes an `OtpNotificationDto` event to Kafka.
4. Kafka stores the event in the configured notification topic.
5. Notification Service consumes the event.
6. The service processes the notification request.
7. An OTP email is delivered to the intended recipient.

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot | Application framework |
| Spring Kafka | Kafka producer/consumer integration |
| Apache Kafka 4.x | Event streaming and messaging |
| Kafka KRaft | Kafka metadata management |
| Spring Boot Starter Mail | Email delivery |
| Spring Boot Validation | Request validation |
| Maven | Dependency and build management |
| Git & GitHub | Version control |

---

## 📂 Project Structure

```text
notification-service/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/notification/
│   │   │       ├── config/
│   │   │       │   └── KafkaConsumerConfig.java
│   │   │       │
│   │   │       ├── consumer/
│   │   │       │   └── OtpNotificationConsumer.java
│   │   │       │
│   │   │       ├── dto/
│   │   │       │   └── OtpNotificationDto.java
│   │   │       │
│   │   │       ├── service/
│   │   │       │   └── EmailNotificationService.java
│   │   │       │
│   │   │       └── NotificationServiceApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

*Note: The package and class names above illustrate a suggested structure. Adjust them to match your actual implementation.*

---

## ⚙️ Prerequisites

Ensure the following tools are installed:

- Java Development Kit (JDK) 21
- Apache Kafka 4.x
- Maven (or the included Maven Wrapper)
- Git
- SMTP-enabled email account

---

## 🔧 Configuration

The service uses externalized configuration to keep sensitive credentials out of the source code.

Configure the following properties in your local environment:

| Environment Variable | Description |
|---|---|
| `SERVER_PORT` | Notification service port |
| `KAFKA_BOOTSTRAP_SERVERS` | Kafka broker address |
| `MAIL_HOST` | SMTP server hostname |
| `MAIL_PORT` | SMTP server port |
| `MAIL_USERNAME` | Sender email address |
| `MAIL_PASSWORD` | SMTP application password |

### application.properties

```properties
spring.application.name=${SERVER_APPLICATION_NAME:notification-service}

server.port=${SERVER_PORT:8081}

spring.kafka.bootstrap-servers=${KAFKA_BOOTSTRAP_SERVERS:localhost:9092}

spring.mail.host=${MAIL_HOST}
spring.mail.port=${MAIL_PORT:587}
spring.mail.username=${MAIL_USERNAME}
spring.mail.password=${MAIL_PASSWORD}

spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

**Security Note:** Never commit actual SMTP passwords, API keys, or other credentials to GitHub. Use environment variables or external configuration files.

---

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/sadikbaig138/notification-service.git
```

### 2. Navigate to the project

```bash
cd notification-service
```

### 3. Configure environment variables

Set the required Kafka and SMTP environment variables before starting the application.

### 4. Start Apache Kafka

Ensure your Kafka broker is running and accessible at the configured bootstrap server address.

### 5. Build the application

```bash
./mvnw clean install
```

For Windows:

```powershell
.\mvnw.cmd clean install
```

### 6. Run the application

```bash
./mvnw spring-boot:run
```

For Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The application will start on the configured server port.

---

## 📩 Kafka Integration

The Notification Service uses Apache Kafka for asynchronous communication with AuthChat Service.

### Event Contract

The producer publishes OTP notification events using the shared `OtpNotificationDto` contract.

Example payload:

```json
{
  "email": "user@example.com",
  "otp": "123456",
  "subject": "Account Verification",
  "message": "Your verification OTP is 123456"
}
```

*The JSON above is illustrative. Keep the actual field names synchronized between your Kafka producer and consumer DTOs.*

### Consumer Responsibilities

- Subscribe to the configured OTP notification topic.
- Deserialize incoming notification events.
- Validate notification data.
- Process email delivery.
- Handle processing failures appropriately.

---

## 🔐 Security Considerations

Security is an important part of the notification infrastructure.

- Keep SMTP credentials outside the Git repository.
- Use environment variables for sensitive configuration.
- Avoid logging OTP values or sensitive user information.
- Validate incoming notification events.
- Configure appropriate Kafka consumer permissions in production.
- Use secure SMTP connections.
- Consider retry handling and a Dead Letter Topic (DLT) for failed notification events.

---

## 🔮 Future Enhancements

The service is designed to support future notification capabilities:

- [ ] HTML-based email templates.
- [ ] Notification retry mechanism.
- [ ] Dead Letter Topic (DLT) integration.
- [ ] Email delivery status tracking.
- [ ] Push notification integration.
- [ ] SMS notification integration.
- [ ] Notification audit and monitoring.
- [ ] Docker-based deployment.
- [ ] Centralized logging and observability.

---

## 🤝 Microservice Ecosystem

The Notification Service is part of the **Mirza's-AI** application ecosystem.

| Service | Responsibility |
|---|---|
| AuthChat Service | Authentication, authorization, AI chat and RAG |
| Notification Service | Asynchronous OTP and email notifications |

---

## 👨‍💻 Author

**Mirza's-AI — Intelligent Coding Assistant**

Developed as part of a microservices-based AI application using Java, Spring Boot, Apache Kafka and modern backend technologies.

---

## 📄 License

This project is currently maintained as part of the Mirza's-AI application. Licensing terms can be added when the project is ready for public distribution.

---

<p align="center">
  <b>Mirza's-AI | Intelligent. Modular. Event-Driven.</b>
</p>

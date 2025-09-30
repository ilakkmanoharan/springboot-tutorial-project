# Spring Boot Tutorial Project 🚀

This project is a **fully documented tutorial** demonstrating:
- ✅ Spring Boot REST Controller
- ✅ Integration Tests with `TestRestTemplate`
- ✅ WebSocket configuration using STOMP
- ✅ JWT utilities (parsing & validation)
- ✅ Jenkins Declarative Pipeline
- ✅ Jenkins CLI usage

---

## 📂 Project Structure

springboot-tutorial-project/
├── Jenkinsfile
├── README.md
├── pom.xml
├── src/main/java/com/example/demo
│   ├── DemoApplication.java
│   ├── controller/MyController.java
│   ├── model/MyClient.java
│   ├── websocket/WebSocketConfig.java
│   └── security
│       ├── JWTUserService.java
│       └── JWTHelper.java
└── src/test/java/com/example/demo
    └── ControllerIntegrationTest.java


✅ Endpoints
POST /clients/add → Add a new client (returns success)
GET /clients/all → Get all clients
🔑 WebSocket
Endpoint: /websocket-example
Topics: /topic/messages
Prefix for app: /app

---

## 🛠️ Running Locally

1. Clone the repo:
   ```bash
   git clone https://github.com/<your-username>/springboot-tutorial-project.git
   cd springboot-tutorial-project

2. Build and run:
mvn clean package
mvn spring-boot:run

3. Access the app:
REST endpoint: http://localhost:8080/clients/add
WebSocket endpoint: /websocket-example
STOMP app destination prefix: /app
Topic prefix: /topic

🧪 Running Tests
mvn test

⚙️ Jenkins Pipeline
This project includes a sample Jenkinsfile with:
Dependency installation (npm install)
Build (mvn clean package)
Parallel testing (unit + integration)
Deploy stage

🔑 Concepts Explained
Annotations: @SpringBootTest, @EnableWebSocketMessageBroker, @Service
WebSockets: STOMP endpoints, brokers, destination prefixes
JWT: Base64 parsing, claim extraction
Jenkins: Declarative pipelines, CLI plugin installation
JUnit/Hamcrest: Assertions for REST tests

📌 Example Jenkins CLI Command
java -jar jenkins-cli.jar -s http://localhost:8080/ install-plugin findbugs.hpi

🤝 Contributing
This repo is meant as a learning tutorial. Feel free to fork and extend with:
Real JWT authentication
Database integration
Docker Compose setup
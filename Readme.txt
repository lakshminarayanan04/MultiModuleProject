Multi-Module Maven Project
DevOps / Java Mini Project — Multi-Module Maven Setup
________________________________________
🎯 Objective
The objective of this project is to create a multi-module Maven-based Java application with separate modules for:
•	Core → Business logic (GreetingService)

•	Web → Application layer that uses core (WebApp)

•	Integration Tests → Module to test interactions between core and web
This project demonstrates modular design, Maven dependency management, and integration testing in a clean DevOps-friendly structure.
________________________________________
⚙ Tools and Technologies Used
•	Java JDK 17

•	Apache Maven 3.9.11

•	Eclipse IDE / Command Prompt

•	Git & GitHub (for version control and deployment)
________________________________________
🧩 Project Structure
multi-module-project/
├── core/
│   ├── src/main/java/com/example/core/GreetingService.java
│   ├── src/test/java/com/example/core/service/GreetingServiceTest.java
│   └── pom.xml
├── web/
│   ├── src/main/java/com/example/web/WebApp.java
│   ├── src/test/java/com/example/web/WebAppTest.java
│   └── pom.xml
├── integration-tests/
│   ├── src/test/java/com/example/integration/IntegrationTest.java
│   └── pom.xml
├── pom.xml
└── target/
•	Parent POM manages all module dependencies and versions.

•	Core module contains business logic.

•	Web module depends on core and runs the main application.

•	Integration Tests module tests interactions between core and web.
________________________________________
🏃 How to Run
1. Using Maven (recommended)
Go to the parent project folder:
cd C:\Users\vijay\Downloads\multi-module-project
Build all modules and run tests:
mvn clean install
Run the WebApp:
java -cp core\target\core-1.0-SNAPSHOT.jar;web\target\web-1.0-SNAPSHOT.jar com.example.web.WebApp
Output:
Hello, Vijay!
________________________________________
2. Running Integration Tests
If you added the integration tests module:
mvn test -pl integration-tests
✅ This will run tests that validate core and web interaction.
________________________________________
3. Running in Eclipse
1.	Import as Maven project:
File → Import → Maven → Existing Maven Projects → Browse parent folder → Finish

2.	Ensure src/main/java and src/test/java are marked as source folders.

3.	Right-click WebApp.java → Run As → Java Application

4.	Eclipse console shows:
Hello, Vijay!
________________________________________
💡 Key Points
•	Multi-module setup keeps code modular, reusable, and organized.

•	Parent POM manages versions and dependencies centrally.

•	Integration tests demonstrate cross-module interactions.

•	Can be built and run entirely from console or IDE.
________________________________________
👨‍💻 Author
  LAKSHMINARAYANAN M
- Contact: 6383095142
- Email: manjnimanjini14@gmail.com

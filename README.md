<p align="center">
  Language:
  <a href="README.md">English</a> |
  <a href="README.pt.md">Português</a>
</p>

# Math API
**Math API** is a mathematical API with exception handling, automatic parameter conversion, and interactive documentation.

## Technologies
- Java 21
- Spring Boot 3.5.10
- Springdoc-openapi 2.8.15 (Swagger UI / OpenAPI 3)
- Maven Wrapper

## Project structure
```
📁 math-api/
├── 📁 src/
│   ├── 📁 main/
│   │   ├── 📁 java/
│   │   │   └── 📁 com.wxrley.mathapi/
│   │   │       ├── 📁 controller/
│   │   │       │   └── MathController.java
│   │   │       │
│   │   │       ├── 📁 dto/
│   │   │       │   ├── ErrorDTO.java
│   │   │       │   └── MathDTO.java
│   │   │       │
│   │   │       ├── 📁 exception/
│   │   │       │   └── GlobalExceptionHandler.java
│   │   │       │
│   │   │       ├── 📁 service/
│   │   │       │   └── MathService.java
│   │   │       │
│   │   │       └── MathApiApplication.java
│   │   │
│   │   └── 📁 resources/
│   │       └── application.properties
│   │
│   └── 📁 test/
│       └── 📁 java/
│           └── 📁 com.wxrley.mathapi/
│               └── MathApiApplicationTests.java
│
├── pom.xml
├── README.md
└── README.pt.md
```

## Installation
**1.** Check if **Java** is installed on your machine:
> To confirm, run in the terminal:
> ```bash
> java -version
> ```
> If not installed, download [Java](https://www.oracle.com/java/technologies/downloads).

> [!NOTE]
> **Maven is not required:** the project ships the **Maven Wrapper**. \
> Always use `./mvnw` on **Linux Ubuntu/macOS** or `.\mvnw.cmd` on **Windows** — it downloads and uses the correct Maven version automatically.

**2.** Download or clone the repository:
> ```bash
> git clone https://github.com/wxrley/math-api.git
> ```

## Running
### Via Terminal (Maven)
**1.** Navigate to the project root and run the command to start the application:
> ```bash
> ./mvnw spring-boot:run
> ```
**2.** The console displays the Spring log indicating the server is up.

### How to test
> [!TIP]
> The project uses **Swagger (OpenAPI)** to visualize and execute all endpoints directly in the browser.

**1.** Make sure the application is running. \
**2.** Access the documentation: http://localhost:8080/swagger-ui/index.html

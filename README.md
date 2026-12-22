
# AI-Powered Clinical Data Pipeline
[![CI Build](https://github.com/Siddhartha1405/clinical-data-pipeline/actions/workflows/ci.yml/badge.svg)](https://github.com/Siddhartha1405/clinical-data-pipeline/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-Java-green)
![Docker](https://img.shields.io/badge/Docker-Enabled-blue)
![Claude AI](https://img.shields.io/badge/AI-Claude-orange)

A Java and Spring Boot backend application that processes, classifies, and summarizes clinical documents using rule-based classification and Anthropic's Claude AI.

The project demonstrates practical implementation of backend engineering, Large Language Model (LLM) integration, REST API development, input validation, automated testing, and Docker containerization.

## Features

- Clinical document classification using rule-based logic
- AI-powered classification and summarization using Claude
- RESTful API endpoints for clinical document processing
- Structured JSON responses
- Input validation and HTTP error handling
- Environment-based API key configuration
- Automated testing using JUnit
- Multi-stage Docker build
- Application health monitoring using Spring Boot Actuator

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend development |
| Spring Boot | Application framework |
| Spring Web | REST API development |
| Anthropic Claude API | AI classification and summarization |
| Maven | Build and dependency management |
| Jakarta Validation | Request validation |
| JUnit | Automated testing |
| Docker | Containerization |
| Spring Boot Actuator | Application health monitoring |
| Git | Version control |

## System Architecture

```mermaid
flowchart TD
    A[Client / REST API Request] --> B[Spring Boot REST Controller]
    B --> C[Input Validation]
    C --> D[ClinicalService]
    C --> E[ClaudeService]
    D --> F[Rule-Based Classification]
    E --> G[Anthropic Claude API]
    F --> H[Structured JSON Response]
    G --> H
```

## Project Structure

```text
clinical-data-pipeline/
├── src/
│   ├── main/
│   │   ├── java/com/siddhartha/clinical_data_pipeline/
│   │   │   ├── ClinicalDataPipelineApplication.java
│   │   │   ├── ClinicalController.java
│   │   │   ├── ClinicalService.java
│   │   │   ├── ClaudeService.java
│   │   │   ├── ClinicalRecord.java
│   │   │   └── ClassificationResult.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
├── Dockerfile
├── .dockerignore
├── .gitignore
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Getting Started

### Prerequisites

- Java 21
- Git
- Docker (optional)
- Anthropic API key for AI-powered classification

The Maven Wrapper is included in the project.

### Configure the API Key

Set the Anthropic API key as an environment variable before starting the application.

For macOS using zsh:

```bash
read -s "ANTHROPIC_API_KEY?Enter Anthropic API key: "
export ANTHROPIC_API_KEY
```

Never hardcode API keys or commit credentials to version control.

### Run Locally

From the project root directory:

```bash
./mvnw spring-boot:run
```

The application runs at:

```text
http://localhost:8080
```

## API Documentation

### AI-Powered Clinical Classification

**Endpoint**

```http
POST /api/clinical/classify-ai
```

**Example Request**

```bash
curl -sS -X POST http://localhost:8080/api/clinical/classify-ai \
-H "Content-Type: application/json" \
-d '{
  "recordId": "AI-001",
  "clinicalText": "Sample laboratory report containing hemoglobin and white blood cell measurements."
}'
```

**Example Response**

```json
{
  "recordId": "AI-001",
  "category": "LAB_REPORT",
  "summary": "Clinical laboratory report documenting hematological measurements.",
  "status": "SUCCESS"
}
```

AI-generated summaries may vary between requests.

### Input Validation

Requests containing empty clinical text are rejected with HTTP 400 Bad Request.

### Health Check

```http
GET /actuator/health
```

## Docker Deployment

### Build the Docker Image

```bash
docker build -t clinical-data-pipeline:1.0 .
```

### Run the Container

Ensure the ANTHROPIC_API_KEY environment variable is configured in your terminal.

```bash
docker run --name clinical-pipeline \
-p 127.0.0.1:8080:8080 \
-e ANTHROPIC_API_KEY \
clinical-data-pipeline:1.0
```

### Stop the Container

```bash
docker stop clinical-pipeline
```

### Restart the Container

```bash
docker start clinical-pipeline
```

## Automated Testing

Run the test suite:

```bash
./mvnw clean test
```

### Verified Test Results

| Metric | Result |
|---|---|
| Tests executed | 3 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Build status | SUCCESS |

## Security Considerations

- API credentials are supplied through environment variables.
- Sensitive environment files are excluded from Git.
- Request validation rejects empty clinical text.
- Docker port binding is restricted to localhost.
- Only synthetic clinical documents should be used for testing.

## Future Enhancements

- GitHub Actions CI pipeline
- Expanded unit and integration testing
- Swagger / OpenAPI documentation
- Database integration
- Authentication and authorization
- Batch document processing
- AI classification evaluation
- Retry and timeout mechanisms
- Cloud deployment
- Application monitoring and observability

## Disclaimer

This project is an educational software engineering and AI portfolio prototype. It is not a medical diagnostic tool, a production healthcare system, or a verified HIPAA-compliant application.

Do not submit real patient information or protected health information (PHI).

## Author

**Sai Siddhartha Adhimulam**

Interests: Software Engineering, Backend Development, Generative AI, LLM Integration, and Cloud Technologies.

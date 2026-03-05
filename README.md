
# Backend Integration Testing Framework (Java 21)

Professional QA backend testing framework demonstrating modern integration testing practices.

## Tech Stack
- Java 21
- JUnit5
- RestAssured
- Testcontainers
- MockServer
- JMeter
- GitHub Actions

## Test Coverage

### Functional Testing
Validation of REST endpoints.

### Integration Testing
API integration validation.

### Security Testing
Basic injection attack scenarios.

### Performance Testing
Load testing using JMeter.

## Run Tests

Clone the repository

git clone <repo>

Run tests

mvn clean test

## Performance Tests

jmeter -n -t jmeter/load_test_plan.jmx

## CI

Tests run automatically with GitHub Actions.

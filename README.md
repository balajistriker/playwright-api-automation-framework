# API Automation Framework (Playwright + Java)

## Overview

This project is a **scalable API automation framework** built using **Java, Playwright API, and TestNG**.
It follows **clean architecture principles** with separation of concerns for configuration, API clients, utilities, and test cases.

The framework supports:

* API testing using Playwright
* Schema validation
* Retry mechanism for flaky APIs
* Parallel-safe execution using ThreadLocal
* Programmatic Log4j2 logging with rolling files
* Dynamic configuration via properties or database
* Extensible reporting listeners

---

# Project Architecture

```
src
 ├── test
 │   ├── java
 │   │   ├── base
 │   │   │   ├── BaseAPI.java
 │   │   │   └── BaseTest.java
 │   │   │
 │   │   ├── clients
 │   │   │   ├── UserClient.java
 │   │   │   └── OrderClient.java
 │   │   │
 │   │   ├── models
 │   │   │   ├── UserRequest.java
 │   │   │   └── UserResponse.java
 │   │   │
 │   │   ├── tests
 │   │   │   ├── UserAPITest.java
 │   │   │   └── OrderApiTest.java
 │   │   │
 │   │   ├── utils
 │   │   │   ├── ConfigReader.java
 │   │   │   ├── DBConnectionManager.java
 │   │   │   ├── DBConfigReader.java
 │   │   │   ├── LogConfigBuilder.java
 │   │   │   ├── LogManagerUtil.java
 │   │   │   ├── SchemaValidatorUtil.java
 │   │   │   └── TokenManager.java
 │   │
 │   └── resources
 │       ├── config
 │       │   ├── qa.properties
 │       │   └── stage.properties
 │       │
 │       ├── schema
 │       │   ├── user-schema.json
 │       │   └── create-user-schema.json
 │       │
 │       └── testdata
 │
 └── target
```

---

# Key Framework Components

## 1. Base Layer

### BaseAPI

Handles:

* Playwright API initialization
* Thread-safe APIRequestContext
* Retry mechanism
* Auto request/response logging
* Schema validation
* API execution wrapper

---

## 2. Client Layer

### Example: UserClient

Responsible for calling APIs:

```
GET  /users
GET  /users/{id}
POST /users
PUT  /users/{id}
DELETE /users/{id}
```

Clients **only contain API logic**, no assertions.

---

## 3. Test Layer

Example test class:

```
UserAPITest
```

Responsible for:

* Test scenarios
* Assertions
* Schema validation
* API response verification

Example test:

```
verifyGetUsers()
verifyGetUserById()
verifyCreateUser()
```

---

## 4. Utilities

### ConfigReader

Loads configuration from:

* Properties files
* Database (optional)

---

### DBConnectionManager

Creates database connections for configuration or data validation.

---

### SchemaValidatorUtil

Validates API responses using **JSON Schema**.

---

### LogConfigBuilder

Configures **Log4j2 programmatically**.

Features:

* Console logging
* Rolling file logging
* Log rotation

---

### TokenManager

Manages authentication tokens.

---

# Features

## API Execution Wrapper

All API requests pass through a central method:

```
executeRequest()
```

Features:

* Request logging
* Response logging
* Retry logic
* Schema validation

---

## Retry Mechanism

Automatically retries failed requests for status codes:

```
500
502
503
504
429
```

Retry configuration is controlled by:

```
retryCount
retryDelay
```

---

## Parallel-Safe Execution

The framework uses:

```
ThreadLocal<APIRequestContext>
```

Each test thread gets its own API session.

This allows:

* Parallel execution
* Isolation between tests
* Stable CI runs

---

## Schema Validation

Responses are validated using **JSON schema**.

Example:

```
SchemaValidatorUtil.validateSchema(
    response.text(),
    "schema/user-schema.json"
);
```

This ensures:

* API structure matches contract
* Required fields exist
* Data types are correct

---

## Programmatic Logging

Logging is configured using:

```
LogConfigBuilder
```

Features:

* Console logs
* Rolling file logs
* Max 10 backup files
* Daily or size-based rotation

Logs are stored in:

```
logs/automation.log
```

---

# Running Tests

Run all tests:

```
mvn test
```

Run specific environment:

```
mvn test -Denv=qa
```

Run parallel execution:

```
mvn test -DthreadCount=5
```

---

# Sample Test Case

```
@Test
public void verifyCreateUser() {

    String requestBody = """
        {
            "name": "Balaji",
            "job": "QA Engineer"
        }
        """;

    APIResponse response = UserClient.createUser(requestBody);

    Assert.assertEquals(response.status(), 201);
}
```

---

# Technologies Used

| Tool        | Purpose              |
| ----------- | -------------------- |
| Java        | Programming language |
| Playwright  | API automation       |
| TestNG      | Test runner          |
| Log4j2      | Logging              |
| Jackson     | JSON processing      |
| JSON Schema | Contract validation  |
| Maven       | Build management     |

---

# Future Improvements

Possible enhancements:

* OpenAPI contract validation
* AI-based failure analysis
* Allure reporting integration
* Dynamic test data generation
* CI/CD pipeline integration
* API + Database validation
* Request/response interceptors

---

# Author

Balaji

API Automation Framework using **Java + Playwright + TestNG**.

---

# License

This project is intended for educational and framework design purposes.

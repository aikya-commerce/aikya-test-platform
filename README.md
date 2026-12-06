# AIKYA Test Platform

A centralized testing project for the AIKYA Commerce microservices ecosystem. It currently contains a small Spring Boot Eureka client used to verify service registration, discovery, and a sample HTTP endpoint for API Gateway routing validation.

## Current infrastructure smoke test

### Prerequisites

Start these applications:

1. `aikya-service-registry` at `http://localhost:8761`.
2. This test client, which registers as `AIKYA-TEST-SERVICE` on a random HTTP port.
3. `aikya-api-gateway` at `http://localhost:8080`.

### Run

From this repository:

```bash
./mvnw clean package
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd clean package
.\mvnw.cmd spring-boot:run
```

The client registers with Eureka and polls its discovery registry for up to 60 seconds. A successful discovery prints the instance details and a PASS message.

## Sample endpoint

The test application exposes:

```http
GET /api/test/hello
```

Direct invocation uses the dynamically assigned port shown in the application logs. The preferred gateway smoke test is:

```http
GET http://localhost:8080/api/test/hello
```

Expected response:

```json
{
  "status": "UP",
  "message": "Hello from the AIKYA test service!",
  "service": "AIKYA-TEST-SERVICE"
}
```

A successful response through port 8080 verifies that the gateway can resolve the service through Eureka and route the request to the registered instance.

## Eureka registration check

Open `http://localhost:8761` and confirm `AIKYA-TEST-SERVICE` appears in the registered instances. Stop the test client with Ctrl+C. Eureka client shutdown should deregister the instance; allow for registry status/eviction timing when checking the dashboard.

## Scope and boundaries

This is a test utility, not a production business microservice. It currently supports infrastructure smoke testing. The broader test-platform plan is documented in [AIKYA Test Platform Strategy](https://github.com/aikya-commerce/aikya-docs/blob/main/testing/AIKYA-TEST-PLATFORM.md).

Planned test coverage includes independent service/API suites, component and contract tests, integration tests, end-to-end workflows, and controlled performance tests. Production application code remains in its respective service repository; service-specific unit tests should also live alongside each service implementation.

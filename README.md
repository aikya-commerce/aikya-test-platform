# AIKYA Test Platform

A lightweight Spring Boot test client used to verify that the AIKYA Eureka Service Registry accepts service registration and supports service discovery.

## Eureka registration smoke test

### Prerequisite

Start `aikya-service-registry` and confirm that its dashboard is available at:

`http://localhost:8761`

### Run

From this repository:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The test client starts on a random port, registers as `AIKYA-TEST-SERVICE`, and polls its Eureka client's discovery registry for up to 60 seconds. A successful discovery prints the instance details and a PASS message.

Open `http://localhost:8761` and confirm that `AIKYA-TEST-SERVICE` appears in the registered instances.

Stop the test client with Ctrl+C. Eureka client shutdown should deregister the instance; allow for the registry's status/eviction timing when checking the dashboard.

## Scope

This is a test client, not a production business microservice. It currently verifies the Eureka client registration and discovery path. It does not yet test high availability, failure recovery, security, or production lease tuning.

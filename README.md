# Leave Management Workflow

A Spring Boot worker application for a Camunda 8 leave approval workflow.

## Requirements

- Java 21
- Maven
- A reachable self-managed Camunda 8 cluster

## Run

Start a Camunda 8 cluster with its gRPC and REST endpoints available at
`http://127.0.0.1:26500` and `http://127.0.0.1:8080`, then run:

```shell
mvn spring-boot:run
```

The workers handle leave balance checks, automatic decisions, manager
decisions, and leave status notifications. The BPMN process and forms are in
`src/main/resources`.

## Test

```shell
mvn clean test
```

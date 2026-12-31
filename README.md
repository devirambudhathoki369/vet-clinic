# vet-clinic

Spring Boot REST API for a veterinary clinic (5COSC019W coursework).

- **Domain:** 1, Veterinary Clinic
- **Variant:** A, emergency appointments displace routine ones
- **Personal extension (F9):** TODO

## Requirements

- JDK 25 (the full JDK, not only the JRE)
- No Maven install needed, the wrapper is included

## Run

```
./mvnw spring-boot:run
```

The application starts on port 8088. Swagger UI: http://localhost:8088/swagger-ui/index.html

## Test

```
./mvnw clean test
```

## Endpoints

The first version uses in-memory storage. Data is cleared when the application restarts.

| Method | Path | Description | Requirement |
| ------ | ---- | ----------- | ----------- |
| GET | `/owners` | List owners | Owner management |
| GET | `/owners/{id}` | Find an owner | Owner management |
| POST | `/owners` | Add an owner | Owner management |
| GET | `/pets` | List pets | Pet management |
| GET | `/pets/{id}` | Find a pet | Pet management |
| POST | `/pets` | Add a pet | Pet management |
| GET | `/vets` | List vets | Vet management |
| GET | `/vets/{id}` | Find a vet | Vet management |
| POST | `/vets` | Add a vet | Vet management |
| GET | `/appointments` | List appointments | Appointment management |
| GET | `/appointments/{id}` | Find an appointment | Appointment management |
| POST | `/appointments` | Add an appointment | Appointment management |

## Business rule values

None yet. List each value set in `application.properties` here.

| Property | Value | Used for |
| -------- | ----- | -------- |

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

The project is set to Java 25. Make sure `JAVA_HOME` points to a full JDK before running Maven.

## Endpoints

The first version uses in-memory storage. Data is cleared when the application restarts.

Missing records return HTTP 404 with a small JSON object containing an `error` message.

| Method | Path | Description | Requirement |
| ------ | ---- | ----------- | ----------- |
| GET | `/owners` | List owners | Owner management |
| GET | `/owners/{id}` | Find an owner | Owner management |
| POST | `/owners` | Add an owner | Owner management |
| PUT | `/owners/{id}` | Update an owner | Owner management |
| DELETE | `/owners/{id}` | Delete an owner | Owner management |
| GET | `/pets` | List pets | Pet management |
| GET | `/pets/{id}` | Find a pet | Pet management |
| POST | `/pets` | Add a pet | Pet management |
| PUT | `/pets/{id}` | Update a pet | Pet management |
| DELETE | `/pets/{id}` | Delete a pet | Pet management |
| GET | `/vets` | List vets | Vet management |
| GET | `/vets/{id}` | Find a vet | Vet management |
| POST | `/vets` | Add a vet | Vet management |
| PUT | `/vets/{id}` | Update a vet | Vet management |
| DELETE | `/vets/{id}` | Delete a vet | Vet management |
| GET | `/appointments` | List appointments | Appointment management |
| GET | `/appointments/{id}` | Find an appointment | Appointment management |
| POST | `/appointments` | Add an appointment | Appointment management |
| PUT | `/appointments/{id}` | Update an appointment | Appointment management |
| DELETE | `/appointments/{id}` | Delete an appointment | Appointment management |

## Example request

The application sets the ID, so a new record does not need one.

```json
POST /owners
{
  "name": "Sita",
  "phone": "9800000000",
  "email": "sita@example.com"
}
```

## Business rule values

The application uses these values in the first API slice.

| Property | Value | Used for |
| -------- | ----- | -------- |
| `server.port` | `8088` | Application HTTP port |
| `spring.application.name` | `vet-clinic` | Spring application name |

# Location Service

Microservice responsible for distance estimation and dynamic fare calculation between pickup and drop-off locations.

## Tech Stack
- **Language:** Java
- **Framework:** Spring Boot, Spring Web
- **Build Tool:** Maven

## Key Features
- Fare calculation endpoints (`LocationController`, `FareRequestDto`, `FareResponseDto`)
- Decoupled pricing and location calculation logic (`LocationService`)

## Running Locally
```bash
./mvnw spring-boot:run

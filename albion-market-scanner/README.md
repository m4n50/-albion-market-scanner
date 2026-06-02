# Albion Market Scanner

Market scanner for Albion Online.

Searches profitable opportunities between cities using the Albion Online Data API.

---

## Features

* Compare prices between Albion cities
* Search profitable trade opportunities
* ROI calculation
* Profit calculation
* Quantity simulation
* Total investment calculation
* Total profit calculation
* Budget filtering
* Result limiting
* Request validation
* Structured error responses
* Interactive Swagger/OpenAPI documentation
* Integration tests
* Unit tests
* Type-safe city selection using Java Enums

---

## Validation

The API validates request parameters before processing.

Examples:

* Quantity must be greater than or equal to 1
* Maximum investment must be greater than 0
* Cities are validated using a Java Enum
* Invalid requests return structured error responses

---

## Architecture

```text
HTTP Request
    ↓
MarketController
    ↓
MarketService
    ↓
AlbionMarketClient
    ↓
Albion Online Data API
    ↓
Opportunity Calculation
    ↓
JSON Response
```

---

## Requirements

- Java 21 (or your version)
- Maven
- Spring Boot

---

## Run Project

Run the application:
```bash
mvn spring-boot:run
```

## API Documentation

---

Swagger UI is available at:

http://localhost:8080/swagger-ui/index.html

OpenAPI specification:

http://localhost:8080/v3/api-docs

---

## Endpoint

GET `/market/prices`

Example:

```text
http://localhost:8080/market/prices?cities=Bridgewatch&cities=Martlock&itemIds=T4_BAG&itemIds=T4_CAPE&minProfit=0&maxInvestment=300000&limit=5&quantity=100
```

Error example:

```text
{
"error": "Validation Error",
"message": "getBestOpportunities.quantity: must be greater than or equal to 1"
}
```
---

## Future Work

- 
- Enchantments
- Transport weight
- Black Market integration
- Database
- Docker / Podman
- UI
- Deployment

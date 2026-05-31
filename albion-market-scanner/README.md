# Albion Market Scanner

Market scanner for Albion Online.

Searches profitable opportunities between cities using the Albion Online Data API.

---

## Features

- Multi-city comparison
- Multiple item scanning
- Profit calculation
- ROI calculation
- Quantity simulation
- Total investment calculation
- Total profit calculation
- Minimum ROI filter
- Maximum investment filter
- Result limiting

---

## Architecture

```text
MarketController
        ↓
MarketService
        ↓
AlbionMarketClient
        ↓
Albion Data API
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

## Swagger UI

Open:

http://localhost:8080/swagger-ui/index.html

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

- Enchantments
- Transport weight
- Black Market integration
- Database
- Docker / Podman
- UI
- Deployment

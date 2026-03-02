# 📦 E-Commerce Shipping Charge Estimator

## 🚀 Overview

This application calculates shipping charges for a B2B e-commerce marketplace similar to Jumbotail. It determines:

- Nearest warehouse for a seller
- Shipping cost based on distance, weight, and transport mode
- Delivery speed surcharge (standard / express)

The system simulates a logistics pricing engine for Kirana store deliveries.

---

## 🏗 Architecture

The project follows clean layered architecture:

Controller → Service → Strategy → Repository → Database

### Design Patterns Used

- Strategy Pattern (Transport Modes)
- Factory Pattern (Strategy selection)
- Global Exception Handling
- DTO-based structured responses

---

## 📊 Shipping Logic

### Transport Modes

| Distance       | Mode        | Rate (₹/km/kg) |
|---------------|------------|----------------|
| 0–100 km     | Mini Van   | 3              |
| 100–500 km   | Truck      | 2              |
| 500+ km      | Aeroplane  | 1              |

### Delivery Speeds

- **Standard** → ₹10 base charge
- **Express** → ₹10 + ₹1.2 per kg extra

Distance is calculated using the **Haversine formula**.

---

## 🛠 Tech Stack

- Java 17
- Spring Boot 3.5.11
- Spring Data JPA
- H2 Database (In-Memory)
- Maven

---

## ▶️ How To Run

```bash
./mvnw clean install
./mvnw spring-boot:run
```

Server runs on:

```
http://localhost:8080
```

H2 Console:

```
http://localhost:8080/h2-console
```

JDBC URL:
```
jdbc:h2:mem:testdb
```

Username:
```
sa
```

Password:
(empty)
```

---

## 📡 API Endpoints

### 1️⃣ Get Nearest Warehouse

```
GET /api/v1/warehouse/nearest?sellerId=1
```

Response:
```json
{
  "id": 1,
  "name": "BLR_Warehouse",
  "latitude": 12.99999,
  "longitude": 77.923273
}
```

---

### 2️⃣ Get Shipping Charge

```
GET /api/v1/shipping-charge?sellerId=1&customerId=1&productId=1&deliverySpeed=standard
```

Response:
```json
{
  "shippingCharge": 264.45,
  "nearestWarehouse": {
    "id": 1,
    "name": "BLR_Warehouse",
    "latitude": 12.99999,
    "longitude": 77.923273
  }
}
```

---

### 3️⃣ Combined Calculation (POST)

```
POST /api/v1/shipping-charge/calculate
```

Request Body:
```json
{
  "sellerId": 1,
  "customerId": 1,
  "productId": 1,
  "deliverySpeed": "express"
}
```

---

## ⚠ Error Handling

The application includes global exception handling.

Example (Invalid Seller):

```json
{
  "timestamp": "2026-03-02T22:35:16",
  "message": "Seller not found"
}
```

HTTP Status: 404 NOT FOUND

---

## 📌 Assumptions

- One product per shipping calculation
- Seller drops products to nearest warehouse
- H2 database used for simplicity (can be replaced with PostgreSQL)
- Sample data is auto-loaded on application startup

---

## 🔮 Future Improvements

- Add caching (Redis)
- Add Swagger/OpenAPI documentation
- Add pagination for warehouse lookup
- Add comprehensive unit tests
- Add authentication & authorization layer
- Replace H2 with production database

---

## ✅ Final Highlights

✔ Clean layered architecture  
✔ Strategy Pattern implementation  
✔ Factory Pattern usage  
✔ Haversine distance calculation  
✔ Proper exception handling  
✔ Structured API responses  
✔ Professional documentation

---

## 📦 Submission Notes

Before submission:

1. Run:
```bash
./mvnw clean
```

2. Remove:
- `target/`
- `.idea/`
- `.DS_Store`

3. Zip the project folder
4. Upload the ZIP file

---

Built as part of backend assignment evaluation.
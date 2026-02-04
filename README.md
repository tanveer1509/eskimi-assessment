# Eskimi Backend Engineer Assessment

Small Spring Boot app for the Eskimi engineering assessment. It exposes 3 JSON REST endpoints:

- **Days between two dates** (no date libraries used for the calculation)
- **Number to words** (0 <= n < 1000, up to 2 decimal places)
- **Temperature stats for Dhaka between two dates** (min / max / average + text versions)

All input/output is JSON.

## Tech
- Java / Spring Boot
- Maven (wrapper included)
- Docker

## Date format
This project uses `DD/MM/YYYY` (example: `18/01/2024`).

---

## Run locally (without Docker)

### Requirements
- Java 17+
- macOS/Linux: `./mvnw`
- Windows: `mvnw.cmd`

### Run tests
```
./mvnw clean test
```

### Start the app
```
./mvnw spring-boot:run
```
App runs on: http://localhost:8080

## Run with Docker
(Docker Desktop installed and running)

- Build the image (from the project root)
```
docker build -t eskimi-assessment .
```

- Run the container
```
docker run --rm -p 8080:8080 eskimi-assessment
```
App runs on: http://localhost:8080

### API
(All endpoints are POST and accept JSON bodies)
### 1) Days Between
- POST /days-between

**Request:**
```
{"startDate":"18/01/2024","endDate":"01/02/2024"}
```
**Response:**
```
{"days":14}
```
**Curl:**
```
curl -X POST "http://localhost:8080/days-between" \
  -H "Content-Type: application/json" \
  -d '{"startDate":"18/01/2024","endDate":"01/02/2024"}'
```

### 2) Number to Words
- POST /number-to-words

**Request:**
```
{"number":17.96}
```
**Response:**
```
{"words":"seventeen point nine six"}
```
**Curl:**
```
curl -X POST "http://localhost:8080/number-to-words" \
  -H "Content-Type: application/json" \
  -d '{"number":17.96}'
```
### 3) Temperature Stats
- POST /temperature-stats

**Request:**
```
{"startDate":"18/01/2024","endDate":"01/02/2024"}
```
**Response:**
```
{
  "min": 10.3,
  "max": 25.8,
  "average": 17.96,
  "minText": "positive ten point three",
  "maxText": "positive twenty five point eight",
  "averageText": "positive seventeen point nine six"
}
```
**Curl:**
```
curl -X POST "http://localhost:8080/temperature-stats" \
  -H "Content-Type: application/json" \
  -d '{"startDate":"18/01/2024","endDate":"01/02/2024"}'
```

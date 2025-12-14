# Weather Prediction — React (Redux) + Spring Boot (JDK 21)

A production-ready app that shows the **next 3 days** high/low temperatures and advisories:
- 🌧️ Carry umbrella (rain)
- ☀️ Use sunscreen lotion (> 40°C)
- 💨 It’s too windy, watch out! (> 10 mph)
- ⛈️ Don’t step out! A Storm is brewing! (thunderstorm)

## Architecture
- **Frontend**: React + Redux Toolkit + Jest tests (TDD/BDD style)
- **Backend**: Spring Boot 3 (JDK 21), Maven, Swagger/OpenAPI, JaCoCo, Mockito
- **Resilience**: Offline stub, in-memory cache, simple circuit breaker
- **Delivery**: Jenkins Pipeline + Docker (single image, serves UI & API on **port 8080**)

## Quickstart

### 1) Frontend (dev)
```bash
cd frontend
npm ci
npm test
npm run dev    # Dev server on http://localhost:5173 (proxy to backend)
```

### 2) Backend (dev)
```bash
cd backend
export WEATHER_API_KEY=<your_openweather_key>
mvn spring-boot:run
# API: http://localhost:8080/api/v1/forecast?city=London
# Swagger: http://localhost:8080/swagger-ui.html
```

### 3) Docker (build UI + backend into one image)
```bash
# From repo root
export WEATHER_API_KEY=<your_openweather_key>
docker build -t weather-app:1.0 -f backend/Dockerfile .
docker run --rm -p 8080:8080 -e WEATHER_API_KEY="$WEATHER_API_KEY" weather-app:1.0
# Open http://localhost:8080
```

## API
- `GET /api/v1/forecast?city=London[&units=metric|imperial][&offline=true|false][&day=YYYY-MM-DD]`
- `GET /api/v1/health`
- **Swagger:** `/swagger-ui.html`

## Config (env vars)
- `WEATHER_API_KEY` (required for online mode)
- `OFFLINE_DEFAULT` (`true|false`, default `false`)
- `CACHE_TTL_MS` (default `600000`), `CB_MAX_FAILURES` (3), `CB_COOLDOWN_MS` (60000)

## Testing & Coverage
- **Frontend**: `npm test`
- **Backend**: `mvn verify` → JaCoCo at `backend/target/site/jacoco/index.html`

## Notes
- Port **8080** serves both UI (static) and API (Spring Boot).
- When upstream API fails, the service responds using cache or offline stub.

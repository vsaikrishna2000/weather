# ===== Stage 1: Frontend build =====
FROM node:20-alpine AS frontend
WORKDIR /ui
COPY frontend/ ./
RUN npm ci && npm run build

# ===== Stage 2: Backend build =====
FROM maven:3.9.9-eclipse-temurin-21 AS maven
WORKDIR /app
COPY backend/ ./
# copy built UI into Spring Boot static resources
COPY --from=frontend /ui/dist/ ./src/main/resources/static/
RUN mvn -q -DskipTests=false clean package

# ===== Stage 3: Runtime =====
FROM eclipse-temurin:21-jre-alpine
WORKDIR /opt/app
COPY --from=maven /app/target/*.jar app.jar
EXPOSE 8080
ENV SERVER_PORT=8080
ENTRYPOINT ["java","-jar","app.jar"]

# ============================================================
# Dockerfile - EV Seminar Registration System
# SEHS4701 Group B01_G06
# Members: 24044918S, 24060353S, 24059643S, 24045141S, 24060501S, 24049674S
# ============================================================
# Multi-stage build: Maven compile + lightweight JRE runtime
# ============================================================

# Stage 1: Build with Maven
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY source_code/pom.xml .
RUN mvn dependency:go-offline -B
COPY source_code/src ./src
RUN mvn clean package -DskipTests -B

# Stage 2: Run with lightweight JRE
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/ev-seminar-registration-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]

## Railway-friendly multi-stage build for JHipster/Spring Boot
FROM maven:3.9.9-eclipse-temurin-17 AS build

WORKDIR /app

# Copy pom and download deps first for better caching
COPY pom.xml ./
RUN mvn -q -DskipTests dependency:go-offline

# Copy the rest and build production jar
COPY . .
RUN mvn -q -Pprod -DskipTests clean package

FROM eclipse-temurin:17-jre
WORKDIR /app

# Railway injects PORT; Spring will read it from application-prod.yml
ENV SPRING_PROFILES_ACTIVE=prod

COPY --from=build /app/target/*.jar /app/app.jar

EXPOSE 8080
# Ensure we always bind to Railway's injected PORT (or fall back to 8080).
CMD ["sh", "-c", "java -Dserver.port=${PORT:-8080} -jar /app/app.jar"]


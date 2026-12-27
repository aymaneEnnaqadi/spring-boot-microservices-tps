# syntax=docker/dockerfile:1
# Stage 1: build the .war with Maven + JDK 17
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN --mount=type=cache,target=/root/.m2 mvn -q -B package -DskipTests && cp target/*.war app.war

# Stage 2: run it. A Spring Boot .war is executable: java -jar works, JSPs included
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/app.war app.war
ENTRYPOINT ["java", "-jar", "app.war"]

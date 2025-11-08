# Backend multi-stage Dockerfile
# Build stage
FROM maven:3.9.4-eclipse-temurin-21 AS build
WORKDIR /workspace
# cache maven dependencies
COPY pom.xml mvnw mvnw.cmd ./
COPY .mvn .mvn
RUN mvn -B -f pom.xml -q dependency:go-offline

# copy sources and build
COPY src ./src
RUN mvn -B -f pom.xml -DskipTests package

# Run stage
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
ARG JAR_FILE=target/*-SNAPSHOT.jar
COPY --from=build /workspace/target/*.jar ./app.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","/app/app.jar"]

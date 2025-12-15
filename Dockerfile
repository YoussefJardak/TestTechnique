# # Use a base image with Java 21
# FROM bellsoft/liberica-openjdk-debian:21


# # Copy the JAR package into the image
# ARG JAR_FILE=target/*.jar
# COPY ${JAR_FILE} app.jar

# # Expose the application port
# EXPOSE 8080

# # Run the App
# ENTRYPOINT ["java", "-jar", "/app.jar"]

# -------- BUILD STAGE --------
# -------- BUILD STAGE --------
FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline

COPY src ./src
RUN mvn clean package 

# -------- RUNTIME STAGE --------
FROM eclipse-temurin:21-jre

WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]

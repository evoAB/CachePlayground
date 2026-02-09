# Use a base image with JDK
FROM eclipse-temurin:17-jdk-alpine

# Set work directory
WORKDIR /app

# Copy Maven build (jar)
COPY target/*.jar app.jar

# Expose port (same as Spring Boot server.port)
EXPOSE 8080

# Command to run the jar
ENTRYPOINT ["java", "-jar", "app.jar"]

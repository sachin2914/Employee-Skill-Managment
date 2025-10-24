# 1. Use a lightweight base image with Java 17 (Temurin JRE)
FROM eclipse-temurin:17-jre-alpine

# 2. Set working directory inside the container
WORKDIR /app

# 3. Copy the built JAR file into the container
COPY target/auth-service-0.0.1-SNAPSHOT.jar auth-service.jar

# 4. Expose the port (matches your Spring Boot server.port)
EXPOSE 8081

# 5. Run the Spring Boot application
ENTRYPOINT ["java", "-jar", "auth-service.jar"]

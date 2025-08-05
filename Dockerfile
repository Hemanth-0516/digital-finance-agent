# Use OpenJDK as base image
FROM eclipse-temurin:17-jre

# Add the jar file to the container
COPY target/financeagent-0.0.1-SNAPSHOT.jar /app/financeagent.jar

# Expose port 8080
EXPOSE 8080

# Run the Spring Boot jar
ENTRYPOINT ["java", "-jar", "/app/financeagent.jar"]

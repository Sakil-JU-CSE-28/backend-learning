# Step 1: Use a valid Java 17 base image
FROM eclipse-temurin:17-jre-jammy

# Step 2: Set the working directory inside the container
WORKDIR /app

# Step 3: Copy the Spring Boot JAR file into the container
COPY target/testing-0.0.1-SNAPSHOT.jar app.jar

# Step 4: Expose the port your application runs on
EXPOSE 7777

# Step 5: Run the Spring Boot application
CMD ["java", "-jar", "app.jar"]

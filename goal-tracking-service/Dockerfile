# Use an official Gradle image to build the app
FROM gradle:8.14.3-jdk21 AS builder
WORKDIR /home/gradle/project

# Copy project files
COPY --chown=gradle:gradle . .

# Build the JAR using gradle wrapper
RUN chmod +x gradlew && ./gradlew build --no-daemon -x test


# Use a lightweight JDK image to run the app
FROM eclipse-temurin:21-jdk-jammy
WORKDIR /app

# Copy the JAR from the builder stage
COPY --from=builder /home/gradle/project/build/libs/*.jar app.jar

# Expose the port your app runs on
EXPOSE 8082

# Run the app
ENTRYPOINT ["java","-jar","app.jar"]

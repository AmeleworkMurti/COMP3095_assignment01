# Use a Gradle + JDK 21 image to build the app
FROM gradle:8.14.3-jdk21-jammy AS build

# Set working directory
WORKDIR /app

# Copy Gradle wrapper and build files
COPY build.gradle settings.gradle ./
COPY gradle ./gradle

# Download dependencies (cache this layer)
RUN gradle build --no-daemon || return 0

# Copy source code
COPY src ./src

# Build the app
RUN gradle bootJar --no-daemon

# --- Runtime stage ---
FROM eclipse-temurin:21-jdk-jammy

WORKDIR /app

# Copy jar from build stage
COPY --from=build /app/build/libs/*.jar app.jar

# Expose the port your service runs on
EXPOSE 8081

# Run the app
ENTRYPOINT ["java","-jar","app.jar"]

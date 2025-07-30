# Multi-stage build for Kotlin Ktor application
FROM gradle:8.14.1-jdk21 AS builder

WORKDIR /app

# Copy gradle files
COPY gradle/ gradle/
COPY gradlew .
COPY gradlew.bat .
COPY settings.gradle.kts .
COPY app/build.gradle.kts app/

# Download dependencies
RUN ./gradlew app:dependencies --no-daemon

# Copy source code
COPY app/src/ app/src/

# Build the application
RUN ./gradlew app:shadowJar --no-daemon

# Runtime stage
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Copy the built JAR from builder stage
COPY --from=builder /app/app/build/libs/app-*-all.jar app.jar

# Set environment variables
ENV PORT=8085

# Expose the port
EXPOSE 8085

# No health check needed for now

# Run the application
CMD ["java", "-jar", "app.jar"]
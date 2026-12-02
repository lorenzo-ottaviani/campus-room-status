# ==============================================================================
# Stage 1: Build the application with JDK 21 and Maven Wrapper
# ==============================================================================
FROM eclipse-temurin:21-jdk-alpine AS builder

WORKDIR /build

# Copy Maven wrapper and POM first to leverage Docker layer caching for dependencies
COPY .mvn/ .mvn
COPY mvnw pom.xml ./

# Normalize line endings (Windows CRLF -> Unix LF) and grant execution permissions
RUN sed -i 's/\r$//' mvnw && chmod +x mvnw

# Pre-fetch Maven dependencies (cached unless pom.xml changes)
RUN ./mvnw dependency:go-offline -B

# Copy application source code and package the executable JAR
COPY src ./src
RUN ./mvnw clean package -DskipTests -B

# ==============================================================================
# Stage 2: Minimal production runtime image (JRE only)
# ==============================================================================
FROM eclipse-temurin:21-jre-alpine AS runtime

LABEL org.opencontainers.image.title="Campus Room Status API" \
      org.opencontainers.image.description="Real-time campus room availability REST API" \
      org.opencontainers.image.vendor="La Plateforme"

WORKDIR /app

# Create a dedicated non-root user and group for security hardening
RUN addgroup -S spring && adduser -S spring -G spring

# Copy only the compiled artifact from the builder stage with proper ownership
COPY --from=builder --chown=spring:spring /build/target/*.jar app.jar

# Switch to non-root user
USER spring:spring

# Expose default Spring Boot HTTP port
EXPOSE 8080

# Monitor container health via the required /api/v1/health endpoint
HEALTHCHECK --interval=30s --timeout=5s --start-period=25s --retries=3 \
  CMD wget --no-verbose --tries=1 --spider http://localhost:8080/api/v1/health || exit 1

# Run the JAR with container-aware JVM memory limits
ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "/app/app.jar"]

FROM gradle:8.5-jdk21 AS builder
WORKDIR /app
COPY service/ .
RUN gradle bootJar --no-daemon
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=builder /app/build/libs/*.jar app.jar
ENV SERVER_COMPRESSION_ENABLED=true
ENV SERVER_COMPRESSION_MIME_TYPES=application/json,application/xml,text/html,text/xml,text/plainؤمثشق
ENTRYPOINT ["java", "-jar", "app.jar"]

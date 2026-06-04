FROM eclipse-temurin:21-jre-alpine

RUN addgroup -S appgroup && adduser -S appuser -G appgroup

ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} /app/app.jar

RUN chown -R appuser:appgroup /app
USER appuser

EXPOSE 8180
ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "/app/app.jar"]

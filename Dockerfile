# ── Etapa 1: compilar con Maven ───────────────────────────────
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

# Instalar Maven directamente en la imagen
RUN apk add --no-cache maven

COPY pom.xml .
RUN mvn dependency:go-offline -B -q || true

COPY src ./src
RUN mvn package -DskipTests -B -q

# ── Etapa 2: imagen final ligera ──────────────────────────────
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

RUN mkdir -p uploads/comprobantes && \
    addgroup -S spring && adduser -S spring -G spring && \
    chown -R spring:spring /app

USER spring:spring

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]

# ── Etapa 1: compilar con Maven ───────────────────────────────
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

COPY pom.xml .
COPY mvnw .
COPY .mvn .mvn

RUN chmod +x mvnw && \
    ./mvnw dependency:go-offline -B -q || true

COPY src ./src
RUN ./mvnw package -DskipTests -B -q

# ── Etapa 2: imagen final ligera ──────────────────────────────
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Crear directorio de uploads ANTES de cambiar usuario
RUN mkdir -p uploads/comprobantes && \
    addgroup -S spring && adduser -S spring -G spring && \
    chown -R spring:spring /app

USER spring:spring

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]

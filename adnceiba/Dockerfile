# ============================================
# Paso 1: BUILD — Compilar la aplicación
# ============================================
FROM maven:3.9-eclipse-temurin-17-alpine AS build
WORKDIR /app
# Copiamos el código fuente y empaquetamos
COPY pom.xml .
COPY src ./src
# Compilamos el proyecto (esto descargará las dependencias necesarias de forma segura)
RUN mvn clean package -DskipTests

# ============================================
# Paso 2: RUNTIME — Ejecutar la aplicación
# ============================================
FROM eclipse-temurin:17-jre-alpine AS runtime
WORKDIR /app
# Copiar solo el JAR compilado del paso 1 anterior
COPY --from=build /app/target/*.jar app.jar
# Variables de entorno
ENV SPRING_PROFILES_ACTIVE=prod
ENV DB_HOST=postgres
ENV DB_PORT=5432
ENV DB_NAME=adnceiba
ENV DB_USER=postgres
ENV DB_PASSWORD=postgres
ENV DDL_HIBERNATE=validate
ENV JPA_SHOW_SQL=false
ENV LOGGING_LEVEL_ROOT=INFO
ENV LOGGING_LEVEL_APPLICATION=DEBUG
# Health check: Docker verifica si la app está viva
HEALTHCHECK --interval=30s --timeout=3s --start-period=40s --retries=3 \
  CMD wget --no-verbose --tries=1 --spider http://localhost:8080/actuator/health || exit 1
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
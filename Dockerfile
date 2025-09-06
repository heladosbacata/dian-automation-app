# Fase 1: Construir la aplicación con Gradle y Java 21
FROM gradle:8.5-jdk21 AS build
WORKDIR /home/gradle/src
COPY --chown=gradle:gradle . .
# Usamos -x test para saltar las pruebas y hacer la construcción más rápida
RUN gradle build --no-daemon -x test

# Fase 2: Crear la imagen final y ligera para ejecutar la aplicación
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
# Copiamos solo el archivo .jar compilado desde la fase de construcción
COPY --from=build /home/gradle/src/build/libs/*.jar app.jar
# Este es el comando que se ejecutará para iniciar el servidor
ENTRYPOINT ["java", "-jar", "app.jar"]
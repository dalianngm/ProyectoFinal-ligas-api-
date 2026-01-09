# Imagen base con Java 17
FROM eclipse-temurin:17-jdk-alpine

# Directorio de trabajo dentro del contenedor
WORKDIR /app

# Copiamos el wrapper de Maven y el pom
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# Damos permisos de ejecución
RUN chmod +x mvnw

# Descargamos dependencias (cachea esta capa)
RUN ./mvnw dependency:go-offline

# Copiamos el código fuente
COPY src src

# Compilamos el proyecto
RUN ./mvnw clean package -DskipTests

# Puerto expuesto por Spring Boot
EXPOSE 8080
1
# Comando para ejecutar la app
ENTRYPOINT ["java", "-jar", "target/*.jar"]

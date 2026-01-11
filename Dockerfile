# Folosim o imagine de bază cu Java 17 (cite: 699)
FROM amazoncorretto:17-al2-jdk

# Setăm directorul de lucru în container
WORKDIR /app

# Copiem fișierul .jar generat de Maven în container
COPY target/*.jar app.jar

# Expunem portul pe care rulează Spring Boot (cite: 444)
EXPOSE 8080

# Comanda de pornire a aplicației
ENTRYPOINT ["java", "-jar", "app.jar"]

# DSG Java Practice (ArcGIS + Microservice)

This is a hands-on, two-module Maven project to practice building a geophysical desktop app with ArcGIS Runtime **and** a Spring Boot microservice.

## Modules
- `dsg-service`: Spring Boot microservice exposing simple geophysical endpoints
- `dsg-desktop`: JavaFX desktop app using ArcGIS Runtime and calling the service

## Prerequisites
- Java 17 (Temurin recommended)
- Maven 3.9+
- ArcGIS API key (for basemap & Runtime)

## Build
```bash
mvn -q -DskipTests package
```

## Run service
```bash
java -jar dsg-service/target/dsg-service-0.1.0.jar
```
OpenAPI/Swagger UI: http://localhost:8080/swagger-ui/index.html

## Run desktop
```bash
mvn -q -f dsg-desktop/pom.xml javafx:run
```

Configure `dsg-desktop/src/main/resources/app.properties`:
```
arcgis.apiKey=YOUR_ARCGIS_API_KEY
arcgis.featureServiceUrl=https://services.arcgis.com/.../FeatureServer/0
dsg.serviceBaseUrl=http://localhost:8080
dsg.apiKey=dev-key
```

## Docker (service)
```bash
cd dsg-service
mvn -q -DskipTests package
docker build -t dsg-service:0.1.0 .
```

## Notes
- Replace the demo API key with secure secret storage for production.
- ArcGIS Runtime may require native libs on first run (downloaded via Maven).

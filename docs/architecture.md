
# Architecture Overview

- **Desktop (JavaFX + ArcGIS Runtime)**: Renders basemap, adds a FeatureLayer from an ArcGIS Feature Service, and calls the compute microservice.
- **Service (Spring Boot)**: Offers REST endpoints for simple geophysical operations (normalize/clip, instantaneous amplitude). API-key protected.
- **Communication**: Desktop -> Service over HTTP with header `X-API-KEY`.

# Flui Template — Spring Boot 3

A minimal demo application built with **Spring Boot 3.5** (Java 21 LTS) and ready to deploy on [Flui](https://flui.cloud).

This template includes:

- ☕ Spring Boot 3.5 with Java 21
- 🩺 `/api/health` endpoint and `/actuator/health`
- 📦 In-memory item store with full CRUD (`/api/items`)
- 📖 OpenAPI 3 spec auto-generated via springdoc-openapi (`/api/openapi`)
- 📚 Swagger UI at `/docs`
- 🐳 Multi-stage Dockerfile (`#flui-managed`)
- ✅ Bean Validation with Jakarta Validation

## Local development

```bash
./mvnw spring-boot:run
```

(or use the generated `pom.xml` with your IDE)

App runs on http://localhost:8080

## Build with Docker

```bash
docker build -t flui-demo-spring-boot .
docker run -p 8080:8080 flui-demo-spring-boot
```

## Environment variables

| Variable | Default | Description |
|----------|---------|-------------|
| `APP_NAME` | `Flui Demo Spring Boot` | App name |
| `APP_VERSION` | `1.0.0` | App version |
| `PORT` | `8080` | HTTP port |
| `LOG_LEVEL` | `INFO` | Root logging level |

## Deploy with Flui

1. Click **Use this template** on GitHub
2. Connect to Flui
3. Click **Deploy**

## License

MIT

# Flui Template — Spring Boot 3

A minimal demo application built with **Spring Boot 3.5** (Java 21 LTS) and ready to deploy on [Flui](https://flui.cloud).

Includes:

- Spring Boot 3.5 on Java 21
- `/api/health` endpoint and `/actuator/health`
- In-memory item store with full CRUD on `/api/items`
- OpenAPI 3 spec via springdoc-openapi at `/api/openapi`
- Swagger UI at `/docs`
- Multi-stage `#flui-managed` Dockerfile
- Bean Validation with Jakarta Validation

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

This repo ships with a [`flui.yaml`](./flui.yaml) manifest describing the build strategy, port, healthcheck and resource profile.

From the CLI, with `flui` installed and authenticated against your cluster:

```bash
flui deploy ./flui.yaml
```

The CLI reads the manifest, triggers a build via GitHub Actions and rolls out the workload.

From the UI:

1. Click **Use this template** on GitHub.
2. Connect the new repository to Flui.
3. Click **Deploy**.

Built for [Flui](https://github.com/flui-cloud/flui-core) — see the main repo for cluster setup and CLI installation.

## License

MIT

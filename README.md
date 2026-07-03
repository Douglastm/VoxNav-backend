# VoxNav API

Fundacao inicial de uma API REST em Java 21 com Spring Boot 4 para apoiar um aplicativo Flutter voltado a idosos, com organizacao `feature-first`.

## Stack

- Java 21
- Spring Boot 4
- Maven
- PostgreSQL
- Flyway
- Lombok
- MapStruct
- Validation
- Swagger / OpenAPI
- Docker / Docker Compose
- WebClient
- Jackson

## Estrutura principal

```text
src/main/java/com/douglas/voxnav
├── Main.java
├── feature
│   ├── gemini
│   ├── health
│   ├── history
│   ├── overlay
│   ├── session
│   ├── speech
│   ├── tutorial
│   ├── vision
│   └── whatsapp
└── shared
    ├── client
    ├── config
    ├── constants
    ├── enums
    ├── exception
    ├── logging
    ├── mapper
    ├── response
    ├── util
    └── validation
```

Cada feature possui os diretorios:

```text
controller
service
repository
entity
dto/request
dto/response
mapper
validator
exception
```

## Executar localmente

```bash
docker compose up -d postgres
./mvnw spring-boot:run
```

## Documentacao

- Swagger UI: `http://localhost:8080/api/swagger-ui.html`
- OpenAPI Docs: `http://localhost:8080/api/docs`

# ScoutCars – Backend

Backend de **ScoutCars**, tienda online de autos a escala, desarrollado para la asignatura **DSY1104 Desarrollo Fullstack II** (Duoc UC, sección 008D).

**Integrantes:** Diego Bolivar, Claudio Escudero y Karla Miranda.

El frontend en React está en [ScoutCars](https://github.com/elbolivar2006/ScoutCars).

## Arquitectura

| Servicio | Puerto | Descripción |
|---|---|---|
| `ms-auth-usuarios` | 8081 | Registro, inicio de sesión con JWT, refresh token y gestión de usuarios y roles |
| `ms-catalogo-ventas` | 8082 | Productos, categorías, compras y boletas |
| `mysql-db` | 3307 | MySQL 8 con dos bases: `scoutcars_auth_db` y `scoutcars_ventas_db` |
| `scoutcars-frontend` | 5173 | Frontend React servido con Nginx (se construye desde `../ScoutCars-main`) |

Los dos microservicios validan el mismo token JWT. Roles: **ADMIN**, **VENDEDOR** y **CLIENTE**.

## Tecnologías

- Java 17 + Spring Boot 3.3
- Spring Security + JWT
- Spring Data JPA + MySQL 8
- Swagger / OpenAPI (springdoc)
- Docker y Docker Compose

## Estructura

```
ScoutCars-Backend/
├── docker-compose.yml
├── database/init.sql          # Crea las dos bases de datos
├── ms-auth-usuarios/          # Microservicio de autenticación y usuarios
└── ms-catalogo-ventas/        # Microservicio de catálogo y ventas
```

Cada microservicio se organiza en `controller`, `service`, `repository`, `model`, `dto` y `security`.

## Cómo ejecutarlo

Requiere Docker Desktop. La carpeta del frontend debe estar al lado de esta y llamarse `ScoutCars-main`:

```bash
git clone https://github.com/karlaaa21/ScoutCars-Backend.git
git clone https://github.com/elbolivar2006/ScoutCars.git ScoutCars-main
cd ScoutCars-Backend
docker compose up --build -d
docker compose ps
```

La primera vez tarda unos minutos. Al iniciar se cargan los usuarios, categorías y productos de prueba.

| Recurso | URL |
|---|---|
| Tienda (frontend) | http://localhost:5173 |
| Swagger autenticación | http://localhost:8081/swagger-ui.html |
| Swagger catálogo y ventas | http://localhost:8082/swagger-ui.html |

Para detener todo: `docker compose down`.

## Endpoints principales

**ms-auth-usuarios** (`http://localhost:8081/api/v1`)

| Método | Ruta | Acceso |
|---|---|---|
| POST | `/auth/register` | Público |
| POST | `/auth/login` | Público |
| POST | `/auth/refresh` | Público |
| GET | `/auth/me` | Usuario conectado |
| GET, POST | `/usuarios` | ADMIN |
| GET, PUT, DELETE | `/usuarios/{id}` | ADMIN |

**ms-catalogo-ventas** (`http://localhost:8082/api/v1`)

| Método | Ruta | Acceso |
|---|---|---|
| GET | `/productos`, `/productos/{id}`, `/productos/criticos` | Público |
| POST | `/productos` | ADMIN |
| PUT, DELETE | `/productos/{id}` | ADMIN |
| GET | `/categorias` | Público |
| POST | `/categorias` | ADMIN |
| POST | `/boletas` | Usuario conectado |
| GET | `/boletas` | ADMIN, VENDEDOR |
| GET | `/boletas/mis-compras` | Usuario conectado |

Para probar los endpoints protegidos en Swagger: iniciar sesión con `POST /auth/login`, copiar el `accessToken` y pegarlo en el botón **Authorize**.

## Cuentas de prueba

| Rol | Correo | Contraseña |
|---|---|---|
| Administrador | admin@duoc.cl | admin123 |
| Vendedor | vendedor@duoc.cl | vend123 |
| Cliente | cliente@gmail.com | clie123 |

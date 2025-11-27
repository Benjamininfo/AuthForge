# 🔐 Auth Forge – API REST con JWT y control de roles

Auth Forge es un proyecto backend desarrollado con **Spring Boot** que implementa:
- Autenticación JWT
- Autorización basada en roles
- Gestión de usuarios y proyectos
- Protección de endpoints con seguridad dinámica
- Documentación interactiva con Swagger

Diseñado como template profesional para sistemas que requieren autenticación real y control de acceso.

---

## 🏗 Tecnologías principales
| Tecnología | Uso |
|-----------|-----|
| Spring Boot 3 | Core del proyecto |
| Spring Security | Autenticación / Autorización |
| JWT | Manejo de sesiones |
| PostgreSQL | Base de datos |
| Flyway | Migraciones |
| Swagger (OpenAPI 3) | Documentación de APIs |
| Docker & Docker Compose | Entorno de despliegue |

---

## 📂 Estructura de módulos
| Módulo | Descripción |
|--------|-------------|
| `/auth` | Login, registro y roles |
| `/project` | CRUD de proyectos por usuario |
| `/config` | Seguridad, Swagger, CORS |
| `/migrations` | Scripts SQL |

---

## ⚙ Requisitos para ejecutar
### Opción 1 — Docker (recomendado)
> Solo necesitas tener Docker y Docker Compose instalados

```bash
docker compose up --build
```
>para detener el servicio ejecuta
```bash
docker compose down -v
```

### Opción 2 — Manual
Requiere de aplicaciones instaladas en tu pc
- Java 17+
- Maven 3+
- Base de datos PostgreSQL corriendo
```
> Configura src/main/resources/application.yaml con tu conexión a BD 

```yml
spring:
    datasource:
        url: jdbc:postgresql://localhost:5432/authforge
        username: {tu usuario de la bdd}
        password: {tu contraseña de la bdd}
```
> luego ejecutar
```bash
mvn spring-boot:run
```
---
## 🔑 Usuarios para pruebas

El login no se hace mediante Basic Auth, sino enviando JSON al endpoint:

| Usuario | Contraseña | Rol   |
|--------|------------|-------|
| admin  |    admin   | Admin |
| test	  |    test    | User  |

---
## 🔐 Autenticación
El login no se hace mediante Basic Auth, sino enviando JSON al endpoint:
```bash
POST /api/auth/login
```
Body requerido:
```json
{
  "username": "test",
  "passwd": "test"
}
```
Respuesta exitosa:
```json
{
  "token": "<JWT generado>",
  "username": "test",
  "role": "ROLE_USER"
}
```
---
## Uso del token
Agregar en cada request:
```
Authorization: Bearer <token>
```
---
## 📑 Swagger
Una vez que la aplicación está corriendo, ingresar: http://localhost:8080/swagger-ui/index.html

Swagger está configurado para aceptar JWT.

Solo presiona el botón Authorize 🔒 y pega: ```Bearer <token>```

---
## 📌 Endpoints principales
| Endpoint               | Método | Descripción                    | Roles       |
|------------------------| ------ | ------------------------------ | ----------- |
| `/api/auth/login`      | POST   | Login y entrega del JWT        | Público     |
| `/api/user/my`         | GET    | Perfil del usuario autenticado | USER, ADMIN |
| `/api/project/my`      | GET    | Lista de proyectos del usuario | USER, ADMIN |
| `/api/project/my/{id}` | GET    | Datos del proyecto propio      | USER, ADMIN |
| `/api/project/all`     | GET    | Listado completo de proyectos  | ADMIN       |
| `/api/project`         | POST   | Crear proyectos                | USER, ADMIN |

---
## 👨‍💻 Autor
Proyecto desarrollado como prueba de concepto y demostrar habilidades,
tanto como apreder y desarrollar estas. Benjamin Fuentes.
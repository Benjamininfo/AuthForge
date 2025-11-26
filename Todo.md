# 🚀 TODO – Auth Forge

Listado de mejoras, nuevas características y pendientes para las próximas versiones del proyecto.

---

## 🔧 Mejoras Técnicas
- [ ] Implementar tests unitarios y de integración (JUnit + Mockito).
- [ ] Añadir SonarQube para análisis estático de código.
- [ ] Configurar CI/CD (GitHub Actions).
- [ ] Implementar Rate Limiting para evitar fuerza bruta en /login.
- [ ] Cachear roles y datos estáticos con Spring Cache / Redis.
- [ ] Agregar paginación y ordenamiento avanzados a los listados de usuarios y proyectos.
- [ ] Optimizar manejo de excepciones con un Global Exception Handler robusto.

---

## 🔐 Seguridad
- [ ] Implementar Refresh Token + expiración corta del JWT.
- [ ] Invalidación de tokens al cambiar contraseña o cerrar sesión.
- [ ] Agregar verificación en dos pasos (2FA opcional).
- [ ] Auditoría de acciones críticas (crear/editar usuarios, roles, proyectos).

---

## 🌟 Nuevas características
- [ ] CRUD completo de roles desde el panel admin.
- [ ] Sistema de compartir proyectos entre usuarios.
- [ ] Historial de cambios del proyecto (ediciones – auditoría).
- [ ] Notificaciones por correo para cambios y asignaciones.
- [ ] Panel admin para estadísticas (cantidad de usuarios, proyectos, etc).

---

## 🧩 Arquitectura
- [ ] Migrar a microservicios en versión futura (Auth — Roles — Projects).
- [ ] Soporte multi-tenancy (varias organizaciones usando la misma plataforma).
- [ ] Registrar eventos mediante Apache Kafka para actividades del sistema.

---

## 🗂 Base de Datos
- [ ] Implementar migraciones avanzadas con Flyway (versionado del esquema).
- [ ] Seeding para nuevos entornos (dev / staging / producción).
- [ ] Soporte multibase (MySQL, PostgreSQL, SQL Server).

---

> 💡 Este archivo se actualizará conforme avance el proyecto.

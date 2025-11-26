# 🗺️ Roadmap — Auth Forge

Este roadmap define la evolución planificada del proyecto Auth Forge desde su versión mínima funcional (MVP) hacia una plataforma escalable y lista para producción.

---

## 🔹 Fase 1 — MVP (Completada parcialmente)
Objetivo: disponer de un sistema funcional de autenticación y gestión de proyectos.

- [x] Autenticación por JWT
- [x] Roles dinámicos desde base de datos
- [x] Endpoints CRUD de proyectos
- [x] Seguridad de rutas dependiendo del rol
- [x] Migraciones Flyway + seed inicial
- [x] Swagger UI

🔄 Mejoras pendientes de esta fase:
- [ ] Validaciones centralizadas de errores con ControllerAdvice
- [ ] Logs básicos de acceso y excepciones
- [ ] Test unitarios mínimos

---

## 🔹 Fase 2 — Experiencia de Usuario
Objetivo: hacer que la API sea más segura, más cómoda y más fácil de integrar.

- [ ] Refresh Token y expiración renovable
- [ ] Recuperación de contraseña vía email
- [ ] Bloqueo de cuenta por intentos fallidos
- [ ] Rate Limiting en `/api/auth/login`
- [ ] Exportación de proyectos en JSON/CSV
- [ ] Filtro de proyectos por fecha, nombre y estado
- [ ] Documentación Swagger más descriptiva + ejemplos

---

## 🔹 Fase 3 — Observabilidad y DevOps
Objetivo: preparar Auth Forge para entornos productivos.

- [ ] Dashboard de monitoreo (Prometheus + Grafana)
- [ ] Logs estructurados centralizados (ELK / Loki)
- [ ] Métricas de salud y performance `/actuator`
- [ ] Pipeline CI/CD (build, test, sonar, deploy)
- [ ] Imágenes Docker multi-stage optimizadas

---

## 🔹 Fase 4 — Seguridad Avanzada
Objetivo: controlar permisos más finos y trazabilidad completa.

- [ ] Permisos por acción: `PROJECT_VIEW`, `PROJECT_EDIT`, `PROJECT_DELETE`
- [ ] Ownership estricto (validación a nivel de base de datos)
- [ ] MFA (autenticación en dos pasos)
- [ ] Módulo de auditoría “Activity Log”
- [ ] Seguimiento de últimas sesiones e IP de acceso

---

## 🔹 Fase 5 — Integraciones y Escalabilidad
Objetivo: convertir Auth Forge en una plataforma interoperable.

- [ ] OAuth2 para iniciar sesión con Google / GitHub / Microsoft
- [ ] API pública para terceros con API Keys
- [ ] Multi-tenant (empresas/organizaciones)
- [ ] Microservicios (desacoplar `auth-service` y `project-service`)
- [ ] WebSockets para actualización de proyectos en tiempo real

---

## 🔹 Fase 6 — Complementos opcionales (Future Vision 🚀)
Ideas opcionales para convertir Auth Forge en un producto completo.

- [ ] Panel web administrativo (dashboard)
- [ ] Notificaciones push y correo para cambios de proyectos

---

## 🧭 Estrategia
Cada fase puede liberarse como una versión numerada:

| Versión | Fase |
|--------|------|
| 1.x | MVP y mejoras |
| 2.x | Experiencia de usuario |
| 3.x | Observabilidad / DevOps |
| 4.x | Seguridad avanzada |
| 5.x | Integraciones / escalabilidad |
| 6.x | Complementos opcionales |

---

## 📌 Prioridades inmediatas
1. Refresh Token
2. Activity Log
3. Tests de integración
4. Prometheus + logs estructurados

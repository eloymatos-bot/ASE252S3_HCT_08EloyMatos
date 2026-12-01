# Práctica de hackathon — backend

Spring Boot 3.5, Java 25 y SQL Server. Una sola entidad (`Task`) con CRUD, desactivación, restauración, importación CSV y reportes PDF/Excel. Sin seguridad, JWT, DTO ni Lombok. Es un ejemplo para aprender el recorrido; mañana se adapta al caso real.

## Ejecutar

1. En SQL Server ejecuta `sql/01_estructura.sql` y luego `sql/02_datos.sql`.
2. Define `DB_URL`, `DB_USER` y `DB_PASSWORD` para tu SQL Server. Nunca subas la contraseña al repositorio.
3. Ejecuta `mvn spring-boot:run`.
4. Abre http://localhost:8080/swagger-ui/index.html.

La API está en `/api/tasks`: GET, POST, PUT y PATCH para desactivar o restaurar. En Swagger también están `POST /api/tasks/import`, `GET /api/tasks/export/pdf` y `GET /api/tasks/export/excel`. Para importar, selecciona `examples/tasks.csv`, que tiene la cabecera `title,description` y diez filas. En esta práctica, cada campo CSV ocupa una sola columna y no contiene comas internas.

Los cuatro scripts de práctica para PBD están separados en `sql/pbd/`. Son plantillas en español para adaptar al caso de la hackathon; no son la estructura usada por esta API de ejemplo.

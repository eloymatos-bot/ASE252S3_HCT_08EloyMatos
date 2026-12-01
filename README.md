# ValExpress — backend

Spring Boot 3.5, Java 25, SQL Server y Swagger.

Los archivos para construir las tres imágenes Docker y desplegarlas con Compose están en [`deploy/`](deploy/README.md). Ejecuta sus comandos desde esa carpeta.

## Preparar la base de datos

Los scripts están en la rama [database](https://github.com/eloymatos-bot/Prueba_hackathon/tree/database/sql). Ejecuta `sqlhackathon.sql` en SQL Server y luego `INSERT.SQL` para crear 10 envíos. Ejecuta `JOINS.SQL` para ver la consulta y la vista entre envíos y eventos. Los códigos del CSV de ejemplo son diferentes de los 10 registros SQL.

## Iniciar

Copia `.env.example` como `.env` y cambia `DB_PASSWORD` por la contraseña `sa` de tu SQL Server. Ajusta `DB_URL` si usas otro puerto o nombre de base de datos. `.env` está ignorado por Git. Desde la raíz del backend ejecuta `mvn spring-boot:run` y abre http://localhost:8080/swagger-ui/index.html. La especificación JSON está en http://localhost:8080/v3/api-docs.

## Probar

Los endpoints están en `/api/shipping`. `GET` lista activos por fecha reciente; acepta filtros `code`, `recipient`, `document`, `department`, `province` o `district`. `POST` registra, `PUT /{id}` edita y `PATCH /{id}/deactivate` o `/restore` cambia el estado lógico.

`POST /api/shipping/import` importa `examples/shippings.csv` con 10 envíos. `GET /api/shipping/export/pdf` y `/excel` descargan reportes. El CSV de ejemplo es sencillo: no admite comas dentro de un campo.

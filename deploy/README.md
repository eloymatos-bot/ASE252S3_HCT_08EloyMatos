# Despliegue de ValExpress

Esta carpeta reúne los Dockerfile de SQL Server, Spring Boot y Angular, y un solo `compose.yaml`. Está pensada para una instancia EC2 Linux **x86_64**. El navegador accede a Nginx por el puerto 80; Nginx envía `/api` al backend. SQL Server y el backend solo publican puertos en `127.0.0.1` del servidor. Los datos SQL se guardan en el volumen `sql_data`.

## Construir y publicar las imágenes

En PowerShell, desde esta carpeta:

```powershell
Copy-Item .env.example .env
# Edita .env: SA_PASSWORD es la contraseña de SQL Server; cambia IMAGE_TAG en cada publicación.
.\prepare-sources.ps1
docker compose --env-file .env config --quiet
docker compose --env-file .env build db backend frontend
docker login -u eloymatos
docker compose --env-file .env push db backend frontend
```

En Linux, usa `cp .env.example .env`, `bash prepare-sources.sh` y los mismos comandos `docker compose`. No subas `.env` a Git ni incluyas la contraseña en una imagen.

Se publicarán `eloymatos/valexpress-db:1.0`, `eloymatos/valexpress-backend:1.0` y `eloymatos/valexpress-frontend:1.0` si `IMAGE_TAG=1.0`. La imagen de base de datos se construye sobre tu imagen `eloymatos/sql-server:2022`. `SEED_DEMO_DATA=true` agrega los diez registros de ejemplo únicamente al crear una base nueva; por defecto queda vacía.

## Levantar en EC2

Copia esta carpeta a la instancia (no hace falta copiar `sources/` cuando ya publicaste las imágenes). En la instancia, desde esta carpeta:

```bash
cp .env.example .env
# Edita .env: misma SA_PASSWORD deseada, DOCKERHUB_USER e IMAGE_TAG publicados.
docker compose --env-file .env pull db backend frontend
docker compose --env-file .env up -d --no-build
docker compose --env-file .env ps
docker compose --env-file .env logs -f db-init backend
```

Abre `http://IP_PUBLICA_EC2/`. El grupo de seguridad de EC2 debe permitir el puerto 80 para la web. Para HTTPS en producción, configura un dominio y un Application Load Balancer con certificado; después dirige el tráfico al puerto 80 de la instancia. El puerto SQL del host es `127.0.0.1:14333` y el backend `127.0.0.1:8080`, por lo que no requieren acceso público.

En una actualización cambia `IMAGE_TAG`, publica las tres imágenes de nuevo y en EC2 ejecuta `docker compose --env-file .env pull` seguido de `docker compose --env-file .env up -d --no-build`. Conserva el volumen `sql_data`; no ejecutes `docker compose down -v` si quieres mantener la base de datos. Realiza copias de seguridad del volumen o de SQL Server antes de actualizar.

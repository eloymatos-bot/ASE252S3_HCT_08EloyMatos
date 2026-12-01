# Despliegue en tres EC2

Las tres instancias están en `us-east-1` y usan Amazon Linux 2023 y Docker.

| Servicio | Instancia | IP privada | Puerto |
| --- | --- | --- | --- |
| SQL Server | `hackathon-database` | `172.31.39.134` | `1433` |
| API | `hackathon-backend` | `172.31.25.113` | `8080` |
| Web | `hackathon-frontend` | `172.31.17.244` | `80` |

Los grupos de seguridad permiten `80` desde Internet, `8080` solo desde el grupo del frontend y `1433` solo desde el grupo del backend. No abras `1433` a Internet.

En cada instancia, el proyecto está en `/home/ec2-user/deploy`. Las imágenes se construyeron allí con los Dockerfile de esta carpeta. La base usa el volumen Docker `hackathon_sql_data`. Las credenciales están en `db.env` y `backend.env` en sus instancias respectivas; no deben incluirse en Git.

Para comprobar los servicios:

```bash
sudo docker ps
sudo docker logs --tail 50 hackathon-db
sudo docker logs --tail 50 hackathon-backend
sudo docker logs --tail 50 hackathon-frontend
```

La web está disponible por HTTP en la IP pública de `hackathon-frontend`. El frontend envía `/api/` a la IP privada del backend mediante `frontend/nginx-aws.conf`. El backend usa `DB_URL` con la IP privada de la base.

Para reconstruir una imagen después de actualizar las fuentes en la instancia:

```bash
cd ~/deploy
sudo docker build -f backend/Dockerfile -t hackathon-backend:aws .
sudo docker rm -f hackathon-backend
sudo docker run -d --name hackathon-backend --restart unless-stopped --env-file ~/deploy/backend.env -p 8080:8080 hackathon-backend:aws
```

Ejecuta esas tres últimas líneas solo en la EC2 de backend. Para frontend, usa `frontend/Dockerfile.aws`, imagen y contenedor `hackathon-frontend`, puerto `80:80`, sin archivo de entorno. Para base de datos, usa `database/Dockerfile.aws`, imagen y contenedor `hackathon-db`, `--env-file ~/deploy/db.env`, puerto `1433:1433` y `-v hackathon_sql_data:/var/opt/mssql`. No elimines el volumen si quieres conservar los datos.

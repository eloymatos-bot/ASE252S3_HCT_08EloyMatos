# ValExpress — frontend

Interfaz Angular para gestionar envíos. Permite registrar, listar, buscar, editar, desactivar y restaurar envíos, además de descargar reportes PDF y Excel.

## Ejecutar

1. Inicia el backend de ValExpress en `http://localhost:8080`.
2. En esta carpeta ejecuta `npm ci` y `npm start`.
3. Abre `http://localhost:4200`.

El archivo `proxy.conf.json` dirige las solicitudes `/api` al backend. La fecha de registro y el estado activo los asigna el backend.

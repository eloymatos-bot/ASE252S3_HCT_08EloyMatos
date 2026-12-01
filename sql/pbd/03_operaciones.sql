USE PracticaHackathon;
GO

-- Registrar.
INSERT INTO dbo.Tarea (codigo, nombre, descripcion, prioridad, horas_estimadas, fecha_limite)
VALUES ('T011', N'Tarea de prueba', N'Pendiente', 2, 1.50, '2026-12-11');
DECLARE @id INT = SCOPE_IDENTITY();
INSERT INTO dbo.MovimientoTarea (tarea_id, tipo) VALUES (@id, N'REGISTRO');

-- Listar.
SELECT tarea_id, codigo, nombre, descripcion, prioridad, horas_estimadas, fecha_limite, activo
FROM dbo.Tarea
WHERE tarea_id = @id;

-- Modificar.
UPDATE dbo.Tarea SET descripcion = N'En proceso', prioridad = 3 WHERE tarea_id = @id;
INSERT INTO dbo.MovimientoTarea (tarea_id, tipo) VALUES (@id, N'EDICION');
SELECT tarea_id, codigo, nombre, descripcion, prioridad, horas_estimadas, fecha_limite, activo FROM dbo.Tarea WHERE tarea_id = @id;

-- Eliminación lógica: cambiar estado, sin usar DELETE.
UPDATE dbo.Tarea SET activo = 0 WHERE tarea_id = @id;
INSERT INTO dbo.MovimientoTarea (tarea_id, tipo) VALUES (@id, N'BAJA');
SELECT tarea_id, codigo, nombre, descripcion, prioridad, horas_estimadas, fecha_limite, activo FROM dbo.Tarea WHERE tarea_id = @id;
GO

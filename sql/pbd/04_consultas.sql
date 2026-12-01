USE PracticaHackathon;
GO

-- JOIN entre la tabla maestra y la transaccional.
SELECT t.codigo, t.nombre, m.tipo, m.fecha
FROM dbo.Tarea AS t
INNER JOIN dbo.MovimientoTarea AS m ON m.tarea_id = t.tarea_id
ORDER BY t.codigo, m.fecha;
GO

-- Vista opcional de la misma consulta.
CREATE VIEW dbo.VistaMovimientos AS
SELECT t.codigo, t.nombre, m.tipo, m.fecha
FROM dbo.Tarea AS t
INNER JOIN dbo.MovimientoTarea AS m ON m.tarea_id = t.tarea_id;
GO

SELECT codigo, nombre, tipo, fecha FROM dbo.VistaMovimientos;
GO

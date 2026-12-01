USE PracticaHackathon;
GO

-- Mínimo diez registros en la tabla maestra.
INSERT INTO dbo.Tarea (codigo, nombre, descripcion, prioridad, horas_estimadas, fecha_limite) VALUES
('T001', N'Tarea 1', N'Ejemplo 1', 1, 1.50, '2026-12-01'),
('T002', N'Tarea 2', N'Ejemplo 2', 2, 2.00, '2026-12-02'),
('T003', N'Tarea 3', N'Ejemplo 3', 3, 0.50, '2026-12-03'),
('T004', N'Tarea 4', N'Ejemplo 4', 4, 3.00, '2026-12-04'),
('T005', N'Tarea 5', N'Ejemplo 5', 5, 1.25, '2026-12-05'),
('T006', N'Tarea 6', N'Ejemplo 6', 1, 2.50, '2026-12-06'),
('T007', N'Tarea 7', N'Ejemplo 7', 2, 4.00, '2026-12-07'),
('T008', N'Tarea 8', N'Ejemplo 8', 3, 0.75, '2026-12-08'),
('T009', N'Tarea 9', N'Ejemplo 9', 4, 1.00, '2026-12-09'),
('T010', N'Tarea 10', N'Ejemplo 10', 5, 3.50, '2026-12-10');

-- Registros vinculados para poder consultar ambas tablas.
INSERT INTO dbo.MovimientoTarea (tarea_id, tipo)
SELECT tarea_id, N'REGISTRO'
FROM dbo.Tarea
WHERE codigo IN ('T001', 'T002', 'T003');

SELECT COUNT(*) AS total_tareas FROM dbo.Tarea;
GO

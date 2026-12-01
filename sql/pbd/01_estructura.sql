-- Ejecutar una vez en SQL Server. Cambiar los nombres según el caso del examen.
CREATE DATABASE PracticaHackathon;
GO
USE PracticaHackathon;
GO

-- Tabla maestra.
CREATE TABLE dbo.Tarea (
    tarea_id INT IDENTITY(1,1) PRIMARY KEY,
    codigo VARCHAR(10) NOT NULL UNIQUE,
    nombre NVARCHAR(100) NOT NULL,
    descripcion NVARCHAR(200) NULL,
    prioridad TINYINT NOT NULL DEFAULT 1,
    horas_estimadas DECIMAL(5,2) NOT NULL DEFAULT 0,
    fecha_limite DATE NULL,
    activo BIT NOT NULL DEFAULT 1,
    CONSTRAINT CK_Tarea_codigo CHECK (LEN(LTRIM(RTRIM(codigo))) > 0),
    CONSTRAINT CK_Tarea_nombre CHECK (LEN(LTRIM(RTRIM(nombre))) > 0),
    CONSTRAINT CK_Tarea_prioridad CHECK (prioridad BETWEEN 1 AND 5),
    CONSTRAINT CK_Tarea_horas CHECK (horas_estimadas >= 0)
);
GO

-- Tabla transaccional: registra movimientos de una tarea.
CREATE TABLE dbo.MovimientoTarea (
    movimiento_id INT IDENTITY(1,1) PRIMARY KEY,
    tarea_id INT NOT NULL,
    tipo NVARCHAR(12) NOT NULL,
    observacion NVARCHAR(200) NULL,
    fecha DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT FK_MovimientoTarea_Tarea FOREIGN KEY (tarea_id) REFERENCES dbo.Tarea(tarea_id),
    CONSTRAINT CK_MovimientoTarea_tipo CHECK (tipo IN (N'REGISTRO', N'EDICION', N'BAJA'))
);
GO

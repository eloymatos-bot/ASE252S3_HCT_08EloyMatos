-- Ejecutar una sola vez en una instalación nueva de SQL Server.
CREATE DATABASE HackathonPractice;
GO
USE HackathonPractice;
GO

-- Tabla maestra: envíos.
CREATE TABLE dbo.Shipping (
    Shipping_id INT IDENTITY(1,1) PRIMARY KEY,
    trackingCode VARCHAR(20) NOT NULL UNIQUE,
    senderName NVARCHAR(100) NOT NULL,
    recipientName NVARCHAR(100) NOT NULL,
    recipientDoc VARCHAR(20) NOT NULL,
    contactNumber VARCHAR(20) NOT NULL,
    packageWeight DECIMAL(10,2) NOT NULL,
    serviceType NVARCHAR(100) NOT NULL,
    department NVARCHAR(100) NOT NULL,
    province NVARCHAR(100) NOT NULL,
    district NVARCHAR(100) NOT NULL,
    deliveryAddress NVARCHAR(100) NOT NULL,
    shipmentStatus NVARCHAR(20) NOT NULL,
    registrationDate DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    active BIT NOT NULL DEFAULT 1,
    CONSTRAINT CK_Shipping_tracking CHECK (LEN(LTRIM(RTRIM(trackingCode))) > 0),
    CONSTRAINT CK_Shipping_weight CHECK (packageWeight > 0),
    CONSTRAINT CK_Shipping_status CHECK (shipmentStatus IN (N'PENDIENTE', N'EN_TRANSITO', N'ENTREGADO', N'CANCELADO'))
);
GO

-- Tabla transaccional para registrar cambios de estado.
CREATE TABLE dbo.ShippingEvent (
    event_id INT IDENTITY(1,1) PRIMARY KEY,
    shipping_id INT NOT NULL,
    eventStatus NVARCHAR(20) NOT NULL,
    eventDate DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT FK_ShippingEvent_Shipping FOREIGN KEY (shipping_id) REFERENCES dbo.Shipping(Shipping_id),
    CONSTRAINT CK_ShippingEvent_status CHECK (eventStatus IN (N'PENDIENTE', N'EN_TRANSITO', N'ENTREGADO', N'CANCELADO'))
);
GO

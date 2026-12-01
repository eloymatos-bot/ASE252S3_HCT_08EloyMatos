-- Ejecutar una vez en SQL Server. Cambiar los nombres según el caso del examen.
CREATE DATABASE HackathonPractice;
GO
USE HackathonPractice;
GO

-- tabla producto maestra
-- Tabla maestra.
CREATE TABLE dbo.Product (
    product_id INT IDENTITY(1,1) PRIMARY KEY,
    code VARCHAR(10) NOT NULL UNIQUE,
    name NVARCHAR(100) NOT NULL,
    description NVARCHAR(200) NULL,
    active BIT NOT NULL DEFAULT 1,
    CONSTRAINT CK_Product_code CHECK (LEN(LTRIM(RTRIM(code))) > 0),
    CONSTRAINT CK_Product_name CHECK (LEN(LTRIM(RTRIM(name))) > 0)
);

-- Tabla transaccional
CREATE TABLE dbo.Shipping (
    Shipping_id INT IDENTITY(1,1) PRIMARY KEY,
    product_id INT NOT NULL,
    trackingCode INT NOT NULL UNIQUE,
    senderName NVARCHAR(100) NOT NULL,
    recipientName NVARCHAR(100) NULL,
    recipientDoc INT NOT NULL UNIQUE,
    contactNumber INT NOT NULL,
    packageWeight INT NOT NULL,
    serviceType NVARCHAR(200) NULL,
    ubiEntrega NVARCHAR(200) NULL,
    deliveryAddress NVARCHAR(100) NULL,
    shipmentStatus NVARCHAR(100) NULL,
    registrationDate DATETIME2 NULL,
    registrationStatus NVARCHAR(100) NULL,
    active BIT NOT NULL DEFAULT 1,
    CONSTRAINT FK_Product_shipments FOREIGN KEY (product_id) REFERENCES dbo.Product(product_id),
    CONSTRAINT CK_Shipment_code CHECK (LEN(LTRIM(RTRIM(trackingCode))) > 0),
    CONSTRAINT CK_Sender_name CHECK (LEN(LTRIM(RTRIM(senderName))) > 0),
    CONSTRAINT CK_Recipient_name CHECK (LEN(LTRIM(RTRIM(recipientName))) > 0)
);
GO
USE HackathonPractice;
GO

-- Diez envíos en la tabla maestra.
INSERT INTO dbo.Shipping
(trackingCode, senderName, recipientName, recipientDoc, contactNumber, packageWeight, serviceType,
 department, province, district, deliveryAddress, shipmentStatus)
VALUES
('VE0011', N'Ana Perez', N'Luis Rojas', '70123451', '987654321', 1.50, N'ESTANDAR', N'Lima', N'Lima', N'Miraflores', N'Av Larco 100', N'PENDIENTE'),
('VE0012', N'Juan Soto', N'Maria Diaz', '70123452', '987654322', 2.25, N'EXPRES', N'Lima', N'Lima', N'Surco', N'Av Primavera 200', N'EN_TRANSITO'),
('VE0013', N'Rosa Vega', N'Pedro Leon', '70123453', '987654323', 0.75, N'ESTANDAR', N'Lima', N'Lima', N'San Isidro', N'Av Javier Prado 300', N'PENDIENTE'),
('VE0014', N'Carlos Ruiz', N'Elena Paz', '70123454', '987654324', 3.00, N'EXPRES', N'Arequipa', N'Arequipa', N'Cayma', N'Av Ejercito 400', N'ENTREGADO'),
('VE0015', N'Lucia Mora', N'Raul Gil', '70123455', '987654325', 1.20, N'ESTANDAR', N'Arequipa', N'Arequipa', N'Cerro Colorado', N'Calle Lima 500', N'PENDIENTE'),
('VE0016', N'Diego Luna', N'Sofia Cruz', '70123456', '987654326', 4.10, N'EXPRES', N'Cusco', N'Cusco', N'San Sebastian', N'Av Cultura 600', N'EN_TRANSITO'),
('VE0017', N'Julia Rey', N'Oscar Cano', '70123457', '987654327', 2.00, N'ESTANDAR', N'Cusco', N'Cusco', N'Wanchaq', N'Av Sol 700', N'CANCELADO'),
('VE0018', N'Marco Paz', N'Nora Vera', '70123458', '987654328', 0.90, N'EXPRES', N'La Libertad', N'Trujillo', N'Victor Larco', N'Av Fatima 800', N'PENDIENTE'),
('VE0019', N'Ines Sol', N'David Rios', '70123459', '987654329', 5.25, N'ESTANDAR', N'Piura', N'Piura', N'Castilla', N'Av Grau 900', N'ENTREGADO'),
('VE0020', N'Jose Lima', N'Clara Torres', '70123460', '987654330', 1.75, N'EXPRES', N'Lambayeque', N'Chiclayo', N'Pimentel', N'Av Mar 1000', N'PENDIENTE');
GO

INSERT INTO dbo.ShippingEvent (shipping_id, eventStatus)
SELECT Shipping_id, shipmentStatus FROM dbo.Shipping;
GO

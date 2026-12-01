USE HackathonPractice;
GO

-- Consultar el envío y su historial.
SELECT s.trackingCode, s.recipientName, e.eventStatus, e.eventDate
FROM dbo.Shipping AS s
INNER JOIN dbo.ShippingEvent AS e ON e.shipping_id = s.Shipping_id
ORDER BY e.eventDate DESC;
GO

CREATE VIEW dbo.ViewShippingHistory AS
SELECT s.trackingCode, s.recipientName, e.eventStatus, e.eventDate
FROM dbo.Shipping AS s
INNER JOIN dbo.ShippingEvent AS e ON e.shipping_id = s.Shipping_id;
GO

SELECT * FROM dbo.ViewShippingHistory;
GO

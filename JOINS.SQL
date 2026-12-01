-- JOIN entre la tabla maestra y la transaccional.
SELECT t.code, t.name
FROM dbo.Product AS t
INNER JOIN dbo.Shipping AS m ON m.product_id = t.product_id
ORDER BY t.code, m.registrationDate;
GO

-- Vista opcional de la misma consulta.
CREATE VIEW dbo.ViewTransactions AS
SELECT t.code, t.name, m.registrationDate
FROM dbo.Product AS t
INNER JOIN dbo.Shipping AS m ON m.product_id = t.product_id;
GO

SELECT * FROM dbo.ViewTransactions;
GO

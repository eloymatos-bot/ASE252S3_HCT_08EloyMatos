IF DB_ID('hackathon_practice') IS NULL CREATE DATABASE hackathon_practice;
GO
USE hackathon_practice;
GO
CREATE TABLE Task (
    id INT IDENTITY(1,1) PRIMARY KEY,
    title NVARCHAR(120) NOT NULL,
    description NVARCHAR(300) NULL,
    active BIT NOT NULL DEFAULT 1
);
GO

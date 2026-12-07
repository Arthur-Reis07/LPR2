-- Banco e tabela do Cadastro de Aluno de Academia
-- SQL Server / SQL Server Express. Seguro para executar novamente: não apaga dados.
IF DB_ID(N'academia') IS NULL
    CREATE DATABASE academia;
GO

USE academia;
GO

IF OBJECT_ID(N'dbo.tbalunos', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.tbalunos (
        id INT IDENTITY(1,1) PRIMARY KEY,
        nome VARCHAR(150) NOT NULL,
        idade INT NOT NULL,
        peso FLOAT NOT NULL,
        altura FLOAT NOT NULL,
        objetivo VARCHAR(200) NOT NULL
    );
END
GO

SELECT * FROM dbo.tbalunos;
GO

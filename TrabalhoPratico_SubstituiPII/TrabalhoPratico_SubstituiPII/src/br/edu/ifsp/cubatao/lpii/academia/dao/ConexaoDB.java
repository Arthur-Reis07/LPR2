package br.edu.ifsp.cubatao.lpii.academia.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Conexão JDBC com SQL Server Express usando autenticação integrada do Windows. */
public class ConexaoDB {

    private static final String DRIVER = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    private static final String URL =
            "jdbc:sqlserver://127.0.0.1:1433;databaseName=academia;encrypt=true;trustServerCertificate=true;integratedSecurity=true;";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "Driver JDBC não encontrado. Adicione mssql-jdbc-*.jar ao classpath.", e);
        }
        return DriverManager.getConnection(URL);
    }
}

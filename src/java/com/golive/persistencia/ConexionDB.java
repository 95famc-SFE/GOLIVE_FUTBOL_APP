package com.golive.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/sistema_torneos";
    private static final String USER = "root";
    private static final String PASS = "Nacileon.10"; 

    public static Connection obtenerConexion() {
        try {
            // En proyectos Web es vital cargar el Driver manualmente
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
            return null;
        }
    }
}
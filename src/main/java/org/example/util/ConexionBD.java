package org.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de utilidad para gestionar la conexión con la base de datos MySQL.
 * Implementa el patrón Singleton para asegurar una única conexión.
 */
public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/gestion_cursos";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "";
    private static ConexionBD instancia;
    private Connection conexion;

    /**
     * Constructor privado para implementar el patrón Singleton.
     */
    private ConexionBD() {
        try {
            // Cargar el driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Error al cargar el driver de MySQL: " + e.getMessage());
        }
    }

    /**
     * Obtiene la instancia única de ConexionBD (Singleton).
     *
     * @return instancia de ConexionBD
     */
    public static ConexionBD getInstancia() {
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    /**
     * Obtiene una conexión a la base de datos.
     * Si la conexión está cerrada o es null, crea una nueva.
     *
     * @return Connection objeto de conexión a la base de datos
     * @throws SQLException si ocurre un error al conectar
     */
    public Connection getConexion() throws SQLException {
        if (conexion == null || conexion.isClosed()) {
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("Conexión establecida con la base de datos.");
        }
        return conexion;
    }

    /**
     * Cierra la conexión con la base de datos.
     */
    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("Conexión cerrada.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}


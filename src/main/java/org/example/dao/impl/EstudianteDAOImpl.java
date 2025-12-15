package org.example.dao.impl;

import org.example.dao.EstudianteDAO;
import org.example.modelo.Estudiante;
import org.example.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de EstudianteDAO usando JDBC.
 * Proporciona operaciones CRUD para la entidad Estudiante.
 */
public class EstudianteDAOImpl implements EstudianteDAO {
    private Connection conexion;

    public EstudianteDAOImpl() {
        try {
            this.conexion = ConexionBD.getInstancia().getConexion();
        } catch (SQLException e) {
            System.err.println("Error al obtener conexión: " + e.getMessage());
        }
    }

    @Override
    public int insertar(Estudiante estudiante) {
        String sql = "INSERT INTO estudiantes (nombre) VALUES (?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, estudiante.getNombre());
            int filasAfectadas = ps.executeUpdate();
            
            if (filasAfectadas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        int idGenerado = rs.getInt(1);
                        estudiante.setId(idGenerado);
                        System.out.println("Estudiante insertado con ID: " + idGenerado);
                        return idGenerado;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al insertar estudiante: " + e.getMessage());
            e.printStackTrace();
        }
        return -1;
    }

    @Override
    public Estudiante obtenerPorId(int id) {
        String sql = "SELECT * FROM estudiantes WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Estudiante estudiante = new Estudiante();
                    estudiante.setId(rs.getInt("id"));
                    estudiante.setNombre(rs.getString("nombre"));
                    return estudiante;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener estudiante por ID: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Estudiante> obtenerTodos() {
        List<Estudiante> estudiantes = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes";
        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Estudiante estudiante = new Estudiante();
                estudiante.setId(rs.getInt("id"));
                estudiante.setNombre(rs.getString("nombre"));
                estudiantes.add(estudiante);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener todos los estudiantes: " + e.getMessage());
            e.printStackTrace();
        }
        return estudiantes;
    }

    @Override
    public boolean actualizar(Estudiante estudiante) {
        String sql = "UPDATE estudiantes SET nombre = ? WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, estudiante.getNombre());
            ps.setInt(2, estudiante.getId());
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar estudiante: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        // Primero eliminar las relaciones en la tabla intermedia
        String sqlEliminarRelaciones = "DELETE FROM curso_estudiante WHERE estudiante_id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sqlEliminarRelaciones)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar relaciones del estudiante: " + e.getMessage());
        }
        
        // Luego eliminar el estudiante
        String sql = "DELETE FROM estudiantes WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar estudiante: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
}


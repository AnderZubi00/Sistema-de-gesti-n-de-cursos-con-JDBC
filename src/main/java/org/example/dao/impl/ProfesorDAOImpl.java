package org.example.dao.impl;

import org.example.dao.ProfesorDAO;
import org.example.modelo.Curso;
import org.example.modelo.Profesor;
import org.example.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de ProfesorDAO usando JDBC.
 * Proporciona operaciones CRUD para la entidad Profesor.
 */
public class ProfesorDAOImpl implements ProfesorDAO {
    private Connection conexion;

    public ProfesorDAOImpl() {
        try {
            this.conexion = ConexionBD.getInstancia().getConexion();
        } catch (SQLException e) {
            System.err.println("Error al obtener conexión: " + e.getMessage());
        }
    }

    @Override
    public int insertar(Profesor profesor) {
        String sql = "INSERT INTO profesores (nombre) VALUES (?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, profesor.getNombre());
            int filasAfectadas = ps.executeUpdate();
            
            if (filasAfectadas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        int idGenerado = rs.getInt(1);
                        profesor.setId(idGenerado);
                        System.out.println("Profesor insertado con ID: " + idGenerado);
                        return idGenerado;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al insertar profesor: " + e.getMessage());
            e.printStackTrace();
        }
        return -1;
    }

    @Override
    public Profesor obtenerPorId(int id) {
        String sql = "SELECT * FROM profesores WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Profesor profesor = new Profesor();
                    profesor.setId(rs.getInt("id"));
                    profesor.setNombre(rs.getString("nombre"));
                    return profesor;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener profesor por ID: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Profesor> obtenerTodos() {
        List<Profesor> profesores = new ArrayList<>();
        String sql = "SELECT * FROM profesores";
        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Profesor profesor = new Profesor();
                profesor.setId(rs.getInt("id"));
                profesor.setNombre(rs.getString("nombre"));
                profesores.add(profesor);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener todos los profesores: " + e.getMessage());
            e.printStackTrace();
        }
        return profesores;
    }

    @Override
    public boolean actualizar(Profesor profesor) {
        String sql = "UPDATE profesores SET nombre = ? WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, profesor.getNombre());
            ps.setInt(2, profesor.getId());
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar profesor: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM profesores WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar profesor: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Curso> obtenerCursosPorProfesor(int profesorId) {
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT c.* FROM cursos c WHERE c.profesor_id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, profesorId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Curso curso = new Curso();
                    curso.setId(rs.getInt("id"));
                    curso.setNombre(rs.getString("nombre"));
                    // Cargar el profesor
                    Profesor profesor = obtenerPorId(profesorId);
                    curso.setProfesor(profesor);
                    cursos.add(curso);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener cursos por profesor: " + e.getMessage());
            e.printStackTrace();
        }
        return cursos;
    }
}


package org.example.dao.impl;

import org.example.dao.CursoDAO;
import org.example.modelo.Curso;
import org.example.modelo.Estudiante;
import org.example.modelo.Profesor;
import org.example.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de CursoDAO usando JDBC.
 * Proporciona operaciones CRUD para la entidad Curso.
 */
public class CursoDAOImpl implements CursoDAO {
    private Connection conexion;

    public CursoDAOImpl() {
        try {
            this.conexion = ConexionBD.getInstancia().getConexion();
        } catch (SQLException e) {
            System.err.println("Error al obtener conexión: " + e.getMessage());
        }
    }

    @Override
    public int insertar(Curso curso) {
        String sql = "INSERT INTO cursos (nombre, profesor_id) VALUES (?, ?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, curso.getNombre());
            if (curso.getProfesor() != null) {
                ps.setInt(2, curso.getProfesor().getId());
            } else {
                ps.setNull(2, Types.INTEGER);
            }
            int filasAfectadas = ps.executeUpdate();
            
            if (filasAfectadas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        int idGenerado = rs.getInt(1);
                        curso.setId(idGenerado);
                        System.out.println("Curso insertado con ID: " + idGenerado);
                        return idGenerado;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al insertar curso: " + e.getMessage());
            e.printStackTrace();
        }
        return -1;
    }

    @Override
    public Curso obtenerPorId(int id) {
        String sql = "SELECT c.*, p.id as profesor_id, p.nombre as profesor_nombre " +
                     "FROM cursos c LEFT JOIN profesores p ON c.profesor_id = p.id WHERE c.id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Curso curso = new Curso();
                    curso.setId(rs.getInt("id"));
                    curso.setNombre(rs.getString("nombre"));
                    
                    // Cargar el profesor si existe
                    if (rs.getInt("profesor_id") != 0) {
                        Profesor profesor = new Profesor();
                        profesor.setId(rs.getInt("profesor_id"));
                        profesor.setNombre(rs.getString("profesor_nombre"));
                        curso.setProfesor(profesor);
                    }
                    
                    return curso;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener curso por ID: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Curso> obtenerTodos() {
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT c.*, p.id as profesor_id, p.nombre as profesor_nombre " +
                     "FROM cursos c LEFT JOIN profesores p ON c.profesor_id = p.id";
        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Curso curso = new Curso();
                curso.setId(rs.getInt("id"));
                curso.setNombre(rs.getString("nombre"));
                
                // Cargar el profesor si existe
                if (rs.getInt("profesor_id") != 0) {
                    Profesor profesor = new Profesor();
                    profesor.setId(rs.getInt("profesor_id"));
                    profesor.setNombre(rs.getString("profesor_nombre"));
                    curso.setProfesor(profesor);
                }
                
                cursos.add(curso);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener todos los cursos: " + e.getMessage());
            e.printStackTrace();
        }
        return cursos;
    }

    @Override
    public boolean actualizar(Curso curso) {
        String sql = "UPDATE cursos SET nombre = ?, profesor_id = ? WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, curso.getNombre());
            if (curso.getProfesor() != null) {
                ps.setInt(2, curso.getProfesor().getId());
            } else {
                ps.setNull(2, Types.INTEGER);
            }
            ps.setInt(3, curso.getId());
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar curso: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        // Primero eliminar las relaciones en la tabla intermedia
        String sqlEliminarRelaciones = "DELETE FROM curso_estudiante WHERE curso_id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sqlEliminarRelaciones)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar relaciones del curso: " + e.getMessage());
        }
        
        // Luego eliminar el curso
        String sql = "DELETE FROM cursos WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar curso: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Estudiante> obtenerEstudiantesPorCurso(int cursoId) {
        List<Estudiante> estudiantes = new ArrayList<>();
        String sql = "SELECT e.* FROM estudiantes e " +
                     "INNER JOIN curso_estudiante ce ON e.id = ce.estudiante_id " +
                     "WHERE ce.curso_id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, cursoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Estudiante estudiante = new Estudiante();
                    estudiante.setId(rs.getInt("id"));
                    estudiante.setNombre(rs.getString("nombre"));
                    estudiantes.add(estudiante);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener estudiantes por curso: " + e.getMessage());
            e.printStackTrace();
        }
        return estudiantes;
    }

    @Override
    public boolean asignarEstudianteACurso(int cursoId, int estudianteId) {
        String sql = "INSERT INTO curso_estudiante (curso_id, estudiante_id) VALUES (?, ?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, cursoId);
            ps.setInt(2, estudianteId);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            // Si ya existe la relación, no es un error crítico
            if (e.getErrorCode() == 1062) { // Código de error para clave duplicada en MySQL
                System.out.println("El estudiante ya está inscrito en este curso.");
                return true;
            }
            System.err.println("Error al asignar estudiante al curso: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
}


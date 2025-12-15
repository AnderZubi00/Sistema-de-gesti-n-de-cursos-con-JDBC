package org.example.main;

import org.example.dao.CursoDAO;
import org.example.dao.EstudianteDAO;
import org.example.dao.ProfesorDAO;
import org.example.dao.impl.CursoDAOImpl;
import org.example.dao.impl.EstudianteDAOImpl;
import org.example.dao.impl.ProfesorDAOImpl;
import org.example.modelo.Curso;
import org.example.modelo.Estudiante;
import org.example.modelo.Profesor;

import java.util.List;

/**
 * Clase principal de la aplicación que demuestra el funcionamiento
 * del sistema de gestión de cursos con JDBC.
 */
public class MainApp {
    private ProfesorDAO profesorDAO;
    private CursoDAO cursoDAO;
    private EstudianteDAO estudianteDAO;

    public MainApp() {
        this.profesorDAO = new ProfesorDAOImpl();
        this.cursoDAO = new CursoDAOImpl();
        this.estudianteDAO = new EstudianteDAOImpl();
    }

    public static void main(String[] args) {
        MainApp app = new MainApp();
        
        System.out.println("=== SISTEMA DE GESTIÓN DE CURSOS ===\n");
        
        // 1. Insertar un profesor con dos cursos
        app.insertarProfesorConCursos();
        
        // 2. Insertar tres estudiantes y asignarlos a cursos
        app.insertarEstudiantesYAsignarACursos();
        
        // 3. Mostrar los cursos de un profesor
        app.mostrarCursosDeProfesor();
        
        // 4. Mostrar los estudiantes inscritos en un curso
        app.mostrarEstudiantesDeCurso();
        
        System.out.println("\n=== FIN DEL PROGRAMA ===");
    }

    /**
     * Inserta un profesor con dos cursos asociados.
     */
    private void insertarProfesorConCursos() {
        System.out.println("--- 1. Insertando profesor con dos cursos ---");
        
        // Crear y insertar profesor
        Profesor profesor = new Profesor("Dr. Juan Pérez");
        int profesorId = profesorDAO.insertar(profesor);
        
        if (profesorId > 0) {
            System.out.println("Profesor creado: " + profesor);
            
            // Crear y insertar dos cursos para este profesor
            Curso curso1 = new Curso("Programación Java", profesor);
            cursoDAO.insertar(curso1);
            
            Curso curso2 = new Curso("Bases de Datos", profesor);
            cursoDAO.insertar(curso2);
            
            System.out.println("Curso 1 creado: " + curso1);
            System.out.println("Curso 2 creado: " + curso2);
        } else {
            System.out.println("Error al insertar el profesor.");
        }
        
        System.out.println();
    }

    /**
     * Inserta tres estudiantes y los asigna a cursos.
     */
    private void insertarEstudiantesYAsignarACursos() {
        System.out.println("--- 2. Insertando estudiantes y asignándolos a cursos ---");
        
        // Crear e insertar tres estudiantes
        Estudiante estudiante1 = new Estudiante("María García");
        int estudiante1Id = estudianteDAO.insertar(estudiante1);
        
        Estudiante estudiante2 = new Estudiante("Carlos López");
        int estudiante2Id = estudianteDAO.insertar(estudiante2);
        
        Estudiante estudiante3 = new Estudiante("Ana Martínez");
        int estudiante3Id = estudianteDAO.insertar(estudiante3);
        
        System.out.println("Estudiantes creados:");
        System.out.println("  - " + estudiante1);
        System.out.println("  - " + estudiante2);
        System.out.println("  - " + estudiante3);
        
        // Obtener los cursos existentes (asumimos que son los primeros dos)
        List<Curso> cursos = cursoDAO.obtenerTodos();
        
        if (cursos.size() >= 2) {
            Curso curso1 = cursos.get(0);
            Curso curso2 = cursos.get(1);
            
            // Asignar estudiantes a cursos
            // Estudiante 1 y 2 al curso 1
            cursoDAO.asignarEstudianteACurso(curso1.getId(), estudiante1Id);
            cursoDAO.asignarEstudianteACurso(curso1.getId(), estudiante2Id);
            
            // Estudiante 2 y 3 al curso 2
            cursoDAO.asignarEstudianteACurso(curso2.getId(), estudiante2Id);
            cursoDAO.asignarEstudianteACurso(curso2.getId(), estudiante3Id);
            
            System.out.println("\nAsignaciones realizadas:");
            System.out.println("  - " + estudiante1.getNombre() + " -> " + curso1.getNombre());
            System.out.println("  - " + estudiante2.getNombre() + " -> " + curso1.getNombre() + " y " + curso2.getNombre());
            System.out.println("  - " + estudiante3.getNombre() + " -> " + curso2.getNombre());
        }
        
        System.out.println();
    }

    /**
     * Muestra los cursos de un profesor específico.
     */
    private void mostrarCursosDeProfesor() {
        System.out.println("--- 3. Mostrando cursos de un profesor ---");
        
        // Obtener el primer profesor
        List<Profesor> profesores = profesorDAO.obtenerTodos();
        
        if (!profesores.isEmpty()) {
            Profesor profesor = profesores.get(0);
            System.out.println("Profesor: " + profesor.getNombre());
            
            List<Curso> cursos = profesorDAO.obtenerCursosPorProfesor(profesor.getId());
            
            if (cursos.isEmpty()) {
                System.out.println("  No tiene cursos asignados.");
            } else {
                System.out.println("Cursos impartidos:");
                for (Curso curso : cursos) {
                    System.out.println("  - " + curso.getNombre() + " (ID: " + curso.getId() + ")");
                }
            }
        } else {
            System.out.println("No hay profesores en la base de datos.");
        }
        
        System.out.println();
    }

    /**
     * Muestra los estudiantes inscritos en un curso específico.
     */
    private void mostrarEstudiantesDeCurso() {
        System.out.println("--- 4. Mostrando estudiantes inscritos en un curso ---");
        
        // Obtener el primer curso
        List<Curso> cursos = cursoDAO.obtenerTodos();
        
        if (!cursos.isEmpty()) {
            Curso curso = cursos.get(0);
            System.out.println("Curso: " + curso.getNombre());
            
            List<Estudiante> estudiantes = cursoDAO.obtenerEstudiantesPorCurso(curso.getId());
            
            if (estudiantes.isEmpty()) {
                System.out.println("  No hay estudiantes inscritos.");
            } else {
                System.out.println("Estudiantes inscritos:");
                for (Estudiante estudiante : estudiantes) {
                    System.out.println("  - " + estudiante.getNombre() + " (ID: " + estudiante.getId() + ")");
                }
            }
        } else {
            System.out.println("No hay cursos en la base de datos.");
        }
        
        System.out.println();
    }
}


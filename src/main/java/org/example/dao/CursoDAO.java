package org.example.dao;

import org.example.modelo.Curso;
import java.util.List;

/**
 * Interfaz DAO para la entidad Curso.
 * Define las operaciones CRUD (Create, Read, Update, Delete).
 */
public interface CursoDAO {
    /**
     * Inserta un nuevo curso en la base de datos.
     *
     * @param curso el curso a insertar
     * @return el ID generado para el curso insertado, o -1 si falla
     */
    int insertar(Curso curso);

    /**
     * Obtiene un curso por su ID.
     *
     * @param id el ID del curso
     * @return el curso encontrado, o null si no existe
     */
    Curso obtenerPorId(int id);

    /**
     * Obtiene todos los cursos de la base de datos.
     *
     * @return lista de todos los cursos
     */
    List<Curso> obtenerTodos();

    /**
     * Actualiza un curso existente en la base de datos.
     *
     * @param curso el curso con los datos actualizados
     * @return true si la actualización fue exitosa, false en caso contrario
     */
    boolean actualizar(Curso curso);

    /**
     * Elimina un curso de la base de datos por su ID.
     *
     * @param id el ID del curso a eliminar
     * @return true si la eliminación fue exitosa, false en caso contrario
     */
    boolean eliminar(int id);

    /**
     * Obtiene todos los estudiantes inscritos en un curso específico.
     *
     * @param cursoId el ID del curso
     * @return lista de estudiantes del curso
     */
    List<org.example.modelo.Estudiante> obtenerEstudiantesPorCurso(int cursoId);

    /**
     * Asigna un estudiante a un curso (inscripción).
     *
     * @param cursoId el ID del curso
     * @param estudianteId el ID del estudiante
     * @return true si la asignación fue exitosa, false en caso contrario
     */
    boolean asignarEstudianteACurso(int cursoId, int estudianteId);
}


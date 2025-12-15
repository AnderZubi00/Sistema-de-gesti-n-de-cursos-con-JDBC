package org.example.dao;

import org.example.modelo.Profesor;
import java.util.List;

/**
 * Interfaz DAO para la entidad Profesor.
 * Define las operaciones CRUD (Create, Read, Update, Delete).
 */
public interface ProfesorDAO {
    /**
     * Inserta un nuevo profesor en la base de datos.
     *
     * @param profesor el profesor a insertar
     * @return el ID generado para el profesor insertado, o -1 si falla
     */
    int insertar(Profesor profesor);

    /**
     * Obtiene un profesor por su ID.
     *
     * @param id el ID del profesor
     * @return el profesor encontrado, o null si no existe
     */
    Profesor obtenerPorId(int id);

    /**
     * Obtiene todos los profesores de la base de datos.
     *
     * @return lista de todos los profesores
     */
    List<Profesor> obtenerTodos();

    /**
     * Actualiza un profesor existente en la base de datos.
     *
     * @param profesor el profesor con los datos actualizados
     * @return true si la actualización fue exitosa, false en caso contrario
     */
    boolean actualizar(Profesor profesor);

    /**
     * Elimina un profesor de la base de datos por su ID.
     *
     * @param id el ID del profesor a eliminar
     * @return true si la eliminación fue exitosa, false en caso contrario
     */
    boolean eliminar(int id);

    /**
     * Obtiene todos los cursos de un profesor específico.
     *
     * @param profesorId el ID del profesor
     * @return lista de cursos del profesor
     */
    List<org.example.modelo.Curso> obtenerCursosPorProfesor(int profesorId);
}


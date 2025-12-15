package org.example.dao;

import org.example.modelo.Estudiante;
import java.util.List;

/**
 * Interfaz DAO para la entidad Estudiante.
 * Define las operaciones CRUD (Create, Read, Update, Delete).
 */
public interface EstudianteDAO {
    /**
     * Inserta un nuevo estudiante en la base de datos.
     *
     * @param estudiante el estudiante a insertar
     * @return el ID generado para el estudiante insertado, o -1 si falla
     */
    int insertar(Estudiante estudiante);

    /**
     * Obtiene un estudiante por su ID.
     *
     * @param id el ID del estudiante
     * @return el estudiante encontrado, o null si no existe
     */
    Estudiante obtenerPorId(int id);

    /**
     * Obtiene todos los estudiantes de la base de datos.
     *
     * @return lista de todos los estudiantes
     */
    List<Estudiante> obtenerTodos();

    /**
     * Actualiza un estudiante existente en la base de datos.
     *
     * @param estudiante el estudiante con los datos actualizados
     * @return true si la actualización fue exitosa, false en caso contrario
     */
    boolean actualizar(Estudiante estudiante);

    /**
     * Elimina un estudiante de la base de datos por su ID.
     *
     * @param id el ID del estudiante a eliminar
     * @return true si la eliminación fue exitosa, false en caso contrario
     */
    boolean eliminar(int id);
}


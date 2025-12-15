package org.example.modelo;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa un Estudiante en el sistema.
 * Un estudiante puede estar inscrito en muchos cursos (relación muchos a muchos).
 */
@Getter
@Setter
@NoArgsConstructor
public class Estudiante {
    private int id;
    private String nombre;
    private List<Curso> cursos = new ArrayList<>();

    public Estudiante(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.cursos = new ArrayList<>();
    }

    public Estudiante(String nombre) {
        this.nombre = nombre;
        this.cursos = new ArrayList<>();
    }

    public void addCurso(Curso curso) {
        this.cursos.add(curso);
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", numeroCursos=" + cursos.size() +
                '}';
    }
}


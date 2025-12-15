package org.example.modelo;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa un Profesor en el sistema.
 * Un profesor puede impartir muchos cursos (relación uno a muchos).
 */
@Getter
@Setter
@NoArgsConstructor
public class Profesor {
    private int id;
    private String nombre;
    private List<Curso> cursos = new ArrayList<>();

    public Profesor(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.cursos = new ArrayList<>();
    }

    public Profesor(String nombre) {
        this.nombre = nombre;
        this.cursos = new ArrayList<>();
    }

    public void addCurso(Curso curso) {
        this.cursos.add(curso);
    }

    @Override
    public String toString() {
        return "Profesor{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", numeroCursos=" + cursos.size() +
                '}';
    }
}


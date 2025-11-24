package org.example.entities.independent.manytomany;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "estudiantes")
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE }, fetch = FetchType.LAZY)
    @JoinTable(name = "estudiante_curso", joinColumns = @JoinColumn(name = "estudiante_id"), inverseJoinColumns = @JoinColumn(name = "curso_id"))
    private Set<Curso> cursos = new HashSet<>();

    // Constructor vacío requerido por JPA
    public Estudiante() {
    }

    // Constructor útil
    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    // Métodos para gestionar la relación bidireccional
    public void enrollInCurso(Curso curso) {
        Objects.requireNonNull(curso, "Curso cannot be null");
        cursos.add(curso);
        curso.getEstudiantes().add(this);
    }

    public void withdrawFromCurso(Curso curso) {
        Objects.requireNonNull(curso, "Curso cannot be null");
        cursos.remove(curso);
        curso.getEstudiantes().remove(this);
    }

    // Getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Set<Curso> getCursos() {
        return cursos;
    }

    public void setCursos(Set<Curso> cursos) {
        this.cursos = cursos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Estudiante))
            return false;
        Estudiante estudiante = (Estudiante) o;
        return Objects.equals(id, estudiante.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
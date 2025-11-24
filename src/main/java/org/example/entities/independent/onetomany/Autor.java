package org.example.entities.independent.onetomany;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "autores")
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @OneToMany(mappedBy = "autor", cascade = { CascadeType.PERSIST, CascadeType.MERGE }, fetch = FetchType.LAZY)
    private List<Libro> libros = new ArrayList<>();

    // Constructor vacío requerido por JPA
    public Autor() {
    }

    // Constructor útil
    public Autor(String nombre) {
        this.nombre = nombre;
    }

    // Métodos para gestionar la relación bidireccional
    public void addLibro(Libro libro) {
        Objects.requireNonNull(libro, "Libro cannot be null");
        if (libro.getAutor() != this) {
            libro.setAutor(this);
        }
        libros.add(libro);
    }

    public void removeLibro(Libro libro) {
        Objects.requireNonNull(libro, "Libro cannot be null");
        libros.remove(libro);
        libro.setAutor(null);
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

    public List<Libro> getLibros() {
        return libros;
    }

    public void setLibros(List<Libro> libros) {
        this.libros = libros;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Autor))
            return false;
        Autor autor = (Autor) o;
        return Objects.equals(id, autor.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
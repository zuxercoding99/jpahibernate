package org.example.entities.dependent.manytoone;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "posts")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Comentario> comentarios = new ArrayList<>();

    // Constructor vacío requerido por JPA
    public Post() {
    }

    // Constructor útil
    public Post(String titulo) {
        this.titulo = titulo;
    }

    // Métodos para gestionar la relación bidireccional
    public void addComentario(Comentario comentario) {
        Objects.requireNonNull(comentario, "Comentario cannot be null");
        if (comentario.getPost() != this) {
            comentario.setPost(this);
        }
        comentarios.add(comentario);
    }

    public void removeComentario(Comentario comentario) {
        Objects.requireNonNull(comentario, "Comentario cannot be null");
        comentarios.remove(comentario);
        comentario.setPost(null);
    }

    // Getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public List<Comentario> getComentarios() {
        return comentarios;
    }

    public void setComentarios(List<Comentario> comentarios) {
        this.comentarios = comentarios;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Post))
            return false;
        Post post = (Post) o;
        return Objects.equals(id, post.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

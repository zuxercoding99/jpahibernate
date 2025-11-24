package org.example.entities.dependent.onetoone;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "perfil_id", unique = true)
    private Perfil perfil;

    // Constructor vacío requerido por JPA
    public Usuario() {
    }

    // Constructor útil
    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    // Métodos para gestionar la relación bidireccional
    public void setPerfil(Perfil perfil) {
        if (this.perfil != null && this.perfil != perfil) {
            this.perfil.setUsuario(null); // Clear old Perfil's reference
        }

        this.perfil = perfil;

        if (perfil != null && perfil.getUsuario() != this) {
            perfil.setUsuario(this);
        }
    }

    public void removePerfil() {
        if (this.perfil != null) {
            this.perfil.setUsuario(null);
            this.perfil = null;
        }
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

    public Perfil getPerfil() {
        return perfil;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Usuario))
            return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(id, usuario.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
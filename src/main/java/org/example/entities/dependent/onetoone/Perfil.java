package org.example.entities.dependent.onetoone;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "perfiles")
public class Perfil {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String biografia;

    @OneToOne(mappedBy = "perfil", fetch = FetchType.EAGER)
    private Usuario usuario;

    // Constructor vacío requerido por JPA
    public Perfil() {
    }

    // Constructor útil
    public Perfil(String biografia) {
        this.biografia = biografia;
    }

    // Getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBiografia() {
        return biografia;
    }

    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Perfil))
            return false;
        Perfil perfil = (Perfil) o;
        return Objects.equals(id, perfil.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

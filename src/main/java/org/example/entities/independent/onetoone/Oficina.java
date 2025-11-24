package org.example.entities.independent.onetoone;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "oficinas")
public class Oficina {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String ubicacion;

    @OneToOne(mappedBy = "oficina", fetch = FetchType.LAZY)
    private Empleado empleado;

    // Constructor vacío requerido por JPA
    public Oficina() {
    }

    // Constructor útil
    public Oficina(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    // Getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Oficina))
            return false;
        Oficina oficina = (Oficina) o;
        return Objects.equals(id, oficina.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

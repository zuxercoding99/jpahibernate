package org.example.entities.independent.onetoone;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "empleados")
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @OneToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE }, fetch = FetchType.LAZY)
    @JoinColumn(name = "oficina_id", unique = true)
    private Oficina oficina;

    // Constructor vacío requerido por JPA
    public Empleado() {
    }

    // Constructor útil
    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    // Métodos para gestionar la relación
    public void setOficina(Oficina oficina) {
        if (this.oficina != null && this.oficina.getEmpleado() == this) {
            this.oficina.setEmpleado(null);
        }
        this.oficina = oficina;
        if (oficina != null && oficina.getEmpleado() != this) {
            oficina.setEmpleado(this);
        }
    }

    public void removeOficina() {
        if (this.oficina != null) {
            this.oficina.setEmpleado(null);
            this.oficina = null;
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

    public Oficina getOficina() {
        return oficina;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Empleado))
            return false;
        Empleado empleado = (Empleado) o;
        return Objects.equals(id, empleado.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
package org.example.entities.dependent.onetomany;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "facturas")
public class Factura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String numero;

    @OneToMany(mappedBy = "factura", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<LineaFactura> lineas = new ArrayList<>();

    // Constructor vacío requerido por JPA
    public Factura() {
    }

    // Constructor útil
    public Factura(String numero) {
        this.numero = numero;
    }

    // Métodos para gestionar la relación bidireccional
    public void addLinea(LineaFactura linea) {
        Objects.requireNonNull(linea, "LineaFactura cannot be null");
        if (linea.getFactura() != this) {
            linea.setFactura(this);
        }
        lineas.add(linea);
    }

    public void removeLinea(LineaFactura linea) {
        Objects.requireNonNull(linea, "LineaFactura cannot be null");
        lineas.remove(linea);
        linea.setFactura(null);
    }

    // Getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public List<LineaFactura> getLineas() {
        return lineas;
    }

    public void setLineas(List<LineaFactura> lineas) {
        this.lineas = lineas;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Factura))
            return false;
        Factura factura = (Factura) o;
        return Objects.equals(id, factura.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
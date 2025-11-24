package org.example.entities.dependent.onetomany;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceException;

public class FacturaDao {
    private final EntityManagerFactory emf;

    public FacturaDao() {
        emf = Persistence.createEntityManagerFactory("my-persistence-unit");
    }

    public void saveFactura(Factura factura) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            if (factura.getId() == null) {
                em.persist(factura);
            } else {
                em.merge(factura);
            }
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error saving Factura: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public Factura findFactura(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Factura.class, id);
        } finally {
            em.close();
        }
    }

    public void addLineaToFactura(Long facturaId, LineaFactura linea) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Factura factura = em.find(Factura.class, facturaId);
            if (factura == null) {
                throw new IllegalArgumentException("Factura with ID " + facturaId + " not found");
            }
            factura.addLinea(linea);
            em.merge(factura);
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error adding linea: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public void deleteFactura(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Factura factura = em.find(Factura.class, id);
            if (factura != null) {
                em.remove(factura);
            }
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error deleting Factura: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
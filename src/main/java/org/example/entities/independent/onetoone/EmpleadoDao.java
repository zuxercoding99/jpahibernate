package org.example.entities.independent.onetoone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceException;

public class EmpleadoDao {
    private final EntityManagerFactory emf;

    public EmpleadoDao() {
        emf = Persistence.createEntityManagerFactory("my-persistence-unit");
    }

    public void saveEmpleado(Empleado empleado) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            if (empleado.getId() == null) {
                em.persist(empleado);
            } else {
                em.merge(empleado);
            }
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error saving Empleado: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public Empleado findEmpleado(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Empleado.class, id);
        } finally {
            em.close();
        }
    }

    public void assignOficinaToEmpleado(Long empleadoId, Long oficinaId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Empleado empleado = em.find(Empleado.class, empleadoId);
            Oficina oficina = em.find(Oficina.class, oficinaId);
            if (empleado == null) {
                throw new IllegalArgumentException("Empleado with ID " + empleadoId + " not found");
            }
            if (oficina == null) {
                throw new IllegalArgumentException("Oficina with ID " + oficinaId + " not found");
            }
            empleado.setOficina(oficina);
            em.merge(empleado);
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error assigning oficina: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public void deleteEmpleado(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Empleado empleado = em.find(Empleado.class, id);
            if (empleado != null) {
                empleado.removeOficina();
                em.remove(empleado);
            }
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error deleting Empleado: " + e.getMessage(), e);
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
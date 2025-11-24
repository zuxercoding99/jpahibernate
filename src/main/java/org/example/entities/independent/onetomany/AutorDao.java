package org.example.entities.independent.onetomany;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceException;

public class AutorDao {
    private final EntityManagerFactory emf;

    public AutorDao() {
        emf = Persistence.createEntityManagerFactory("my-persistence-unit");
    }

    public void saveAutor(Autor autor) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            if (autor.getId() == null) {
                em.persist(autor);
            } else {
                em.merge(autor);
            }
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error saving Autor: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public Autor findAutor(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Autor.class, id);
        } finally {
            em.close();
        }
    }

    public void addLibroToAutor(Long autorId, Long libroId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Autor autor = em.find(Autor.class, autorId);
            Libro libro = em.find(Libro.class, libroId);
            if (autor == null) {
                throw new IllegalArgumentException("Autor with ID " + autorId + " not found");
            }
            if (libro == null) {
                throw new IllegalArgumentException("Libro with ID " + libroId + " not found");
            }
            autor.addLibro(libro);
            em.merge(autor);
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error adding libro: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public void deleteAutor(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Autor autor = em.find(Autor.class, id);
            if (autor != null) {
                for (Libro libro : autor.getLibros()) {
                    autor.removeLibro(libro);
                }
                em.remove(autor);
            }
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error deleting Autor: " + e.getMessage(), e);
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

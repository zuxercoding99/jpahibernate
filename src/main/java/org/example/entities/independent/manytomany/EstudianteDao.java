package org.example.entities.independent.manytomany;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceException;

public class EstudianteDao {
    private final EntityManagerFactory emf;

    public EstudianteDao() {
        emf = Persistence.createEntityManagerFactory("my-persistence-unit");
    }

    public void saveEstudiante(Estudiante estudiante) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            if (estudiante.getId() == null) {
                em.persist(estudiante);
            } else {
                em.merge(estudiante);
            }
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error saving Estudiante: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public Estudiante findEstudiante(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Estudiante.class, id);
        } finally {
            em.close();
        }
    }

    public void enrollEstudianteInCurso(Long estudianteId, Long cursoId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Estudiante estudiante = em.find(Estudiante.class, estudianteId);
            Curso curso = em.find(Curso.class, cursoId);
            if (estudiante == null) {
                throw new IllegalArgumentException("Estudiante with ID " + estudianteId + " not found");
            }
            if (curso == null) {
                throw new IllegalArgumentException("Curso with ID " + cursoId + " not found");
            }
            estudiante.enrollInCurso(curso);
            em.merge(estudiante);
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error enrolling estudiante: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public void withdrawEstudianteFromCurso(Long estudianteId, Long cursoId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Estudiante estudiante = em.find(Estudiante.class, estudianteId);
            Curso curso = em.find(Curso.class, cursoId);
            if (estudiante == null) {
                throw new IllegalArgumentException("Estudiante with ID " + estudianteId + " not found");
            }
            if (curso == null) {
                throw new IllegalArgumentException("Curso with ID " + cursoId + " not found");
            }
            estudiante.withdrawFromCurso(curso);
            em.merge(estudiante);
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error withdrawing estudiante: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public void deleteEstudiante(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Estudiante estudiante = em.find(Estudiante.class, id);
            if (estudiante != null) {
                for (Curso curso : estudiante.getCursos()) {
                    estudiante.withdrawFromCurso(curso);
                }
                em.remove(estudiante);
            }
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error deleting Estudiante: " + e.getMessage(), e);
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
package org.example.entities.dependent.manytoone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceException;

public class PostDao {
    private final EntityManagerFactory emf;

    public PostDao() {
        emf = Persistence.createEntityManagerFactory("my-persistence-unit");
    }

    public void savePost(Post post) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            if (post.getId() == null) {
                em.persist(post);
            } else {
                em.merge(post);
            }
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error saving Post: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public Post findPost(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Post.class, id);
        } finally {
            em.close();
        }
    }

    public void addComentarioToPost(Long postId, Comentario comentario) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Post post = em.find(Post.class, postId);
            if (post == null) {
                throw new IllegalArgumentException("Post with ID " + postId + " not found");
            }
            post.addComentario(comentario);
            em.merge(post);
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error adding comentario: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public void deletePost(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Post post = em.find(Post.class, id);
            if (post != null) {
                em.remove(post);
            }
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error deleting Post: " + e.getMessage(), e);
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

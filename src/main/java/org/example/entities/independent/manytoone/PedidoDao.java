package org.example.entities.independent.manytoone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceException;

public class PedidoDao {
    private final EntityManagerFactory emf;

    public PedidoDao() {
        emf = Persistence.createEntityManagerFactory("my-persistence-unit");
    }

    public void savePedido(Pedido pedido) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            if (pedido.getId() == null) {
                em.persist(pedido);
            } else {
                em.merge(pedido);
            }
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error saving Pedido: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public Pedido findPedido(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Pedido.class, id);
        } finally {
            em.close();
        }
    }

    public void assignClienteToPedido(Long pedidoId, Long clienteId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Pedido pedido = em.find(Pedido.class, pedidoId);
            Cliente cliente = em.find(Cliente.class, clienteId);
            if (pedido == null) {
                throw new IllegalArgumentException("Pedido with ID " + pedidoId + " not found");
            }
            if (cliente == null) {
                throw new IllegalArgumentException("Cliente with ID " + clienteId + " not found");
            }
            pedido.setCliente(cliente);
            em.merge(pedido);
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error assigning cliente: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public void deletePedido(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Pedido pedido = em.find(Pedido.class, id);
            if (pedido != null) {
                pedido.removeCliente();
                em.remove(pedido);
            }
            em.getTransaction().commit();
        } catch (PersistenceException e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error deleting Pedido: " + e.getMessage(), e);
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
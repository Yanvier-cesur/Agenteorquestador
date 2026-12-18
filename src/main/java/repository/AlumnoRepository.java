package repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import model.Alumno;

import java.util.List;

public class AlumnoRepository {

    private final EntityManagerFactory emf;

    public AlumnoRepository(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void guardar(Alumno alumno) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(alumno);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Alumno> listarTodos() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT DISTINCT a FROM Alumno a", Alumno.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Alumno> buscarPorNombre(String nombre) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Alumno> query = em.createQuery(
                    "SELECT DISTINCT a FROM Alumno a WHERE LOWER(a.nombre) LIKE LOWER(:nombre)",
                    Alumno.class
            );
            query.setParameter("nombre", "%" + nombre.trim() + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
package dao;

import models.Enrollment;

import javax.persistence.EntityManager;
import java.util.List;

public class EnrollmentDAO {

    public void save(Enrollment enrollment) {

        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();

        em.persist(enrollment);

        em.getTransaction().commit();

        em.close();
    }

    public List<Enrollment> getAll() {

        EntityManager em = JPAUtil.getEntityManager();

        List<Enrollment> list =
                em.createQuery(
                        "SELECT e FROM Enrollment e",
                        Enrollment.class
                ).getResultList();

        em.close();

        return list;
    }

    public void delete(int id) {

        EntityManager em = JPAUtil.getEntityManager();

        Enrollment enrollment =
                em.find(Enrollment.class, id);

        if (enrollment != null) {

            em.getTransaction().begin();

            em.remove(enrollment);

            em.getTransaction().commit();
        }

        em.close();
    }

    public void update(Enrollment enrollment) {

        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();

        em.merge(enrollment);

        em.getTransaction().commit();

        em.close();
    }
}
package ma.projet.service;

import ma.projet.classes.EmployeTache;
import ma.projet.classes.EmployeTachePK;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

/**
 * Service pour gérer les opérations sur les relations Employé-Tâche
 */
public class EmployeTacheService implements IDao<EmployeTache> {
    
    @Override
    public boolean create(EmployeTache employeTache) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(employeTache);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean delete(EmployeTache employeTache) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.remove(employeTache);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean update(EmployeTache employeTache) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(employeTache);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public EmployeTache findById(int id) {
        // Cette méthode n'est pas applicable car EmployeTache a une clé composite
        // Utilisez findByCompositeKey à la place
        throw new UnsupportedOperationException("Utilisez findByCompositeKey(employeId, tacheId) pour EmployeTache");
    }
    
    /**
     * Trouve une relation EmployeTache par sa clé composite
     * @param employeId L'identifiant de l'employé
     * @param tacheId L'identifiant de la tâche
     * @return L'EmployeTache trouvé ou null
     */
    public EmployeTache findByCompositeKey(int employeId, int tacheId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            EmployeTachePK pk = new EmployeTachePK(employeId, tacheId);
            return session.get(EmployeTache.class, pk);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<EmployeTache> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<EmployeTache> query = session.createNamedQuery("EmployeTache.findAll", EmployeTache.class);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    /**
     * Trouve toutes les tâches d'un employé
     * @param employeId L'identifiant de l'employé
     * @return Liste des EmployeTache pour cet employé
     */
    public List<EmployeTache> findByEmploye(int employeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<EmployeTache> query = session.createNamedQuery("EmployeTache.findByEmploye", EmployeTache.class);
            query.setParameter("employeId", employeId);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    /**
     * Trouve tous les employés travaillant sur une tâche
     * @param tacheId L'identifiant de la tâche
     * @return Liste des EmployeTache pour cette tâche
     */
    public List<EmployeTache> findByTache(int tacheId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<EmployeTache> query = session.createNamedQuery("EmployeTache.findByTache", EmployeTache.class);
            query.setParameter("tacheId", tacheId);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}

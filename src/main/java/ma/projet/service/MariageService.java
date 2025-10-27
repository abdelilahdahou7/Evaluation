package ma.projet.service;

import ma.projet.beans.Mariage;
import ma.projet.beans.MariagePK;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

/**
 * Service pour gérer les opérations sur les mariages
 */
public class MariageService implements IDao<Mariage> {

    @Override
    public boolean create(Mariage mariage) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(mariage);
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
    public boolean update(Mariage mariage) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(mariage);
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
    public boolean delete(Mariage mariage) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.remove(mariage);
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
    public Mariage findById(int id) {
        // Note: Mariage utilise une clé composite, cette méthode n'est pas applicable
        throw new UnsupportedOperationException("Utilisez findById(MariagePK) pour Mariage");
    }

    /**
     * Trouver un mariage par sa clé composite
     * @param id La clé composite du mariage
     * @return Le mariage trouvé ou null
     */
    public Mariage findById(MariagePK id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Mariage.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Mariage> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Mariage", Mariage.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

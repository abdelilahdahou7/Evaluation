package ma.projet.service;

import ma.projet.classes.LigneCommande;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

/**
 * Service pour gérer les opérations sur les lignes de commande
 */
public class LigneCommandeService implements IDao<LigneCommande> {
    
    @Override
    public boolean create(LigneCommande o) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(o);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Erreur lors de la création de la ligne de commande : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean update(LigneCommande o) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(o);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Erreur lors de la mise à jour de la ligne de commande : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean delete(LigneCommande o) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.remove(session.contains(o) ? o : session.merge(o));
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Erreur lors de la suppression de la ligne de commande : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public LigneCommande findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(LigneCommande.class, id);
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche de la ligne de commande : " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<LigneCommande> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM LigneCommande", LigneCommande.class).list();
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération des lignes de commande : " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Récupérer les lignes de commande d'une commande spécifique
     * @param commandeId L'ID de la commande
     * @return Liste des lignes de commande
     */
    public List<LigneCommande> findByCommandeId(int commandeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<LigneCommande> query = session.createQuery(
                "FROM LigneCommande lc WHERE lc.commande.id = :commandeId", 
                LigneCommande.class);
            query.setParameter("commandeId", commandeId);
            return query.list();
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche des lignes de commande : " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}

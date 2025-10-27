package ma.projet.service;

import ma.projet.classes.Categorie;
import ma.projet.classes.Produit;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

/**
 * Service pour gérer les opérations sur les produits
 */
public class ProduitService implements IDao<Produit> {
    
    @Override
    public boolean create(Produit o) {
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
            System.err.println("Erreur lors de la création du produit : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean update(Produit o) {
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
            System.err.println("Erreur lors de la mise à jour du produit : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean delete(Produit o) {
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
            System.err.println("Erreur lors de la suppression du produit : " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public Produit findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Produit.class, id);
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche du produit : " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<Produit> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Produit", Produit.class).list();
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération des produits : " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Afficher la liste des produits par catégorie
     * @param categorie La catégorie
     * @return Liste des produits de cette catégorie
     */
    public List<Produit> findByCategorie(Categorie categorie) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Produit> query = session.createQuery(
                "FROM Produit p WHERE p.categorie = :categorie", Produit.class);
            query.setParameter("categorie", categorie);
            return query.list();
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche des produits par catégorie : " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Afficher les produits commandés entre deux dates
     * @param dateDebut Date de début
     * @param dateFin Date de fin
     * @return Liste des produits commandés dans cette période
     */
    public List<Produit> findProduitsCommandesEntreDates(Date dateDebut, Date dateFin) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Produit> query = session.createQuery(
                "SELECT DISTINCT p FROM Produit p " +
                "JOIN p.lignesCommande lc " +
                "JOIN lc.commande c " +
                "WHERE c.date BETWEEN :dateDebut AND :dateFin", 
                Produit.class);
            query.setParameter("dateDebut", dateDebut);
            query.setParameter("dateFin", dateFin);
            return query.list();
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche des produits commandés : " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Afficher les produits d'une commande donnée
     * @param commandeId L'ID de la commande
     * @return Liste des produits de cette commande
     */
    public List<Produit> findProduitsParCommande(int commandeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Produit> query = session.createQuery(
                "SELECT p FROM Produit p " +
                "JOIN p.lignesCommande lc " +
                "JOIN lc.commande c " +
                "WHERE c.id = :commandeId", 
                Produit.class);
            query.setParameter("commandeId", commandeId);
            return query.list();
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche des produits par commande : " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Afficher les produits dont le prix > 100 DH (requête nommée)
     * @return Liste des produits avec prix > 100
     */
    public List<Produit> findProduitsAvecPrixSuperieur(double prix) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Produit> query = session.createNamedQuery("Produit.findByPrixSuperieur", Produit.class);
            query.setParameter("prix", prix);
            return query.list();
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche des produits par prix : " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}

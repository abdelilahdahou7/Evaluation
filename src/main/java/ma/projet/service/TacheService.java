package ma.projet.service;

import ma.projet.classes.Tache;
import ma.projet.classes.EmployeTache;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Service pour gérer les opérations sur les tâches
 */
public class TacheService implements IDao<Tache> {
    
    @Override
    public boolean create(Tache tache) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(tache);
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
    public boolean delete(Tache tache) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.remove(tache);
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
    public boolean update(Tache tache) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(tache);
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
    public Tache findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Tache.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<Tache> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Tache> query = session.createNamedQuery("Tache.findAll", Tache.class);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    /**
     * Affiche les tâches dont le prix est supérieur à un montant donné
     * Utilise une requête nommée définie dans l'entité Tache
     * @param prix Le prix minimum
     * @return Liste des tâches dont le prix est supérieur au montant spécifié
     */
    public List<Tache> getTachesPrixSuperieur(double prix) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Tache> query = session.createNamedQuery("Tache.findByPrixSuperieur", Tache.class);
            query.setParameter("prix", prix);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    /**
     * Affiche les tâches réalisées entre deux dates précises
     * @param dateDebut Date de début de la période
     * @param dateFin Date de fin de la période
     * @return Liste des EmployeTache (tâches réalisées dans la période)
     */
    public List<EmployeTache> getTachesRealiseesPeriode(Date dateDebut, Date dateFin) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<EmployeTache> query = session.createNamedQuery("EmployeTache.findByDateRange", EmployeTache.class);
            query.setParameter("dateDebut", dateDebut);
            query.setParameter("dateFin", dateFin);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    /**
     * Affiche les détails des tâches dont le prix est supérieur à 1000 DH
     */
    public void afficherTachesPrixSuperieur1000() {
        List<Tache> taches = getTachesPrixSuperieur(1000.0);
        System.out.println("\n=== Tâches avec prix supérieur à 1000 DH ===");
        System.out.println("ID\tNom\t\t\tPrix\t\tProjet");
        System.out.println("---------------------------------------------------------------");
        for (Tache tache : taches) {
            System.out.printf("%d\t%-20s\t%.2f DH\t%s%n",
                tache.getId(),
                tache.getNom(),
                tache.getPrix(),
                tache.getProjet().getNom());
        }
    }
    
    /**
     * Affiche les tâches réalisées entre deux dates
     * @param dateDebut Date de début
     * @param dateFin Date de fin
     */
    public void afficherTachesRealiseesPeriode(Date dateDebut, Date dateFin) {
        List<EmployeTache> employeTaches = getTachesRealiseesPeriode(dateDebut, dateFin);
        System.out.println("\n=== Tâches réalisées entre " + dateDebut + " et " + dateFin + " ===");
        System.out.println("Tâche\t\t\tEmployé\t\t\tDate Début\tDate Fin");
        System.out.println("-------------------------------------------------------------------------");
        for (EmployeTache et : employeTaches) {
            System.out.printf("%-20s\t%s %s\t\t%s\t%s%n",
                et.getTache().getNom(),
                et.getEmploye().getNom(),
                et.getEmploye().getPrenom(),
                et.getDateDebutReelle(),
                et.getDateFinReelle());
        }
    }
}

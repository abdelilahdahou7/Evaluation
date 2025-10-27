package ma.projet.service;

import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.classes.EmployeTache;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

/**
 * Service pour gérer les opérations sur les projets
 */
public class ProjetService implements IDao<Projet> {
    
    @Override
    public boolean create(Projet projet) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(projet);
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
    public boolean delete(Projet projet) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.remove(projet);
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
    public boolean update(Projet projet) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(projet);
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
    public Projet findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Projet.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<Projet> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Projet> query = session.createNamedQuery("Projet.findAll", Projet.class);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    /**
     * Affiche la liste des tâches planifiées pour un projet donné
     * @param projetId L'identifiant du projet
     * @return Liste des tâches planifiées
     */
    public List<Tache> getTachesPlanifiees(int projetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Projet projet = session.get(Projet.class, projetId);
            if (projet != null) {
                // Initialisation de la collection lazy
                projet.getTaches().size();
                return projet.getTaches();
            }
            return new ArrayList<>();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    /**
     * Affiche la liste des tâches réalisées pour un projet donné avec leurs vraies dates
     * @param projetId L'identifiant du projet
     * @return Liste des EmployeTache (tâches réalisées avec dates réelles)
     */
    public List<EmployeTache> getTachesRealisees(int projetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT et FROM EmployeTache et " +
                        "WHERE et.tache.projet.id = :projetId " +
                        "AND et.dateFinReelle IS NOT NULL";
            Query<EmployeTache> query = session.createQuery(hql, EmployeTache.class);
            query.setParameter("projetId", projetId);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    /**
     * Affiche les détails d'un projet avec ses tâches réalisées
     * Format : Projet : ID — Nom : NOM — Date début : DATE
     * @param projetId L'identifiant du projet
     */
    public void afficherProjetAvecTachesRealisees(int projetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Projet projet = session.get(Projet.class, projetId);
            if (projet != null) {
                // Affichage des informations du projet
                System.out.println("Projet : " + projet.getId() + " — Nom : " + projet.getNom() + 
                                 " — Date début : " + projet.getDateDebut());
                System.out.println("\nListe des tâches :");
                System.out.println("Num\tNom\t\tDate Début Réelle\tDate Fin Réelle");
                System.out.println("-----------------------------------------------------------");
                
                // Récupération des tâches réalisées
                String hql = "SELECT et FROM EmployeTache et " +
                           "WHERE et.tache.projet.id = :projetId " +
                           "AND et.dateFinReelle IS NOT NULL " +
                           "ORDER BY et.tache.id";
                Query<EmployeTache> query = session.createQuery(hql, EmployeTache.class);
                query.setParameter("projetId", projetId);
                List<EmployeTache> tachesRealisees = query.list();
                
                for (EmployeTache et : tachesRealisees) {
                    System.out.printf("%d\t%s\t\t%s\t%s%n",
                        et.getTache().getId(),
                        et.getTache().getNom(),
                        et.getDateDebutReelle(),
                        et.getDateFinReelle());
                }
            } else {
                System.out.println("Projet non trouvé avec l'ID : " + projetId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

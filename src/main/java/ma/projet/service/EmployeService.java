package ma.projet.service;

import ma.projet.classes.Employe;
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
import java.util.stream.Collectors;

/**
 * Service pour gérer les opérations sur les employés
 */
public class EmployeService implements IDao<Employe> {
    
    @Override
    public boolean create(Employe employe) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(employe);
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
    public boolean delete(Employe employe) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.remove(employe);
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
    public boolean update(Employe employe) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(employe);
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
    public Employe findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Employe.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<Employe> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Employe> query = session.createNamedQuery("Employe.findAll", Employe.class);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    /**
     * Affiche la liste des tâches réalisées par un employé
     * @param employeId L'identifiant de l'employé
     * @return Liste des tâches réalisées par l'employé
     */
    public List<Tache> getTachesRealisees(int employeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<EmployeTache> query = session.createNamedQuery("EmployeTache.findByEmploye", EmployeTache.class);
            query.setParameter("employeId", employeId);
            List<EmployeTache> employeTaches = query.list();
            
            // Extraction des tâches à partir des EmployeTache
            return employeTaches.stream()
                    .map(EmployeTache::getTache)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    /**
     * Affiche la liste des projets gérés par un employé (en tant que chef de projet)
     * @param employeId L'identifiant de l'employé
     * @return Liste des projets gérés par l'employé
     */
    public List<Projet> getProjetsGeres(int employeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Employe employe = session.get(Employe.class, employeId);
            if (employe != null) {
                // Initialisation de la collection lazy
                employe.getProjetsGeres().size();
                return employe.getProjetsGeres();
            }
            return new ArrayList<>();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    /**
     * Affiche les détails d'un employé avec ses tâches réalisées
     * @param employeId L'identifiant de l'employé
     */
    public void afficherEmployeAvecTaches(int employeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Employe employe = session.get(Employe.class, employeId);
            if (employe != null) {
                System.out.println("\n=== Employé : " + employe.getNom() + " " + employe.getPrenom() + " ===");
                System.out.println("\nTâches réalisées :");
                System.out.println("ID\tNom\t\t\tDate Début\tDate Fin\tProjet");
                System.out.println("-------------------------------------------------------------------------");
                
                Query<EmployeTache> query = session.createNamedQuery("EmployeTache.findByEmploye", EmployeTache.class);
                query.setParameter("employeId", employeId);
                List<EmployeTache> employeTaches = query.list();
                
                for (EmployeTache et : employeTaches) {
                    System.out.printf("%d\t%-20s\t%s\t%s\t%s%n",
                        et.getTache().getId(),
                        et.getTache().getNom(),
                        et.getDateDebutReelle(),
                        et.getDateFinReelle() != null ? et.getDateFinReelle() : "En cours",
                        et.getTache().getProjet().getNom());
                }
            } else {
                System.out.println("Employé non trouvé avec l'ID : " + employeId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Affiche les projets gérés par un employé
     * @param employeId L'identifiant de l'employé
     */
    public void afficherProjetsGeres(int employeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Employe employe = session.get(Employe.class, employeId);
            if (employe != null) {
                System.out.println("\n=== Projets gérés par " + employe.getNom() + " " + employe.getPrenom() + " ===");
                System.out.println("ID\tNom\t\t\tDate Début\tDate Fin");
                System.out.println("---------------------------------------------------------------");
                
                List<Projet> projets = getProjetsGeres(employeId);
                for (Projet projet : projets) {
                    System.out.printf("%d\t%-20s\t%s\t%s%n",
                        projet.getId(),
                        projet.getNom(),
                        projet.getDateDebut(),
                        projet.getDateFin() != null ? projet.getDateFin() : "En cours");
                }
            } else {
                System.out.println("Employé non trouvé avec l'ID : " + employeId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

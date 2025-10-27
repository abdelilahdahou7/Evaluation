package ma.projet.service;

import jakarta.persistence.criteria.*;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.beans.Femme;
import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

/**
 * Service pour gérer les opérations sur les hommes
 */
public class HommeService implements IDao<Homme> {

    @Override
    public boolean create(Homme homme) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(homme);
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
    public boolean update(Homme homme) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(homme);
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
    public boolean delete(Homme homme) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.remove(homme);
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
    public Homme findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Homme.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Homme> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Homme", Homme.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Afficher les épouses d'un homme entre deux dates
     * @param hommeId L'identifiant de l'homme
     * @param dateDebut Date de début
     * @param dateFin Date de fin
     * @return Liste des femmes (épouses)
     */
    public List<Femme> getEpousesEntreDeuxDates(int hommeId, Date dateDebut, Date dateFin) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT m.femme FROM Mariage m " +
                        "WHERE m.homme.id = :hommeId " +
                        "AND m.id.dateDebut BETWEEN :dateDebut AND :dateFin";
            
            Query<Femme> query = session.createQuery(hql, Femme.class);
            query.setParameter("hommeId", hommeId);
            query.setParameter("dateDebut", dateDebut);
            query.setParameter("dateFin", dateFin);
            
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Afficher les mariages d'un homme donné, avec détails (femme, dates, nombre d'enfants)
     * @param hommeId L'identifiant de l'homme
     * @return Liste des mariages
     */
    public List<Mariage> getMariagesAvecDetails(int hommeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Mariage m WHERE m.homme.id = :hommeId";
            Query<Mariage> query = session.createQuery(hql, Mariage.class);
            query.setParameter("hommeId", hommeId);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Utiliser l'API Criteria : afficher le nombre d'hommes mariés à quatre femmes entre deux dates
     * @param dateDebut Date de début
     * @param dateFin Date de fin
     * @return Le nombre d'hommes
     */
    public long getNombreHommesMariesCriteria(Date dateDebut, Date dateFin) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            Root<Homme> homme = cq.from(Homme.class);
            Join<Homme, Mariage> mariages = homme.join("mariages", JoinType.LEFT);
            
            // Conditions : date de début entre dateDebut et dateFin
            Predicate datePredicate = cb.between(
                mariages.get("id").get("dateDebut"), 
                dateDebut, 
                dateFin
            );
            
            // Grouper par homme et compter les mariages
            cq.select(cb.count(homme))
              .where(datePredicate)
              .groupBy(homme.get("id"))
              .having(cb.equal(cb.count(mariages), 4));
            
            List<Long> results = session.createQuery(cq).list();
            return results.stream().mapToLong(Long::longValue).sum();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * Afficher les informations détaillées d'un homme avec ses mariages
     * @param hommeId L'identifiant de l'homme
     */
    public void afficherMariagesHomme(int hommeId) {
        Homme homme = findById(hommeId);
        if (homme == null) {
            System.out.println("Homme non trouvé!");
            return;
        }

        System.out.println("Nom : " + homme.getNom() + " " + homme.getPrenom());
        
        List<Mariage> mariages = getMariagesAvecDetails(hommeId);
        if (mariages == null || mariages.isEmpty()) {
            System.out.println("Aucun mariage trouvé.");
            return;
        }

        // Séparer les mariages en cours et échoués
        System.out.println("\nMariages En Cours :");
        boolean hasActiveMariages = false;
        for (Mariage m : mariages) {
            if (m.getDateFin() == null) {
                hasActiveMariages = true;
                System.out.printf("Femme : %s %s Date Début : %tF Nbr Enfants : %d%n",
                    m.getFemme().getPrenom(),
                    m.getFemme().getNom(),
                    m.getId().getDateDebut(),
                    m.getNbrEnfants());
            }
        }
        if (!hasActiveMariages) {
            System.out.println("Aucun mariage en cours.");
        }

        System.out.println("\nMariages échoués :");
        boolean hasFailedMariages = false;
        for (Mariage m : mariages) {
            if (m.getDateFin() != null) {
                hasFailedMariages = true;
                System.out.printf("Femme : %s %s Date Début : %tF Date Fin : %tF Nbr Enfants : %d%n",
                    m.getFemme().getPrenom(),
                    m.getFemme().getNom(),
                    m.getId().getDateDebut(),
                    m.getDateFin(),
                    m.getNbrEnfants());
            }
        }
        if (!hasFailedMariages) {
            System.out.println("Aucun mariage échoué.");
        }
    }
}

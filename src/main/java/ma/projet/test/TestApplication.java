package ma.projet.test;

import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.service.EmployeService;
import ma.projet.service.EmployeTacheService;
import ma.projet.service.ProjetService;
import ma.projet.service.TacheService;
import ma.projet.util.HibernateUtil;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * Classe de test principale pour l'application de gestion de projets
 * Cette classe teste toutes les fonctionnalités demandées
 */
public class TestApplication {
    
    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    
    public static void main(String[] args) {
        try {
            // Initialisation des services
            ProjetService projetService = new ProjetService();
            TacheService tacheService = new TacheService();
            EmployeService employeService = new EmployeService();
            EmployeTacheService employeTacheService = new EmployeTacheService();
            
            System.out.println("=== INITIALISATION DE LA BASE DE DONNÉES ===\n");
            
            // Création des employés
            Employe emp1 = new Employe("ALAMI", "Ahmed", "0612345678");
            Employe emp2 = new Employe("BENNANI", "Fatima", "0623456789");
            Employe emp3 = new Employe("TAZI", "Mohammed", "0634567890");
            
            employeService.create(emp1);
            employeService.create(emp2);
            employeService.create(emp3);
            System.out.println("✓ Employés créés avec succès");
            
            // Création des projets
            Projet projet1 = new Projet("Gestion de stock", sdf.parse("14/01/2013"), 
                                       sdf.parse("30/06/2013"), emp1);
            Projet projet2 = new Projet("Application mobile", sdf.parse("01/02/2013"), 
                                       sdf.parse("31/12/2013"), emp2);
            
            projetService.create(projet1);
            projetService.create(projet2);
            System.out.println("✓ Projets créés avec succès");
            
            // Création des tâches pour le projet 1 (Gestion de stock)
            Tache tache1 = new Tache("Analyse", sdf.parse("20/01/2013"), 
                                    sdf.parse("10/02/2013"), 800.0, projet1);
            Tache tache2 = new Tache("Conception", sdf.parse("11/02/2013"), 
                                    sdf.parse("05/03/2013"), 1200.0, projet1);
            Tache tache3 = new Tache("Développement", sdf.parse("06/03/2013"), 
                                    sdf.parse("20/04/2013"), 2500.0, projet1);
            Tache tache4 = new Tache("Tests", sdf.parse("21/04/2013"), 
                                    sdf.parse("10/05/2013"), 900.0, projet1);
            
            tacheService.create(tache1);
            tacheService.create(tache2);
            tacheService.create(tache3);
            tacheService.create(tache4);
            
            // Création des tâches pour le projet 2 (Application mobile)
            Tache tache5 = new Tache("Analyse des besoins", sdf.parse("05/02/2013"), 
                                    sdf.parse("20/02/2013"), 1500.0, projet2);
            Tache tache6 = new Tache("Design UI/UX", sdf.parse("21/02/2013"), 
                                    sdf.parse("15/03/2013"), 1800.0, projet2);
            Tache tache7 = new Tache("Développement Backend", sdf.parse("16/03/2013"), 
                                    sdf.parse("30/05/2013"), 3500.0, projet2);
            
            tacheService.create(tache5);
            tacheService.create(tache6);
            tacheService.create(tache7);
            System.out.println("✓ Tâches créées avec succès\n");
            
            // Affectation des tâches aux employés avec dates réelles
            EmployeTache et1 = new EmployeTache(emp1, tache1, 
                                               sdf.parse("10/02/2013"), sdf.parse("20/02/2013"));
            EmployeTache et2 = new EmployeTache(emp1, tache2, 
                                               sdf.parse("10/03/2013"), sdf.parse("15/03/2013"));
            EmployeTache et3 = new EmployeTache(emp2, tache3, 
                                               sdf.parse("10/04/2013"), sdf.parse("25/04/2013"));
            EmployeTache et4 = new EmployeTache(emp3, tache5, 
                                               sdf.parse("08/02/2013"), sdf.parse("22/02/2013"));
            EmployeTache et5 = new EmployeTache(emp2, tache6, 
                                               sdf.parse("25/02/2013"), sdf.parse("18/03/2013"));
            EmployeTache et6 = new EmployeTache(emp3, tache7, 
                                               sdf.parse("20/03/2013"), sdf.parse("05/06/2013"));
            
            employeTacheService.create(et1);
            employeTacheService.create(et2);
            employeTacheService.create(et3);
            employeTacheService.create(et4);
            employeTacheService.create(et5);
            employeTacheService.create(et6);
            System.out.println("✓ Affectations employé-tâche créées avec succès\n");
            
            // ========== TESTS DES FONCTIONNALITÉS ==========
            
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 1 : Afficher les tâches réalisées par un employé");
            System.out.println("=".repeat(70));
            employeService.afficherEmployeAvecTaches(emp1.getId());
            
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 2 : Afficher les projets gérés par un employé");
            System.out.println("=".repeat(70));
            employeService.afficherProjetsGeres(emp1.getId());
            
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 3 : Afficher les tâches planifiées pour un projet");
            System.out.println("=".repeat(70));
            List<Tache> tachesPlanifiees = projetService.getTachesPlanifiees(projet1.getId());
            System.out.println("Projet : " + projet1.getNom());
            System.out.println("\nTâches planifiées :");
            System.out.println("ID\tNom\t\t\tDate Début Prévue\tDate Fin Prévue\tPrix");
            System.out.println("-".repeat(80));
            for (Tache t : tachesPlanifiees) {
                System.out.printf("%d\t%-20s\t%s\t%s\t%.2f DH%n",
                    t.getId(), t.getNom(), 
                    sdf.format(t.getDateDebutPrevue()), 
                    sdf.format(t.getDateFinPrevue()), 
                    t.getPrix());
            }
            
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 4 : Afficher les tâches réalisées d'un projet (format demandé)");
            System.out.println("=".repeat(70));
            projetService.afficherProjetAvecTachesRealisees(projet1.getId());
            
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 5 : Afficher les tâches dont le prix est supérieur à 1000 DH");
            System.out.println("=".repeat(70));
            tacheService.afficherTachesPrixSuperieur1000();
            
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 6 : Afficher les tâches réalisées entre deux dates");
            System.out.println("=".repeat(70));
            Date dateDebut = sdf.parse("01/03/2013");
            Date dateFin = sdf.parse("30/04/2013");
            tacheService.afficherTachesRealiseesPeriode(dateDebut, dateFin);
            
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 7 : Liste de tous les projets");
            System.out.println("=".repeat(70));
            List<Projet> projets = projetService.findAll();
            System.out.println("ID\tNom\t\t\tDate Début\tDate Fin\tChef de Projet");
            System.out.println("-".repeat(80));
            for (Projet p : projets) {
                System.out.printf("%d\t%-20s\t%s\t%s\t%s %s%n",
                    p.getId(), p.getNom(), 
                    sdf.format(p.getDateDebut()), 
                    p.getDateFin() != null ? sdf.format(p.getDateFin()) : "En cours",
                    p.getChefProjet().getNom(), p.getChefProjet().getPrenom());
            }
            
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TEST 8 : Liste de tous les employés");
            System.out.println("=".repeat(70));
            List<Employe> employes = employeService.findAll();
            System.out.println("ID\tNom\t\tPrénom\t\tTéléphone");
            System.out.println("-".repeat(60));
            for (Employe e : employes) {
                System.out.printf("%d\t%-10s\t%-10s\t%s%n",
                    e.getId(), e.getNom(), e.getPrenom(), e.getTelephone());
            }
            
            System.out.println("\n" + "=".repeat(70));
            System.out.println("TOUS LES TESTS SONT TERMINÉS AVEC SUCCÈS !");
            System.out.println("=".repeat(70));
            
        } catch (Exception e) {
            System.err.println("Erreur lors de l'exécution des tests : " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Fermeture de la SessionFactory
            HibernateUtil.shutdown();
        }
    }
}

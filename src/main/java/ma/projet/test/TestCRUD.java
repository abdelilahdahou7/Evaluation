package ma.projet.test;

import ma.projet.classes.Employe;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.service.EmployeService;
import ma.projet.service.ProjetService;
import ma.projet.service.TacheService;
import ma.projet.util.HibernateUtil;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Classe de test pour les opérations CRUD de base
 */
public class TestCRUD {
    
    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    
    public static void main(String[] args) {
        try {
            System.out.println("=== TEST DES OPÉRATIONS CRUD ===\n");
            
            // Test CRUD Employé
            testEmployeCRUD();
            
            // Test CRUD Projet
            testProjetCRUD();
            
            // Test CRUD Tâche
            testTacheCRUD();
            
            System.out.println("\n=== TOUS LES TESTS CRUD SONT TERMINÉS ===");
            
        } catch (Exception e) {
            System.err.println("Erreur lors des tests CRUD : " + e.getMessage());
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
    
    private static void testEmployeCRUD() throws Exception {
        System.out.println("--- Test CRUD Employé ---");
        EmployeService service = new EmployeService();
        
        // CREATE
        Employe employe = new Employe("TEST", "Utilisateur", "0600000000");
        boolean created = service.create(employe);
        System.out.println("CREATE : " + (created ? "✓ Succès" : "✗ Échec"));
        
        // READ
        Employe found = service.findById(employe.getId());
        System.out.println("READ : " + (found != null ? "✓ Succès - " + found : "✗ Échec"));
        
        // UPDATE
        if (found != null) {
            found.setTelephone("0611111111");
            boolean updated = service.update(found);
            System.out.println("UPDATE : " + (updated ? "✓ Succès" : "✗ Échec"));
        }
        
        // DELETE
        if (found != null) {
            boolean deleted = service.delete(found);
            System.out.println("DELETE : " + (deleted ? "✓ Succès" : "✗ Échec"));
        }
        
        System.out.println();
    }
    
    private static void testProjetCRUD() throws Exception {
        System.out.println("--- Test CRUD Projet ---");
        ProjetService projetService = new ProjetService();
        EmployeService employeService = new EmployeService();
        
        // Créer un employé pour le projet
        Employe chef = new Employe("CHEF", "Projet", "0622222222");
        employeService.create(chef);
        
        // CREATE
        Projet projet = new Projet("Projet Test", sdf.parse("01/01/2024"), 
                                   sdf.parse("31/12/2024"), chef);
        boolean created = projetService.create(projet);
        System.out.println("CREATE : " + (created ? "✓ Succès" : "✗ Échec"));
        
        // READ
        Projet found = projetService.findById(projet.getId());
        System.out.println("READ : " + (found != null ? "✓ Succès - " + found : "✗ Échec"));
        
        // UPDATE
        if (found != null) {
            found.setNom("Projet Test Modifié");
            boolean updated = projetService.update(found);
            System.out.println("UPDATE : " + (updated ? "✓ Succès" : "✗ Échec"));
        }
        
        // DELETE
        if (found != null) {
            boolean deleted = projetService.delete(found);
            System.out.println("DELETE : " + (deleted ? "✓ Succès" : "✗ Échec"));
        }
        
        // Nettoyer l'employé
        employeService.delete(chef);
        
        System.out.println();
    }
    
    private static void testTacheCRUD() throws Exception {
        System.out.println("--- Test CRUD Tâche ---");
        TacheService tacheService = new TacheService();
        ProjetService projetService = new ProjetService();
        EmployeService employeService = new EmployeService();
        
        // Créer un employé et un projet pour la tâche
        Employe chef = new Employe("CHEF", "Tache", "0633333333");
        employeService.create(chef);
        
        Projet projet = new Projet("Projet pour Tâche", new Date(), null, chef);
        projetService.create(projet);
        
        // CREATE
        Tache tache = new Tache("Tâche Test", sdf.parse("01/01/2024"), 
                               sdf.parse("31/01/2024"), 500.0, projet);
        boolean created = tacheService.create(tache);
        System.out.println("CREATE : " + (created ? "✓ Succès" : "✗ Échec"));
        
        // READ
        Tache found = tacheService.findById(tache.getId());
        System.out.println("READ : " + (found != null ? "✓ Succès - " + found : "✗ Échec"));
        
        // UPDATE
        if (found != null) {
            found.setPrix(750.0);
            boolean updated = tacheService.update(found);
            System.out.println("UPDATE : " + (updated ? "✓ Succès" : "✗ Échec"));
        }
        
        // DELETE
        if (found != null) {
            boolean deleted = tacheService.delete(found);
            System.out.println("DELETE : " + (deleted ? "✓ Succès" : "✗ Échec"));
        }
        
        // Nettoyer le projet et l'employé
        projetService.delete(projet);
        employeService.delete(chef);
        
        System.out.println();
    }
}

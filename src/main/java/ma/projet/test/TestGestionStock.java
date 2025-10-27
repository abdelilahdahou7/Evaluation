package ma.projet.test;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommande;
import ma.projet.classes.Produit;
import ma.projet.service.CategorieService;
import ma.projet.service.CommandeService;
import ma.projet.service.LigneCommandeService;
import ma.projet.service.ProduitService;
import ma.projet.util.HibernateUtil;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * Classe de test pour l'application de gestion de stock
 */
public class TestGestionStock {
    
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    
    public static void main(String[] args) {
        try {
            // Initialiser les services
            CategorieService categorieService = new CategorieService();
            ProduitService produitService = new ProduitService();
            CommandeService commandeService = new CommandeService();
            LigneCommandeService ligneCommandeService = new LigneCommandeService();
            
            System.out.println("=== INITIALISATION DES DONNÉES ===\n");
            
            // Créer des catégories
            Categorie cat1 = new Categorie("ORD", "Ordinateurs");
            Categorie cat2 = new Categorie("ACC", "Accessoires");
            Categorie cat3 = new Categorie("PER", "Périphériques");
            
            categorieService.create(cat1);
            categorieService.create(cat2);
            categorieService.create(cat3);
            System.out.println("✓ Catégories créées");
            
            // Créer des produits
            Produit p1 = new Produit("ES12", 120.0, cat1);
            Produit p2 = new Produit("ZR85", 100.0, cat1);
            Produit p3 = new Produit("EE85", 200.0, cat2);
            Produit p4 = new Produit("MX45", 85.0, cat2);
            Produit p5 = new Produit("KL90", 150.0, cat3);
            Produit p6 = new Produit("OP78", 95.0, cat3);
            
            produitService.create(p1);
            produitService.create(p2);
            produitService.create(p3);
            produitService.create(p4);
            produitService.create(p5);
            produitService.create(p6);
            System.out.println("✓ Produits créés");
            
            // Créer des commandes
            Commande cmd1 = new Commande(dateFormat.parse("14/03/2013"));
            Commande cmd2 = new Commande(dateFormat.parse("20/03/2013"));
            Commande cmd3 = new Commande(dateFormat.parse("25/03/2013"));
            
            commandeService.create(cmd1);
            commandeService.create(cmd2);
            commandeService.create(cmd3);
            System.out.println("✓ Commandes créées");
            
            // Créer des lignes de commande
            LigneCommande lc1 = new LigneCommande(7, cmd1, p1);
            LigneCommande lc2 = new LigneCommande(14, cmd1, p2);
            LigneCommande lc3 = new LigneCommande(5, cmd1, p3);
            LigneCommande lc4 = new LigneCommande(3, cmd2, p4);
            LigneCommande lc5 = new LigneCommande(10, cmd2, p5);
            LigneCommande lc6 = new LigneCommande(2, cmd3, p6);
            
            ligneCommandeService.create(lc1);
            ligneCommandeService.create(lc2);
            ligneCommandeService.create(lc3);
            ligneCommandeService.create(lc4);
            ligneCommandeService.create(lc5);
            ligneCommandeService.create(lc6);
            System.out.println("✓ Lignes de commande créées\n");
            
            // Tests des fonctionnalités
            System.out.println("=== TESTS DES FONCTIONNALITÉS ===\n");
            
            // Test 1 : Afficher la liste des produits par catégorie
            testProduitsParCategorie(produitService, cat1);
            
            // Test 2 : Afficher les produits commandés entre deux dates
            testProduitsCommandesEntreDates(produitService);
            
            // Test 3 : Afficher les produits d'une commande donnée
            testProduitsParCommande(produitService, ligneCommandeService, cmd1);
            
            // Test 4 : Afficher les produits dont le prix > 100 DH
            testProduitsPrixSuperieur(produitService);
            
            // Test 5 : Afficher toutes les commandes
            testAfficherToutesLesCommandes(commandeService);
            
        } catch (Exception e) {
            System.err.println("Erreur lors de l'exécution des tests : " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Fermer la SessionFactory
            HibernateUtil.shutdown();
        }
    }
    
    /**
     * Test 1 : Afficher la liste des produits par catégorie
     */
    private static void testProduitsParCategorie(ProduitService produitService, Categorie categorie) {
        System.out.println("--- Test 1 : Produits par catégorie ---");
        System.out.println("Catégorie : " + categorie.getLibelle() + "\n");
        
        List<Produit> produits = produitService.findByCategorie(categorie);
        if (produits != null && !produits.isEmpty()) {
            System.out.println("Liste des produits :");
            System.out.printf("%-15s %-15s%n", "Référence", "Prix");
            System.out.println("--------------------------------");
            for (Produit p : produits) {
                System.out.printf("%-15s %-15s%n", p.getReference(), p.getPrix() + " DH");
            }
        } else {
            System.out.println("Aucun produit trouvé pour cette catégorie.");
        }
        System.out.println();
    }
    
    /**
     * Test 2 : Afficher les produits commandés entre deux dates
     */
    private static void testProduitsCommandesEntreDates(ProduitService produitService) {
        try {
            System.out.println("--- Test 2 : Produits commandés entre deux dates ---");
            Date dateDebut = dateFormat.parse("01/03/2013");
            Date dateFin = dateFormat.parse("31/03/2013");
            System.out.println("Période : " + dateFormat.format(dateDebut) + " - " + dateFormat.format(dateFin) + "\n");
            
            List<Produit> produits = produitService.findProduitsCommandesEntreDates(dateDebut, dateFin);
            if (produits != null && !produits.isEmpty()) {
                System.out.println("Liste des produits commandés :");
                System.out.printf("%-15s %-15s %-20s%n", "Référence", "Prix", "Catégorie");
                System.out.println("----------------------------------------------------");
                for (Produit p : produits) {
                    System.out.printf("%-15s %-15s %-20s%n", 
                        p.getReference(), 
                        p.getPrix() + " DH", 
                        p.getCategorie().getLibelle());
                }
            } else {
                System.out.println("Aucun produit commandé dans cette période.");
            }
            System.out.println();
        } catch (Exception e) {
            System.err.println("Erreur lors du test : " + e.getMessage());
        }
    }
    
    /**
     * Test 3 : Afficher les produits d'une commande donnée
     */
    private static void testProduitsParCommande(ProduitService produitService, 
                                                 LigneCommandeService ligneCommandeService, 
                                                 Commande commande) {
        System.out.println("--- Test 3 : Produits d'une commande donnée ---");
        System.out.println("Commande : " + commande.getId() + " — Date : " + dateFormat.format(commande.getDate()) + "\n");
        
        List<LigneCommande> lignesCommande = ligneCommandeService.findByCommandeId(commande.getId());
        if (lignesCommande != null && !lignesCommande.isEmpty()) {
            System.out.println("Liste des produits :");
            System.out.printf("%-15s %-15s %-15s%n", "Référence", "Prix", "Quantité");
            System.out.println("-----------------------------------------------");
            for (LigneCommande lc : lignesCommande) {
                Produit p = lc.getProduit();
                System.out.printf("%-15s %-15s %-15d%n", 
                    p.getReference(), 
                    p.getPrix() + " DH", 
                    lc.getQuantite());
            }
        } else {
            System.out.println("Aucun produit trouvé pour cette commande.");
        }
        System.out.println();
    }
    
    /**
     * Test 4 : Afficher les produits dont le prix > 100 DH (requête nommée)
     */
    private static void testProduitsPrixSuperieur(ProduitService produitService) {
        System.out.println("--- Test 4 : Produits avec prix > 100 DH (Requête nommée) ---\n");
        
        List<Produit> produits = produitService.findProduitsAvecPrixSuperieur(100.0);
        if (produits != null && !produits.isEmpty()) {
            System.out.println("Liste des produits :");
            System.out.printf("%-15s %-15s %-20s%n", "Référence", "Prix", "Catégorie");
            System.out.println("----------------------------------------------------");
            for (Produit p : produits) {
                System.out.printf("%-15s %-15s %-20s%n", 
                    p.getReference(), 
                    p.getPrix() + " DH", 
                    p.getCategorie().getLibelle());
            }
        } else {
            System.out.println("Aucun produit avec un prix supérieur à 100 DH.");
        }
        System.out.println();
    }
    
    /**
     * Test 5 : Afficher toutes les commandes
     */
    private static void testAfficherToutesLesCommandes(CommandeService commandeService) {
        System.out.println("--- Test 5 : Toutes les commandes ---\n");
        
        List<Commande> commandes = commandeService.findAll();
        if (commandes != null && !commandes.isEmpty()) {
            System.out.println("Liste des commandes :");
            System.out.printf("%-10s %-20s%n", "ID", "Date");
            System.out.println("--------------------------------");
            for (Commande c : commandes) {
                System.out.printf("%-10d %-20s%n", 
                    c.getId(), 
                    dateFormat.format(c.getDate()));
            }
        } else {
            System.out.println("Aucune commande trouvée.");
        }
        System.out.println();
    }
}

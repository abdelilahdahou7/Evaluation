package ma.projet.test;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.beans.MariagePK;
import ma.projet.service.FemmeService;
import ma.projet.service.HommeService;
import ma.projet.service.MariageService;
import ma.projet.util.HibernateUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * Programme de test pour l'application de gestion de l'état civil
 */
public class TestGestionCivil {
    
    private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    
    public static void main(String[] args) {
        try {
            // Initialiser les services
            FemmeService femmeService = new FemmeService();
            HommeService hommeService = new HommeService();
            MariageService mariageService = new MariageService();
            
            System.out.println("=== PROGRAMME DE TEST - GESTION DE L'ÉTAT CIVIL ===\n");
            
            // 1. Créer 10 femmes et 5 hommes
            System.out.println("1. Création de 10 femmes et 5 hommes...");
            creerPersonnes(femmeService, hommeService);
            System.out.println("✓ Personnes créées avec succès\n");
            
            // 2. Afficher la liste des femmes
            System.out.println("2. Liste de toutes les femmes :");
            afficherListeFemmes(femmeService);
            System.out.println();
            
            // 3. Afficher la femme la plus âgée
            System.out.println("3. Femme la plus âgée :");
            afficherFemmeLaPlusAgee(femmeService);
            System.out.println();
            
            // Créer des mariages pour les tests
            System.out.println("Création des mariages pour les tests...");
            creerMariages(hommeService, femmeService, mariageService);
            System.out.println("✓ Mariages créés avec succès\n");
            
            // 4. Afficher les épouses d'un homme donné
            System.out.println("4. Épouses d'un homme entre deux dates :");
            afficherEpousesHomme(hommeService);
            System.out.println();
            
            // 5. Afficher le nombre d'enfants d'une femme entre deux dates
            System.out.println("5. Nombre d'enfants d'une femme entre deux dates :");
            afficherNombreEnfantsFemme(femmeService);
            System.out.println();
            
            // 6. Afficher les femmes mariées deux fois ou plus
            System.out.println("6. Femmes mariées deux fois ou plus :");
            afficherFemmesMarieesDeuxFois(femmeService);
            System.out.println();
            
            // 7. Afficher les hommes mariés à quatre femmes entre deux dates
            System.out.println("7. Nombre d'hommes mariés à quatre femmes entre deux dates :");
            afficherHommesQuatreFemmes(hommeService);
            System.out.println();
            
            // 8. Afficher les mariages d'un homme avec tous les détails
            System.out.println("8. Mariages d'un homme avec tous les détails :");
            afficherDetailsMariagesHomme(hommeService);
            System.out.println();
            
            System.out.println("=== FIN DU PROGRAMME DE TEST ===");
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Fermer la SessionFactory
            HibernateUtil.shutdown();
        }
    }
    
    /**
     * Créer 10 femmes et 5 hommes
     */
    private static void creerPersonnes(FemmeService femmeService, HommeService hommeService) throws ParseException {
        // Créer 10 femmes
        femmeService.create(new Femme("RAMI", "SALIMA", "0661234567", "Casablanca", sdf.parse("15/03/1970")));
        femmeService.create(new Femme("ALI", "AMAL", "0662345678", "Rabat", sdf.parse("20/06/1975")));
        femmeService.create(new Femme("ALAOUI", "WAFA", "0663456789", "Fès", sdf.parse("10/09/1980")));
        femmeService.create(new Femme("ALAMI", "KARIMA", "0664567890", "Marrakech", sdf.parse("25/12/1968")));
        femmeService.create(new Femme("BENNANI", "FATIMA", "0665678901", "Tanger", sdf.parse("05/01/1985")));
        femmeService.create(new Femme("IDRISSI", "LAILA", "0666789012", "Agadir", sdf.parse("18/07/1978")));
        femmeService.create(new Femme("TAZI", "SAMIRA", "0667890123", "Meknès", sdf.parse("30/04/1982")));
        femmeService.create(new Femme("FASSI", "NADIA", "0668901234", "Oujda", sdf.parse("12/11/1976")));
        femmeService.create(new Femme("BERRADA", "ZINEB", "0669012345", "Tétouan", sdf.parse("22/02/1988")));
        femmeService.create(new Femme("KETTANI", "HOUDA", "0660123456", "Kenitra", sdf.parse("08/08/1990")));
        
        // Créer 5 hommes
        hommeService.create(new Homme("SAFI", "SAID", "0671234567", "Casablanca", sdf.parse("10/05/1965")));
        hommeService.create(new Homme("BENJELLOUN", "AHMED", "0672345678", "Rabat", sdf.parse("15/08/1970")));
        hommeService.create(new Homme("CHRAIBI", "YOUSSEF", "0673456789", "Fès", sdf.parse("20/03/1968")));
        hommeService.create(new Homme("LAHLOU", "KARIM", "0674567890", "Marrakech", sdf.parse("25/11/1972")));
        hommeService.create(new Homme("MANSOURI", "OMAR", "0675678901", "Tanger", sdf.parse("30/06/1975")));
    }
    
    /**
     * Créer des mariages pour les tests
     */
    private static void creerMariages(HommeService hommeService, FemmeService femmeService, 
                                     MariageService mariageService) throws ParseException {
        // Récupérer les personnes
        List<Homme> hommes = hommeService.findAll();
        List<Femme> femmes = femmeService.findAll();
        
        if (hommes.isEmpty() || femmes.isEmpty()) {
            System.out.println("Erreur: Aucune personne trouvée!");
            return;
        }
        
        // Homme 1 (SAFI SAID) - 4 mariages
        Homme homme1 = hommes.get(0);
        
        // Mariage échoué avec KARIMA ALAMI
        MariagePK pk1 = new MariagePK(homme1.getId(), femmes.get(3).getId(), sdf.parse("03/09/1989"));
        Mariage m1 = new Mariage(pk1, homme1, femmes.get(3), sdf.parse("03/09/1990"), 0);
        mariageService.create(m1);
        
        // Mariage en cours avec SALIMA RAMI
        MariagePK pk2 = new MariagePK(homme1.getId(), femmes.get(0).getId(), sdf.parse("03/09/1990"));
        Mariage m2 = new Mariage(pk2, homme1, femmes.get(0), null, 4);
        mariageService.create(m2);
        
        // Mariage en cours avec AMAL ALI
        MariagePK pk3 = new MariagePK(homme1.getId(), femmes.get(1).getId(), sdf.parse("03/09/1995"));
        Mariage m3 = new Mariage(pk3, homme1, femmes.get(1), null, 2);
        mariageService.create(m3);
        
        // Mariage en cours avec WAFA ALAOUI
        MariagePK pk4 = new MariagePK(homme1.getId(), femmes.get(2).getId(), sdf.parse("04/11/2000"));
        Mariage m4 = new Mariage(pk4, homme1, femmes.get(2), null, 3);
        mariageService.create(m4);
        
        // Homme 2 - quelques mariages
        if (hommes.size() > 1) {
            Homme homme2 = hommes.get(1);
            
            MariagePK pk5 = new MariagePK(homme2.getId(), femmes.get(4).getId(), sdf.parse("15/05/1992"));
            Mariage m5 = new Mariage(pk5, homme2, femmes.get(4), null, 3);
            mariageService.create(m5);
            
            MariagePK pk6 = new MariagePK(homme2.getId(), femmes.get(5).getId(), sdf.parse("20/08/1998"));
            Mariage m6 = new Mariage(pk6, homme2, femmes.get(5), null, 2);
            mariageService.create(m6);
        }
        
        // Créer des mariages multiples pour une femme (pour tester femmes mariées 2 fois)
        if (hommes.size() > 2 && femmes.size() > 6) {
            Homme homme3 = hommes.get(2);
            
            // Premier mariage de SAMIRA TAZI (échoué)
            MariagePK pk7 = new MariagePK(homme3.getId(), femmes.get(6).getId(), sdf.parse("10/06/1995"));
            Mariage m7 = new Mariage(pk7, homme3, femmes.get(6), sdf.parse("15/12/2000"), 1);
            mariageService.create(m7);
            
            // Deuxième mariage de SAMIRA TAZI (en cours)
            if (hommes.size() > 3) {
                Homme homme4 = hommes.get(3);
                MariagePK pk8 = new MariagePK(homme4.getId(), femmes.get(6).getId(), sdf.parse("20/01/2002"));
                Mariage m8 = new Mariage(pk8, homme4, femmes.get(6), null, 2);
                mariageService.create(m8);
            }
        }
    }
    
    /**
     * Afficher la liste de toutes les femmes
     */
    private static void afficherListeFemmes(FemmeService femmeService) {
        List<Femme> femmes = femmeService.findAll();
        if (femmes != null && !femmes.isEmpty()) {
            for (Femme f : femmes) {
                System.out.printf("- %s %s (née le %tF) - %s%n", 
                    f.getPrenom(), f.getNom(), f.getDateNaissance(), f.getAdresse());
            }
        } else {
            System.out.println("Aucune femme trouvée.");
        }
    }
    
    /**
     * Afficher la femme la plus âgée
     */
    private static void afficherFemmeLaPlusAgee(FemmeService femmeService) {
        Femme femme = femmeService.getFemmeLaPlusAgee();
        if (femme != null) {
            System.out.printf("La femme la plus âgée est : %s %s (née le %tF)%n",
                femme.getPrenom(), femme.getNom(), femme.getDateNaissance());
        } else {
            System.out.println("Aucune femme trouvée.");
        }
    }
    
    /**
     * Afficher les épouses d'un homme entre deux dates
     */
    private static void afficherEpousesHomme(HommeService hommeService) throws ParseException {
        List<Homme> hommes = hommeService.findAll();
        if (hommes != null && !hommes.isEmpty()) {
            Homme homme = hommes.get(0);
            Date dateDebut = sdf.parse("01/01/1990");
            Date dateFin = sdf.parse("31/12/2000");
            
            System.out.printf("Épouses de %s %s entre %tF et %tF :%n", 
                homme.getPrenom(), homme.getNom(), dateDebut, dateFin);
            
            List<Femme> epouses = hommeService.getEpousesEntreDeuxDates(homme.getId(), dateDebut, dateFin);
            if (epouses != null && !epouses.isEmpty()) {
                for (Femme f : epouses) {
                    System.out.printf("  - %s %s%n", f.getPrenom(), f.getNom());
                }
            } else {
                System.out.println("  Aucune épouse trouvée pour cette période.");
            }
        }
    }
    
    /**
     * Afficher le nombre d'enfants d'une femme entre deux dates
     */
    private static void afficherNombreEnfantsFemme(FemmeService femmeService) throws ParseException {
        List<Femme> femmes = femmeService.findAll();
        if (femmes != null && !femmes.isEmpty()) {
            Femme femme = femmes.get(0);
            Date dateDebut = sdf.parse("01/01/1990");
            Date dateFin = sdf.parse("31/12/2000");
            
            int nbrEnfants = femmeService.getNombreEnfantsEntreDeuxDates(
                femme.getId(), dateDebut, dateFin);
            
            System.out.printf("%s %s a eu %d enfant(s) entre %tF et %tF%n",
                femme.getPrenom(), femme.getNom(), nbrEnfants, dateDebut, dateFin);
        }
    }
    
    /**
     * Afficher les femmes mariées deux fois ou plus
     */
    private static void afficherFemmesMarieesDeuxFois(FemmeService femmeService) {
        List<Femme> femmes = femmeService.getFemmesMarieesDeuxFoisOuPlus();
        if (femmes != null && !femmes.isEmpty()) {
            System.out.println("Femmes mariées au moins deux fois :");
            for (Femme f : femmes) {
                System.out.printf("  - %s %s (nombre de mariages: %d)%n", 
                    f.getPrenom(), f.getNom(), f.getMariages().size());
            }
        } else {
            System.out.println("Aucune femme mariée deux fois ou plus.");
        }
    }
    
    /**
     * Afficher le nombre d'hommes mariés à quatre femmes entre deux dates
     */
    private static void afficherHommesQuatreFemmes(HommeService hommeService) throws ParseException {
        Date dateDebut = sdf.parse("01/01/1989");
        Date dateFin = sdf.parse("31/12/2005");
        
        long nombre = hommeService.getNombreHommesMariesCriteria(dateDebut, dateFin);
        System.out.printf("Nombre d'hommes mariés à 4 femmes entre %tF et %tF : %d%n",
            dateDebut, dateFin, nombre);
    }
    
    /**
     * Afficher les mariages d'un homme avec tous les détails
     */
    private static void afficherDetailsMariagesHomme(HommeService hommeService) {
        List<Homme> hommes = hommeService.findAll();
        if (hommes != null && !hommes.isEmpty()) {
            Homme homme = hommes.get(0);
            System.out.println("Détails des mariages de " + homme.getPrenom() + " " + homme.getNom() + " :");
            System.out.println("─────────────────────────────────────────────────────");
            hommeService.afficherMariagesHomme(homme.getId());
        }
    }
}

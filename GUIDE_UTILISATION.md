# Guide d'Utilisation - Application de Gestion de Projets

## 🚀 Démarrage Rapide

### Prérequis

1. **Java 17 ou supérieur** installé
2. **MySQL 8.0 ou supérieur** installé et démarré
3. **Maven 3.6+** installé

### Étape 1 : Configuration de la Base de Données

#### Option A : Création automatique (Recommandé)
L'application créera automatiquement la base de données au premier lancement.

#### Option B : Création manuelle
```bash
mysql -u root -p < database-schema.sql
```

### Étape 2 : Configuration de la Connexion

Modifiez `src/main/resources/application.properties` :

```properties
hibernate.connection.username=root
hibernate.connection.password=votre_mot_de_passe
```

### Étape 3 : Compilation

```bash
mvn clean install
```

### Étape 4 : Exécution des Tests

#### Test complet de l'application
```bash
mvn exec:java -Dexec.mainClass="ma.projet.test.TestApplication"
```

#### Test des opérations CRUD
```bash
mvn exec:java -Dexec.mainClass="ma.projet.test.TestCRUD"
```

## 📚 Utilisation des Services

### Service Employé

```java
EmployeService employeService = new EmployeService();

// Créer un employé
Employe employe = new Employe("ALAMI", "Ahmed", "0612345678");
employeService.create(employe);

// Afficher les tâches d'un employé
employeService.afficherEmployeAvecTaches(1);

// Afficher les projets gérés par un employé
employeService.afficherProjetsGeres(1);

// Récupérer tous les employés
List<Employe> employes = employeService.findAll();
```

### Service Projet

```java
ProjetService projetService = new ProjetService();

// Créer un projet
Projet projet = new Projet("Gestion de stock", new Date(), null, chef);
projetService.create(projet);

// Afficher les tâches planifiées
List<Tache> taches = projetService.getTachesPlanifiees(1);

// Afficher les tâches réalisées avec format spécifique
projetService.afficherProjetAvecTachesRealisees(1);

// Récupérer tous les projets
List<Projet> projets = projetService.findAll();
```

### Service Tâche

```java
TacheService tacheService = new TacheService();

// Créer une tâche
Tache tache = new Tache("Analyse", dateDebut, dateFin, 800.0, projet);
tacheService.create(tache);

// Afficher les tâches > 1000 DH
tacheService.afficherTachesPrixSuperieur1000();

// Afficher les tâches réalisées entre deux dates
Date debut = sdf.parse("01/03/2013");
Date fin = sdf.parse("30/04/2013");
tacheService.afficherTachesRealiseesPeriode(debut, fin);

// Récupérer toutes les tâches
List<Tache> taches = tacheService.findAll();
```

### Service EmployeTache

```java
EmployeTacheService etService = new EmployeTacheService();

// Affecter une tâche à un employé
EmployeTache et = new EmployeTache(employe, tache, dateDebut, dateFin);
etService.create(et);

// Récupérer les tâches d'un employé
List<EmployeTache> tachesEmploye = etService.findByEmploye(1);

// Récupérer les employés d'une tâche
List<EmployeTache> employesTache = etService.findByTache(1);
```

## 📊 Exemples de Sorties

### Affichage d'un projet avec ses tâches réalisées

```
Projet : 4 — Nom : Gestion de stock — Date début : Mon Jan 14 00:00:00 CET 2013

Liste des tâches :
Num    Nom                    Date Début Réelle    Date Fin Réelle
-----------------------------------------------------------
12     Analyse                Sun Feb 10 00:00:00 CET 2013    Wed Feb 20 00:00:00 CET 2013
13     Conception             Sun Mar 10 00:00:00 CET 2013    Fri Mar 15 00:00:00 CET 2013
14     Développement          Wed Apr 10 00:00:00 CEST 2013   Thu Apr 25 00:00:00 CEST 2013
```

### Affichage des tâches > 1000 DH

```
=== Tâches avec prix supérieur à 1000 DH ===
ID    Nom                    Prix            Projet
---------------------------------------------------------------
2     Conception             1200.00 DH      Gestion de stock
3     Développement          2500.00 DH      Gestion de stock
5     Analyse des besoins    1500.00 DH      Application mobile
6     Design UI/UX           1800.00 DH      Application mobile
7     Développement Backend  3500.00 DH      Application mobile
```

### Affichage des tâches d'un employé

```
=== Employé : ALAMI Ahmed ===

Tâches réalisées :
ID    Nom                    Date Début        Date Fin          Projet
-------------------------------------------------------------------------
1     Analyse                10/02/2013        20/02/2013        Gestion de stock
2     Conception             10/03/2013        15/03/2013        Gestion de stock
```

## 🔧 Opérations CRUD

### Créer (Create)

```java
// Créer un employé
Employe emp = new Employe("NOM", "Prenom", "0600000000");
boolean success = employeService.create(emp);
```

### Lire (Read)

```java
// Par ID
Employe emp = employeService.findById(1);

// Tous les enregistrements
List<Employe> employes = employeService.findAll();
```

### Mettre à jour (Update)

```java
Employe emp = employeService.findById(1);
emp.setTelephone("0611111111");
boolean success = employeService.update(emp);
```

### Supprimer (Delete)

```java
Employe emp = employeService.findById(1);
boolean success = employeService.delete(emp);
```

## 🎯 Cas d'Usage Typiques

### Cas 1 : Créer un nouveau projet avec ses tâches

```java
// 1. Créer le chef de projet
Employe chef = new Employe("ALAMI", "Ahmed", "0612345678");
employeService.create(chef);

// 2. Créer le projet
Projet projet = new Projet("Nouveau Projet", new Date(), null, chef);
projetService.create(projet);

// 3. Créer les tâches
Tache tache1 = new Tache("Analyse", dateDebut, dateFin, 1000.0, projet);
Tache tache2 = new Tache("Développement", dateDebut2, dateFin2, 2500.0, projet);
tacheService.create(tache1);
tacheService.create(tache2);
```

### Cas 2 : Affecter des employés à des tâches

```java
// 1. Récupérer l'employé et la tâche
Employe employe = employeService.findById(1);
Tache tache = tacheService.findById(1);

// 2. Créer l'affectation avec dates réelles
EmployeTache et = new EmployeTache(employe, tache, 
    new Date(), // Date début réelle
    null        // Date fin réelle (null = en cours)
);
employeTacheService.create(et);

// 3. Marquer la tâche comme terminée
et.setDateFinReelle(new Date());
employeTacheService.update(et);
```

### Cas 3 : Calculer les coûts d'un projet

```java
// Récupérer toutes les tâches d'un projet
List<Tache> taches = projetService.getTachesPlanifiees(projetId);

// Calculer le coût total
double coutTotal = 0;
for (Tache tache : taches) {
    coutTotal += tache.getPrix();
}

System.out.println("Coût total du projet : " + coutTotal + " DH");
```

### Cas 4 : Générer un rapport mensuel

```java
// Définir la période
SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
Date debut = sdf.parse("01/03/2013");
Date fin = sdf.parse("31/03/2013");

// Récupérer les tâches réalisées dans la période
tacheService.afficherTachesRealiseesPeriode(debut, fin);
```

## ⚠️ Points d'Attention

### Gestion des Transactions

Toutes les opérations d'écriture (create, update, delete) sont encapsulées dans des transactions. En cas d'erreur, un rollback automatique est effectué.

### Chargement Lazy

Les collections (tâches d'un projet, projets d'un employé) sont chargées en mode lazy. Assurez-vous que la session Hibernate est ouverte lors de l'accès à ces collections.

### Clé Composite

La table `EmployeTache` utilise une clé composite (employeId, tacheId). Utilisez `findByCompositeKey(employeId, tacheId)` au lieu de `findById()`.

### Fermeture de la SessionFactory

N'oubliez pas de fermer la SessionFactory à la fin de votre application :

```java
HibernateUtil.shutdown();
```

## 🐛 Résolution de Problèmes

### Erreur : "Access denied for user"
- Vérifiez les identifiants dans `application.properties`
- Assurez-vous que MySQL est démarré

### Erreur : "Table doesn't exist"
- Vérifiez que `hibernate.hbm2ddl.auto=update` est dans `application.properties`
- Ou exécutez manuellement `database-schema.sql`

### Erreur : "LazyInitializationException"
- La session Hibernate est fermée lors de l'accès à une collection lazy
- Utilisez les méthodes des services qui gèrent correctement les sessions

### Performances lentes
- Vérifiez les index dans la base de données
- Utilisez le chargement eager pour les relations fréquemment accédées
- Activez le cache de second niveau Hibernate si nécessaire

## 📞 Support

Pour toute question ou problème, consultez :
- Le fichier `README.md` pour la documentation complète
- Les classes de test pour des exemples d'utilisation
- Les commentaires dans le code source

---

**Bonne utilisation de l'application !** 🎉

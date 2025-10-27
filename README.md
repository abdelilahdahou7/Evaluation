# Application de Gestion de Projets

Application Java utilisant Hibernate pour gérer le temps passé par les employés sur les projets et calculer les coûts.

## 📋 Structure du Projet

```
application-de-gestion-de-projets/
├── src/main/java/
│   └── ma/projet/
│       ├── classes/          # Entités JPA
│       │   ├── Projet.java
│       │   ├── Tache.java
│       │   ├── Employe.java
│       │   ├── EmployeTache.java
│       │   └── EmployeTachePK.java
│       ├── dao/              # Interface DAO
│       │   └── IDao.java
│       ├── service/          # Services métier
│       │   ├── ProjetService.java
│       │   ├── TacheService.java
│       │   ├── EmployeService.java
│       │   └── EmployeTacheService.java
│       ├── util/             # Utilitaires
│       │   └── HibernateUtil.java
│       └── test/             # Classes de test
│           ├── TestApplication.java
│           └── TestCRUD.java
└── src/main/resources/
    └── application.properties
```

## 🚀 Fonctionnalités

### 1. Gestion des Employés
- ✅ Créer, modifier, supprimer des employés
- ✅ Afficher la liste des tâches réalisées par un employé
- ✅ Afficher la liste des projets gérés par un employé

### 2. Gestion des Projets
- ✅ Créer, modifier, supprimer des projets
- ✅ Afficher la liste des tâches planifiées pour un projet
- ✅ Afficher la liste des tâches réalisées avec leurs vraies dates

### 3. Gestion des Tâches
- ✅ Créer, modifier, supprimer des tâches
- ✅ Afficher les tâches dont le prix est supérieur à 1000 DH (requête nommée)
- ✅ Afficher les tâches réalisées entre deux dates précises

### 4. Suivi du Temps
- ✅ Associer des employés aux tâches avec dates réelles
- ✅ Calculer les coûts par projet
- ✅ Suivre l'avancement des tâches

## 🛠️ Technologies Utilisées

- **Java 24**
- **Hibernate 6.4.4** (ORM)
- **MySQL 8.3.0** (Base de données)
- **JPA 3.1.0** (Persistence API)
- **Maven** (Gestion des dépendances)

## ⚙️ Configuration

### 1. Base de données MySQL

Créez une base de données MySQL (elle sera créée automatiquement si elle n'existe pas) :

```sql
CREATE DATABASE gestion_projets;
```

### 2. Configuration de la connexion

Modifiez le fichier `src/main/resources/application.properties` :

```properties
hibernate.connection.url=jdbc:mysql://localhost:3306/gestion_projets
hibernate.connection.username=root
hibernate.connection.password=votre_mot_de_passe
```

### 3. Installation des dépendances

```bash
mvn clean install
```

## 🎯 Exécution

### Tester toutes les fonctionnalités

```bash
mvn exec:java -Dexec.mainClass="ma.projet.test.TestApplication"
```

Cette classe de test :
1. Crée des employés, projets et tâches
2. Affecte des tâches aux employés avec dates réelles
3. Teste toutes les fonctionnalités demandées

### Tester les opérations CRUD

```bash
mvn exec:java -Dexec.mainClass="ma.projet.test.TestCRUD"
```

## 📊 Modèle de Données

### Relations
- **Projet** ↔ **Tache** : One-to-Many (Un projet a plusieurs tâches)
- **Projet** ↔ **Employe** : Many-to-One (Un projet a un chef de projet)
- **Employe** ↔ **Tache** : Many-to-Many via **EmployeTache** (Un employé réalise plusieurs tâches)

### Entités

#### Projet
- `id` : Identifiant unique
- `nom` : Nom du projet
- `dateDebut` : Date de début
- `dateFin` : Date de fin
- `chefProjet` : Employé responsable

#### Tache
- `id` : Identifiant unique
- `nom` : Nom de la tâche
- `dateDebutPrevue` : Date de début planifiée
- `dateFinPrevue` : Date de fin planifiée
- `prix` : Coût de la tâche
- `projet` : Projet associé

#### Employe
- `id` : Identifiant unique
- `nom` : Nom
- `prenom` : Prénom
- `telephone` : Numéro de téléphone

#### EmployeTache
- `employe` : Employé assigné
- `tache` : Tâche assignée
- `dateDebutReelle` : Date réelle de début
- `dateFinReelle` : Date réelle de fin

## 📝 Exemples d'Utilisation

### Créer un projet

```java
ProjetService projetService = new ProjetService();
Employe chef = employeService.findById(1);
Projet projet = new Projet("Gestion de stock", new Date(), null, chef);
projetService.create(projet);
```

### Afficher les tâches d'un projet

```java
projetService.afficherProjetAvecTachesRealisees(4);
```

Sortie :
```
Projet : 4 — Nom : Gestion de stock — Date début : 14 Janvier 2013

Liste des tâches :
Num    Nom              Date Début Réelle    Date Fin Réelle
12     Analyse          10/02/2013           20/02/2013
13     Conception       10/03/2013           15/03/2013
14     Développement    10/04/2013           25/04/2013
```

### Afficher les tâches > 1000 DH

```java
TacheService tacheService = new TacheService();
tacheService.afficherTachesPrixSuperieur1000();
```

### Afficher les tâches d'un employé

```java
EmployeService employeService = new EmployeService();
employeService.afficherEmployeAvecTaches(1);
```

## 🏗️ Architecture en Couches

### Couche Persistance (`ma.projet.classes`)
Contient les entités JPA annotées représentant le modèle de données.

### Couche DAO (`ma.projet.dao`)
Interface générique `IDao<T>` définissant les opérations CRUD de base.

### Couche Service (`ma.projet.service`)
Implémente la logique métier et les opérations spécifiques :
- `ProjetService` : Gestion des projets
- `TacheService` : Gestion des tâches
- `EmployeService` : Gestion des employés
- `EmployeTacheService` : Gestion des affectations

### Couche Utilitaire (`ma.projet.util`)
`HibernateUtil` : Gestion de la SessionFactory Hibernate (Singleton)

### Couche Test (`ma.projet.test`)
Classes de test pour valider les fonctionnalités.

## 🔍 Requêtes Nommées

L'application utilise des requêtes nommées JPA pour optimiser les performances :

- `Tache.findByPrixSuperieur` : Tâches avec prix > montant
- `EmployeTache.findByDateRange` : Tâches réalisées dans une période
- `EmployeTache.findByEmploye` : Tâches d'un employé
- `EmployeTache.findByTache` : Employés d'une tâche

## 📌 Notes Importantes

1. **Séparation des couches** : Architecture claire avec séparation persistance/service/test
2. **Transactions** : Toutes les opérations d'écriture utilisent des transactions
3. **Gestion des ressources** : Utilisation de try-with-resources pour les sessions
4. **Relations lazy** : Les collections sont chargées en lazy loading pour optimiser les performances
5. **Clé composite** : `EmployeTache` utilise une clé primaire composite

## 🐛 Dépannage

### Erreur de connexion MySQL
Vérifiez que MySQL est démarré et que les identifiants sont corrects dans `application.properties`.

### Erreur "Table doesn't exist"
Hibernate crée automatiquement les tables avec `hibernate.hbm2ddl.auto=update`.

### Problème de timezone
La connexion MySQL utilise `serverTimezone=UTC` pour éviter les problèmes de fuseau horaire.

## 👨‍💻 Auteur

Application développée pour la gestion de projets d'un bureau d'études.

## 📄 Licence

Ce projet est à usage éducatif.

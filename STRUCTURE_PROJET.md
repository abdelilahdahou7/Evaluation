# Structure Complète du Projet

## 📁 Arborescence des Fichiers

```
application-de-gestion-de-projets/
│
├── pom.xml                          # Configuration Maven avec dépendances
├── README.md                        # Documentation principale
├── GUIDE_UTILISATION.md            # Guide d'utilisation détaillé
├── STRUCTURE_PROJET.md             # Ce fichier
├── database-schema.sql             # Script SQL pour création manuelle de la BDD
├── .gitignore                      # Fichiers à ignorer par Git
│
└── src/
    ├── main/
    │   ├── java/
    │   │   └── ma/projet/
    │   │       │
    │   │       ├── classes/                    # 📦 COUCHE PERSISTANCE
    │   │       │   ├── Projet.java            # Entité Projet
    │   │       │   ├── Tache.java             # Entité Tâche
    │   │       │   ├── Employe.java           # Entité Employé
    │   │       │   ├── EmployeTache.java      # Entité relation Employé-Tâche
    │   │       │   └── EmployeTachePK.java    # Clé composite pour EmployeTache
    │   │       │
    │   │       ├── dao/                        # 📦 COUCHE DAO
    │   │       │   └── IDao.java              # Interface générique CRUD
    │   │       │
    │   │       ├── service/                    # 📦 COUCHE SERVICE (Logique métier)
    │   │       │   ├── ProjetService.java     # Service gestion des projets
    │   │       │   ├── TacheService.java      # Service gestion des tâches
    │   │       │   ├── EmployeService.java    # Service gestion des employés
    │   │       │   └── EmployeTacheService.java # Service gestion affectations
    │   │       │
    │   │       ├── util/                       # 📦 COUCHE UTILITAIRE
    │   │       │   └── HibernateUtil.java     # Gestion SessionFactory Hibernate
    │   │       │
    │   │       └── test/                       # 📦 COUCHE TEST
    │   │           ├── TestApplication.java   # Tests complets des fonctionnalités
    │   │           └── TestCRUD.java          # Tests des opérations CRUD
    │   │
    │   └── resources/
    │       └── application.properties          # Configuration Hibernate/MySQL
    │
    └── test/
        └── java/                               # Tests unitaires (à ajouter si besoin)
```

## 📊 Détail des Classes

### 🗂️ Couche Persistance (`ma.projet.classes`)

#### Projet.java
- **Rôle** : Représente un projet
- **Attributs** : id, nom, dateDebut, dateFin, chefProjet
- **Relations** :
  - OneToMany avec Tache
  - ManyToOne avec Employe (chef de projet)
- **Requêtes nommées** : Projet.findAll, Projet.findById

#### Tache.java
- **Rôle** : Représente une tâche d'un projet
- **Attributs** : id, nom, dateDebutPrevue, dateFinPrevue, prix, projet
- **Relations** :
  - ManyToOne avec Projet
  - OneToMany avec EmployeTache
- **Requêtes nommées** : 
  - Tache.findAll
  - Tache.findById
  - Tache.findByPrixSuperieur (prix > montant)

#### Employe.java
- **Rôle** : Représente un employé
- **Attributs** : id, nom, prenom, telephone
- **Relations** :
  - OneToMany avec Projet (projets gérés)
  - OneToMany avec EmployeTache
- **Requêtes nommées** : Employe.findAll, Employe.findById

#### EmployeTache.java
- **Rôle** : Relation Many-to-Many entre Employe et Tache avec dates réelles
- **Attributs** : employe, tache, dateDebutReelle, dateFinReelle
- **Clé primaire** : Composite (employeId, tacheId)
- **Requêtes nommées** :
  - EmployeTache.findAll
  - EmployeTache.findByEmploye
  - EmployeTache.findByTache
  - EmployeTache.findByDateRange

#### EmployeTachePK.java
- **Rôle** : Clé primaire composite pour EmployeTache
- **Attributs** : employeId, tacheId
- **Méthodes** : equals(), hashCode()

---

### 🔧 Couche DAO (`ma.projet.dao`)

#### IDao.java
- **Rôle** : Interface générique définissant les opérations CRUD
- **Méthodes** :
  - `boolean create(T o)`
  - `boolean delete(T o)`
  - `boolean update(T o)`
  - `T findById(int id)`
  - `List<T> findAll()`

---

### 💼 Couche Service (`ma.projet.service`)

#### ProjetService.java
- **Implémente** : IDao<Projet>
- **Méthodes CRUD** : create, delete, update, findById, findAll
- **Méthodes métier** :
  - `getTachesPlanifiees(int projetId)` : Liste des tâches planifiées
  - `getTachesRealisees(int projetId)` : Liste des tâches réalisées
  - `afficherProjetAvecTachesRealisees(int projetId)` : Affichage formaté

#### TacheService.java
- **Implémente** : IDao<Tache>
- **Méthodes CRUD** : create, delete, update, findById, findAll
- **Méthodes métier** :
  - `getTachesPrixSuperieur(double prix)` : Tâches avec prix > montant
  - `getTachesRealiseesPeriode(Date debut, Date fin)` : Tâches dans une période
  - `afficherTachesPrixSuperieur1000()` : Affichage tâches > 1000 DH
  - `afficherTachesRealiseesPeriode(Date debut, Date fin)` : Affichage formaté

#### EmployeService.java
- **Implémente** : IDao<Employe>
- **Méthodes CRUD** : create, delete, update, findById, findAll
- **Méthodes métier** :
  - `getTachesRealisees(int employeId)` : Liste des tâches d'un employé
  - `getProjetsGeres(int employeId)` : Liste des projets gérés
  - `afficherEmployeAvecTaches(int employeId)` : Affichage formaté
  - `afficherProjetsGeres(int employeId)` : Affichage formaté

#### EmployeTacheService.java
- **Implémente** : IDao<EmployeTache>
- **Méthodes CRUD** : create, delete, update, findAll
- **Méthodes spécifiques** :
  - `findByCompositeKey(int employeId, int tacheId)` : Recherche par clé composite
  - `findByEmploye(int employeId)` : Tâches d'un employé
  - `findByTache(int tacheId)` : Employés d'une tâche

---

### ⚙️ Couche Utilitaire (`ma.projet.util`)

#### HibernateUtil.java
- **Rôle** : Gestion de la SessionFactory Hibernate (Singleton)
- **Méthodes** :
  - `getSessionFactory()` : Retourne l'instance unique de SessionFactory
  - `shutdown()` : Ferme la SessionFactory
- **Configuration** : Charge les propriétés depuis application.properties

---

### 🧪 Couche Test (`ma.projet.test`)

#### TestApplication.java
- **Rôle** : Tests complets de toutes les fonctionnalités
- **Tests effectués** :
  1. Création d'employés, projets, tâches
  2. Affectation des tâches aux employés
  3. Affichage des tâches réalisées par un employé
  4. Affichage des projets gérés par un employé
  5. Affichage des tâches planifiées d'un projet
  6. Affichage des tâches réalisées d'un projet (format demandé)
  7. Affichage des tâches > 1000 DH
  8. Affichage des tâches réalisées entre deux dates
  9. Liste de tous les projets
  10. Liste de tous les employés

#### TestCRUD.java
- **Rôle** : Tests unitaires des opérations CRUD
- **Tests effectués** :
  - testEmployeCRUD() : Create, Read, Update, Delete d'un employé
  - testProjetCRUD() : Create, Read, Update, Delete d'un projet
  - testTacheCRUD() : Create, Read, Update, Delete d'une tâche

---

## 🔗 Relations entre Entités

```
┌─────────────┐         ┌─────────────┐
│   Employe   │◄────────│   Projet    │
│             │ 1     * │             │
└──────┬──────┘         └──────┬──────┘
       │                       │
       │ *                     │ 1
       │                       │
       │                       │ *
       │                ┌──────▼──────┐
       │                │    Tache    │
       │                │             │
       │                └──────┬──────┘
       │                       │
       │ *                     │ *
       │                       │
       │    ┌──────────────────┘
       │    │
       └────▼────────┐
       │EmployeTache │
       │   (dates    │
       │   réelles)  │
       └─────────────┘
```

### Légende
- **1** : Un
- **\*** : Plusieurs
- **◄** : Relation

### Description des Relations

1. **Employe ↔ Projet** (Many-to-One)
   - Un employé peut gérer plusieurs projets (chef de projet)
   - Un projet a un seul chef de projet

2. **Projet ↔ Tache** (One-to-Many)
   - Un projet contient plusieurs tâches
   - Une tâche appartient à un seul projet

3. **Employe ↔ Tache** (Many-to-Many via EmployeTache)
   - Un employé peut réaliser plusieurs tâches
   - Une tâche peut être réalisée par plusieurs employés
   - La table EmployeTache stocke les dates réelles de réalisation

---

## 📋 Fonctionnalités Implémentées

### ✅ Fonctionnalités de Base (CRUD)
- [x] Créer, modifier, supprimer des employés
- [x] Créer, modifier, supprimer des projets
- [x] Créer, modifier, supprimer des tâches
- [x] Créer, modifier, supprimer des affectations employé-tâche

### ✅ Fonctionnalités Métier - EmployeService
- [x] Afficher la liste des tâches réalisées par un employé
- [x] Afficher la liste des projets gérés par un employé

### ✅ Fonctionnalités Métier - ProjetService
- [x] Afficher la liste des tâches planifiées pour un projet
- [x] Afficher la liste des tâches réalisées avec leurs vraies dates
- [x] Format d'affichage spécifique demandé

### ✅ Fonctionnalités Métier - TacheService
- [x] Afficher les tâches dont le prix est supérieur à 1000 DH (requête nommée)
- [x] Afficher les tâches réalisées entre deux dates précises

### ✅ Tests
- [x] Programme de test complet (TestApplication)
- [x] Tests CRUD unitaires (TestCRUD)

---

## 🛠️ Technologies et Patterns Utilisés

### Technologies
- **Java 24** : Langage de programmation
- **Hibernate 6.4.4** : ORM (Object-Relational Mapping)
- **JPA 3.1.0** : Java Persistence API
- **MySQL 8.3.0** : Base de données relationnelle
- **Maven** : Gestion des dépendances et build

### Design Patterns
- **DAO Pattern** : Interface IDao pour abstraction de l'accès aux données
- **Service Layer Pattern** : Séparation de la logique métier
- **Singleton Pattern** : HibernateUtil pour la SessionFactory
- **Repository Pattern** : Services implémentant IDao

### Bonnes Pratiques
- ✅ Séparation en couches (Persistance, DAO, Service, Test)
- ✅ Gestion des transactions avec rollback automatique
- ✅ Try-with-resources pour la gestion des sessions
- ✅ Requêtes nommées pour optimisation
- ✅ Lazy loading pour les collections
- ✅ Commentaires et documentation du code
- ✅ Tests complets des fonctionnalités

---

## 📝 Configuration Requise

### Fichier pom.xml
- Hibernate Core 6.4.4
- MySQL Connector 8.3.0
- JPA API 3.1.0
- SLF4J Simple 2.0.12

### Fichier application.properties
```properties
hibernate.connection.driver_class=com.mysql.cj.jdbc.Driver
hibernate.connection.url=jdbc:mysql://localhost:3306/gestion_projets
hibernate.connection.username=root
hibernate.connection.password=
hibernate.dialect=org.hibernate.dialect.MySQLDialect
hibernate.hbm2ddl.auto=update
hibernate.show_sql=true
hibernate.format_sql=true
```

---

## 🎯 Points Clés du Projet

1. **Architecture en couches** : Séparation claire des responsabilités
2. **Gestion des relations** : Utilisation correcte des annotations JPA
3. **Clé composite** : EmployeTache avec clé primaire composite
4. **Requêtes nommées** : Optimisation des requêtes fréquentes
5. **Gestion des transactions** : Rollback automatique en cas d'erreur
6. **Tests complets** : Validation de toutes les fonctionnalités
7. **Documentation** : README, guide d'utilisation, commentaires dans le code

---

## 📊 Statistiques du Projet

- **Nombre de classes** : 13
- **Nombre d'entités** : 4 (Projet, Tache, Employe, EmployeTache)
- **Nombre de services** : 4 (ProjetService, TacheService, EmployeService, EmployeTacheService)
- **Nombre de tests** : 2 (TestApplication, TestCRUD)
- **Lignes de code** : ~2000+ lignes
- **Requêtes nommées** : 11

---

**Projet développé selon les spécifications pour la gestion de projets d'un bureau d'études** 🎓

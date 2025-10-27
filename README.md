# Application de Gestion de Stock

## Description
Application complète de gestion de stock pour un magasin de produits informatiques, développée avec Java et Hibernate. L'application suit une architecture en couches (Persistance, Service, Test) et permet de gérer les produits, catégories, commandes et lignes de commandes.

## Architecture du Projet

### Structure des Packages
```
ma.projet
├── classes/          # Entités JPA/Hibernate
│   ├── Categorie.java
│   ├── Produit.java
│   ├── Commande.java
│   └── LigneCommande.java
├── dao/              # Interfaces DAO
│   └── IDao.java
├── service/          # Services métiers
│   ├── CategorieService.java
│   ├── ProduitService.java
│   ├── CommandeService.java
│   └── LigneCommandeService.java
├── util/             # Classes utilitaires
│   └── HibernateUtil.java
└── test/             # Classes de test
    └── TestGestionStock.java
```

## Technologies Utilisées
- **Java 24**
- **Hibernate 6.2.7** (ORM)
- **MySQL 8.0** (Base de données)
- **JPA 3.1** (API de persistance)
- **Maven** (Gestion des dépendances)

## Fonctionnalités Implémentées

### 1. Opérations CRUD de Base
- Créer, lire, mettre à jour et supprimer des entités
- Interface générique `IDao<T>` pour toutes les entités

### 2. Fonctionnalités Spécifiques

#### ProduitService
- ✅ **findByCategorie()** : Afficher la liste des produits par catégorie
- ✅ **findProduitsCommandesEntreDates()** : Afficher les produits commandés entre deux dates
- ✅ **findProduitsParCommande()** : Afficher les produits d'une commande donnée
- ✅ **findProduitsAvecPrixSuperieur()** : Afficher les produits dont le prix > 100 DH (requête nommée)

#### LigneCommandeService
- ✅ **findByCommandeId()** : Récupérer les lignes de commande d'une commande spécifique

## Configuration

### Base de Données
Modifiez le fichier `src/main/resources/application.properties` :

```properties
hibernate.connection.url=jdbc:mysql://localhost:3306/gestion_stock?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
hibernate.connection.username=root
hibernate.connection.password=votre_mot_de_passe
```

### Prérequis
1. **Java JDK 24** ou supérieur
2. **MySQL Server** installé et en cours d'exécution
3. **Maven** pour la gestion des dépendances

## Installation et Exécution

### 1. Cloner le Projet
```bash
git clone <url-du-repo>
cd gestion-de-stock
```

### 2. Configurer la Base de Données
- Démarrez MySQL Server
- La base de données `gestion_stock` sera créée automatiquement au premier lancement

### 3. Compiler le Projet
```bash
mvn clean install
```

### 4. Exécuter les Tests
```bash
mvn exec:java -Dexec.mainClass="ma.projet.test.TestGestionStock"
```

Ou depuis votre IDE, exécutez directement la classe `TestGestionStock.java`

## Modèle de Données

### Relations entre Entités
- **Categorie** ↔ **Produit** : One-to-Many
- **Produit** ↔ **LigneCommande** : One-to-Many
- **Commande** ↔ **LigneCommande** : One-to-Many

### Schéma de Base de Données
```
categorie
├── id (PK)
├── code
└── libelle

produit
├── id (PK)
├── reference (UNIQUE)
├── prix
└── categorie_id (FK)

commande
├── id (PK)
└── date

ligne_commande
├── id (PK)
├── quantite
├── commande_id (FK)
└── produit_id (FK)
```

## Exemple de Sortie

```
=== INITIALISATION DES DONNÉES ===

✓ Catégories créées
✓ Produits créés
✓ Commandes créées
✓ Lignes de commande créées

=== TESTS DES FONCTIONNALITÉS ===

--- Test 1 : Produits par catégorie ---
Catégorie : Ordinateurs

Liste des produits :
Référence       Prix           
--------------------------------
ES12            120.0 DH       
ZR85            100.0 DH       

--- Test 3 : Produits d'une commande donnée ---
Commande : 4 — Date : 14/03/2013

Liste des produits :
Référence       Prix            Quantité       
-----------------------------------------------
ES12            120.0 DH        7              
ZR85            100.0 DH        14             
EE85            200.0 DH        5              
```

## Points Importants

### Annotations JPA Utilisées
- `@Entity` : Marque une classe comme entité JPA
- `@Table` : Spécifie le nom de la table
- `@Id` : Identifie la clé primaire
- `@GeneratedValue` : Génération automatique de l'ID
- `@Column` : Configuration des colonnes
- `@ManyToOne` / `@OneToMany` : Relations entre entités
- `@NamedQuery` : Requête nommée pour les produits avec prix > 100 DH

### Gestion des Transactions
Toutes les opérations d'écriture (create, update, delete) sont encapsulées dans des transactions avec gestion des rollbacks en cas d'erreur.

### Bonnes Pratiques Implémentées
- ✅ Architecture en couches claire
- ✅ Séparation des responsabilités (DAO, Service, Test)
- ✅ Gestion des exceptions et des erreurs
- ✅ Utilisation de try-with-resources pour les sessions
- ✅ Commentaires et documentation du code
- ✅ Requêtes HQL pour les opérations complexes
- ✅ Utilisation de requêtes nommées

## Auteur
Projet réalisé dans le cadre de l'exercice de gestion de stock avec Hibernate.

## Licence
Ce projet est à usage éducatif.

# Architecture de l'Application

## Vue d'ensemble

L'application suit une architecture en couches (Layered Architecture) qui sépare clairement les responsabilités :

```
┌─────────────────────────────────────────────┐
│         Couche Présentation/Test            │
│         (ma.projet.test)                    │
│  - TestGestionStock                         │
└─────────────────┬───────────────────────────┘
                  │
┌─────────────────▼───────────────────────────┐
│         Couche Service/Métier               │
│         (ma.projet.service)                 │
│  - CategorieService                         │
│  - ProduitService                           │
│  - CommandeService                          │
│  - LigneCommandeService                     │
└─────────────────┬───────────────────────────┘
                  │
┌─────────────────▼───────────────────────────┐
│         Couche DAO                          │
│         (ma.projet.dao)                     │
│  - IDao<T> (interface générique)            │
└─────────────────┬───────────────────────────┘
                  │
┌─────────────────▼───────────────────────────┐
│         Couche Persistance                  │
│         (ma.projet.classes)                 │
│  - Categorie                                │
│  - Produit                                  │
│  - Commande                                 │
│  - LigneCommande                            │
└─────────────────┬───────────────────────────┘
                  │
┌─────────────────▼───────────────────────────┐
│         Couche Utilitaire                   │
│         (ma.projet.util)                    │
│  - HibernateUtil                            │
└─────────────────┬───────────────────────────┘
                  │
┌─────────────────▼───────────────────────────┐
│         Base de Données MySQL               │
│         (gestion_stock)                     │
└─────────────────────────────────────────────┘
```

## Diagramme de Classes

### Entités

```
┌─────────────────────┐
│     Categorie       │
├─────────────────────┤
│ - id: int           │
│ - code: String      │
│ - libelle: String   │
│ - produits: List    │
└─────────────────────┘
          │
          │ 1
          │
          │ *
┌─────────────────────┐
│      Produit        │
├─────────────────────┤
│ - id: int           │
│ - reference: String │
│ - prix: double      │
│ - categorie: Cat.   │
│ - lignesCmd: List   │
└─────────────────────┘
          │
          │ 1
          │
          │ *
┌─────────────────────┐
│  LigneCommande      │
├─────────────────────┤
│ - id: int           │
│ - quantite: int     │
│ - commande: Cmd     │
│ - produit: Produit  │
└─────────────────────┘
          │
          │ *
          │
          │ 1
┌─────────────────────┐
│     Commande        │
├─────────────────────┤
│ - id: int           │
│ - date: Date        │
│ - lignesCmd: List   │
└─────────────────────┘
```

## Relations entre Entités

### 1. Categorie ↔ Produit (One-to-Many)
- Une catégorie peut contenir plusieurs produits
- Un produit appartient à une seule catégorie
- Relation bidirectionnelle avec cascade

### 2. Produit ↔ LigneCommande (One-to-Many)
- Un produit peut être dans plusieurs lignes de commande
- Une ligne de commande concerne un seul produit
- Relation bidirectionnelle

### 3. Commande ↔ LigneCommande (One-to-Many)
- Une commande contient plusieurs lignes de commande
- Une ligne de commande appartient à une seule commande
- Relation bidirectionnelle avec cascade

## Patterns Utilisés

### 1. DAO Pattern (Data Access Object)
```
Interface IDao<T>
    ↑
    │ implements
    │
Services (CategorieService, ProduitService, etc.)
```

**Avantages** :
- Abstraction de l'accès aux données
- Facilite les tests unitaires
- Permet de changer facilement la source de données

### 2. Generic Programming
```java
public interface IDao<T> {
    boolean create(T o);
    boolean update(T o);
    boolean delete(T o);
    T findById(int id);
    List<T> findAll();
}
```

**Avantages** :
- Réutilisation du code
- Type-safety
- Moins de duplication

### 3. Singleton Pattern (HibernateUtil)
```java
private static SessionFactory sessionFactory;

public static SessionFactory getSessionFactory() {
    if (sessionFactory == null) {
        // Initialisation unique
    }
    return sessionFactory;
}
```

**Avantages** :
- Une seule instance de SessionFactory
- Économie de ressources
- Point d'accès global

## Flux de Données

### Exemple : Créer un Produit

```
1. Test/Présentation
   └─> produitService.create(produit)

2. Service
   └─> Ouvre une Session Hibernate
   └─> Démarre une Transaction
   └─> session.persist(produit)
   └─> Commit la Transaction
   └─> Ferme la Session

3. Hibernate
   └─> Génère le SQL INSERT
   └─> Exécute la requête

4. Base de Données
   └─> Insère l'enregistrement
   └─> Retourne l'ID généré
```

### Exemple : Requête Complexe

```
1. Test/Présentation
   └─> produitService.findProduitsCommandesEntreDates(debut, fin)

2. Service
   └─> Ouvre une Session
   └─> Crée une Query HQL avec JOINs
   └─> Exécute la requête
   └─> Retourne List<Produit>

3. Hibernate
   └─> Traduit HQL en SQL
   └─> Exécute les JOINs nécessaires
   └─> Mappe les résultats vers les objets

4. Base de Données
   └─> Exécute le SELECT avec JOINs
   └─> Retourne les résultats
```

## Gestion des Transactions

### Principe ACID
- **Atomicity** : Tout ou rien
- **Consistency** : État cohérent
- **Isolation** : Transactions isolées
- **Durability** : Changements permanents

### Implémentation
```java
Transaction transaction = null;
try (Session session = HibernateUtil.getSessionFactory().openSession()) {
    transaction = session.beginTransaction();
    // Opérations
    transaction.commit();
} catch (Exception e) {
    if (transaction != null) {
        transaction.rollback();  // Annule en cas d'erreur
    }
}
```

## Requêtes HQL vs SQL

### HQL (Hibernate Query Language)
```java
// Orienté objet
"SELECT p FROM Produit p WHERE p.categorie = :categorie"
```

### SQL Équivalent
```sql
-- Orienté tables
SELECT * FROM produit WHERE categorie_id = ?
```

**Avantages HQL** :
- Indépendant de la base de données
- Travaille avec des objets, pas des tables
- Gestion automatique des jointures
- Type-safe avec les entités

## Optimisations

### 1. Fetch Strategy
```java
@ManyToOne(fetch = FetchType.EAGER)  // Chargement immédiat
@OneToMany(fetch = FetchType.LAZY)   // Chargement à la demande
```

### 2. Cascade Operations
```java
@OneToMany(cascade = CascadeType.ALL)
// Les opérations se propagent aux entités liées
```

### 3. Index Database
```sql
INDEX idx_reference (reference)
INDEX idx_prix (prix)
INDEX idx_date (date)
```

### 4. Connection Pooling (C3P0)
```properties
hibernate.c3p0.min_size=5
hibernate.c3p0.max_size=20
```

## Sécurité

### 1. Prévention SQL Injection
```java
// ✓ Bon : Paramètres nommés
query.setParameter("prix", prix);

// ✗ Mauvais : Concaténation
"WHERE prix > " + prix  // Vulnérable !
```

### 2. Gestion des Erreurs
- Try-catch sur toutes les opérations
- Rollback automatique en cas d'erreur
- Messages d'erreur informatifs

### 3. Validation des Données
```java
@Column(nullable = false)
@Column(unique = true)
```

## Évolutivité

### Ajout d'une Nouvelle Entité

1. Créer la classe entité dans `ma.projet.classes`
2. Ajouter les annotations JPA
3. Créer le service dans `ma.projet.service`
4. Implémenter `IDao<NouvelleEntite>`
5. Ajouter l'entité dans `HibernateUtil`
6. Créer les tests

### Ajout d'une Méthode Métier

1. Ajouter la méthode dans le service approprié
2. Utiliser HQL pour les requêtes complexes
3. Gérer les transactions correctement
4. Créer un test pour valider

## Bonnes Pratiques Appliquées

✅ **Séparation des préoccupations** : Chaque couche a sa responsabilité  
✅ **DRY (Don't Repeat Yourself)** : Interface générique IDao  
✅ **SOLID Principles** : Single Responsibility, Open/Closed  
✅ **Try-with-resources** : Gestion automatique des ressources  
✅ **Named Queries** : Requêtes réutilisables et optimisées  
✅ **Cascade Operations** : Gestion automatique des relations  
✅ **Error Handling** : Gestion robuste des erreurs  
✅ **Documentation** : Code commenté et documenté  

## Conclusion

Cette architecture offre :
- **Maintenabilité** : Code organisé et modulaire
- **Extensibilité** : Facile d'ajouter de nouvelles fonctionnalités
- **Testabilité** : Chaque couche peut être testée indépendamment
- **Performance** : Optimisations Hibernate et base de données
- **Robustesse** : Gestion des erreurs et transactions

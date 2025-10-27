# Structure Complète du Projet

## 📁 Arborescence des Fichiers

```
gestion-de-civil/
│
├── pom.xml                          # Configuration Maven avec dépendances
├── README.md                        # Documentation principale
├── GUIDE_DEMARRAGE.md              # Guide de démarrage rapide
├── STRUCTURE_PROJET.md             # Ce fichier
├── database_setup.sql              # Script SQL optionnel
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── ma/projet/
│   │   │       │
│   │   │       ├── beans/          # COUCHE PERSISTANCE - Entités JPA
│   │   │       │   ├── Personne.java       # Classe abstraite parente
│   │   │       │   ├── Homme.java          # Entité Homme
│   │   │       │   ├── Femme.java          # Entité Femme (avec @NamedQuery)
│   │   │       │   ├── Mariage.java        # Entité Mariage
│   │   │       │   └── MariagePK.java      # Clé composite pour Mariage
│   │   │       │
│   │   │       ├── dao/            # COUCHE DAO - Interface générique
│   │   │       │   └── IDao.java           # Interface CRUD générique
│   │   │       │
│   │   │       ├── service/        # COUCHE SERVICE - Logique métier
│   │   │       │   ├── HommeService.java   # Service pour les hommes
│   │   │       │   ├── FemmeService.java   # Service pour les femmes
│   │   │       │   └── MariageService.java # Service pour les mariages
│   │   │       │
│   │   │       ├── util/           # COUCHE UTILITAIRE
│   │   │       │   └── HibernateUtil.java  # Gestion SessionFactory
│   │   │       │
│   │   │       └── test/           # PROGRAMMES DE TEST
│   │   │           └── TestGestionCivil.java # Programme principal de test
│   │   │
│   │   └── resources/
│   │       └── hibernate.cfg.xml   # Configuration Hibernate
│   │
│   └── test/
│       └── java/                   # Tests unitaires (à implémenter)
│
└── target/                         # Fichiers compilés (généré par Maven)
```

## 🎯 Détail des Composants

### 1. Couche Persistance (beans/)

#### Personne.java
- **Type** : Classe abstraite avec @Entity et @Inheritance
- **Stratégie** : JOINED (tables séparées pour Homme et Femme)
- **Attributs** : id, nom, prenom, telephone, adresse, dateNaissance
- **Annotations** : @Id, @GeneratedValue, @Column, @Temporal

#### Homme.java
- **Hérite de** : Personne
- **Relations** : @OneToMany avec Mariage
- **Fetch** : EAGER (charge les mariages automatiquement)

#### Femme.java
- **Hérite de** : Personne
- **Relations** : @OneToMany avec Mariage
- **Requête nommée** : @NamedQuery pour trouver femmes mariées 2+ fois
- **Fetch** : EAGER

#### Mariage.java
- **Clé primaire** : Composite (@EmbeddedId)
- **Relations** : @ManyToOne avec Homme et Femme
- **Attributs** : dateFin (nullable), nbrEnfants
- **Contraintes** : insertable=false, updatable=false sur les jointures

#### MariagePK.java
- **Type** : @Embeddable, implements Serializable
- **Attributs** : homme (int), femme (int), dateDebut (Date)
- **Méthodes** : equals() et hashCode() implémentés

### 2. Couche DAO (dao/)

#### IDao.java
- **Type** : Interface générique `IDao<T>`
- **Méthodes** :
  - `boolean create(T o)` - Créer une entité
  - `boolean update(T o)` - Mettre à jour
  - `boolean delete(T o)` - Supprimer
  - `T findById(int id)` - Trouver par ID
  - `List<T> findAll()` - Récupérer toutes les entités

### 3. Couche Service (service/)

#### HommeService.java
**Implémente** : `IDao<Homme>`

**Méthodes CRUD** :
- create(), update(), delete(), findById(), findAll()

**Méthodes métier** :
- `getEpousesEntreDeuxDates(hommeId, dateDebut, dateFin)`
  - Technologie : HQL
  - Retourne : List<Femme>
  
- `getMariagesAvecDetails(hommeId)`
  - Technologie : HQL
  - Retourne : List<Mariage>
  
- `getNombreHommesMariesCriteria(dateDebut, dateFin)`
  - Technologie : API Criteria
  - Retourne : long (nombre d'hommes mariés à 4 femmes)
  
- `afficherMariagesHomme(hommeId)`
  - Affichage formaté des mariages (en cours et échoués)

#### FemmeService.java
**Implémente** : `IDao<Femme>`

**Méthodes CRUD** :
- create(), update(), delete(), findById(), findAll()

**Méthodes métier** :
- `getNombreEnfantsEntreDeuxDates(femmeId, dateDebut, dateFin)`
  - Technologie : Requête SQL Native
  - Retourne : int
  
- `getFemmesMarieesDeuxFoisOuPlus()`
  - Technologie : Named Query
  - Retourne : List<Femme>
  
- `getFemmeLaPlusAgee()`
  - Technologie : HQL avec ORDER BY
  - Retourne : Femme

#### MariageService.java
**Implémente** : `IDao<Mariage>`

**Méthodes** :
- create(), update(), delete(), findAll()
- `findById(MariagePK id)` - Version surchargée pour clé composite

### 4. Couche Utilitaire (util/)

#### HibernateUtil.java
- **Pattern** : Singleton
- **Responsabilité** : Gestion de la SessionFactory
- **Méthodes** :
  - `getSessionFactory()` - Retourne la SessionFactory
  - `shutdown()` - Ferme la SessionFactory

### 5. Configuration (resources/)

#### hibernate.cfg.xml
**Propriétés de connexion** :
- Driver : com.mysql.cj.jdbc.Driver
- URL : jdbc:mysql://localhost:3306/gestion_civil
- Credentials : root / (vide par défaut)

**Propriétés Hibernate** :
- Dialect : MySQLDialect
- show_sql : true (affiche les requêtes SQL)
- format_sql : true (formate les requêtes)
- hbm2ddl.auto : update (génère/met à jour le schéma)

**Mappings** :
- Toutes les entités sont déclarées

### 6. Tests (test/)

#### TestGestionCivil.java
**Programme complet qui teste** :

1. Création de 10 femmes et 5 hommes
2. Affichage de la liste des femmes
3. Affichage de la femme la plus âgée
4. Création de mariages (en cours et échoués)
5. Affichage des épouses d'un homme entre dates
6. Calcul du nombre d'enfants d'une femme
7. Liste des femmes mariées 2+ fois
8. Nombre d'hommes mariés à 4 femmes (Criteria)
9. Affichage détaillé des mariages d'un homme

**Format de sortie** :
```
Nom : SAFI SAID

Mariages En Cours :
Femme : SALIMA RAMI Date Début : 1990-09-03 Nbr Enfants : 4
Femme : AMAL ALI Date Début : 1995-09-03 Nbr Enfants : 2
Femme : WAFA ALAOUI Date Début : 2000-11-04 Nbr Enfants : 3

Mariages échoués :
Femme : KARIMA ALAMI Date Début : 1989-09-03 Date Fin : 1990-09-03 Nbr Enfants : 0
```

## 🔄 Flux de Données

```
[TestGestionCivil]
       ↓
[Services (Homme/Femme/Mariage)]
       ↓
[HibernateUtil] → [SessionFactory]
       ↓
[Hibernate/JPA]
       ↓
[MySQL Database]
```

## 📊 Schéma de Base de Données Généré

```sql
personne
├── id (PK, AUTO_INCREMENT)
├── nom
├── prenom
├── telephone
├── adresse
└── date_naissance

homme
└── id (PK, FK → personne.id)

femme
└── id (PK, FK → personne.id)

mariage
├── homme (PK, FK → homme.id)
├── femme (PK, FK → femme.id)
├── date_debut (PK)
├── date_fin (nullable)
└── nbr_enfants
```

## 🎓 Technologies et Concepts Utilisés

### JPA/Hibernate
- ✅ Annotations JPA (@Entity, @Id, @ManyToOne, etc.)
- ✅ Héritage JOINED
- ✅ Clé composite (@EmbeddedId)
- ✅ Relations bidirectionnelles
- ✅ Cascade et Fetch strategies

### Types de Requêtes
- ✅ **HQL** (Hibernate Query Language)
- ✅ **SQL Native** (requêtes SQL brutes)
- ✅ **Named Queries** (@NamedQuery)
- ✅ **Criteria API** (requêtes typées)

### Patterns de Conception
- ✅ **DAO Pattern** (Data Access Object)
- ✅ **Service Layer Pattern**
- ✅ **Singleton Pattern** (HibernateUtil)
- ✅ **Generic Interface** (IDao<T>)

### Bonnes Pratiques
- ✅ Try-with-resources pour les sessions
- ✅ Gestion des transactions
- ✅ Rollback en cas d'erreur
- ✅ Séparation des couches
- ✅ Code commenté et documenté

## 📦 Dépendances Maven

```xml
- hibernate-core : 6.4.4.Final
- mysql-connector-j : 8.3.0
- jakarta.persistence-api : 3.1.0
- jakarta.xml.bind-api : 4.0.1
```

## 🚀 Commandes Utiles

```bash
# Compiler
mvn clean compile

# Exécuter les tests
mvn exec:java -Dexec.mainClass="ma.projet.test.TestGestionCivil"

# Nettoyer le projet
mvn clean

# Installer les dépendances
mvn install

# Voir l'arbre des dépendances
mvn dependency:tree
```

## 📝 Points Clés de l'Architecture

1. **Séparation des responsabilités** : Chaque couche a un rôle précis
2. **Réutilisabilité** : Interface IDao générique
3. **Maintenabilité** : Code structuré et commenté
4. **Extensibilité** : Facile d'ajouter de nouvelles entités/services
5. **Testabilité** : Programme de test complet fourni

## ✨ Fonctionnalités Avancées Implémentées

- 🔹 Requêtes avec paramètres et dates
- 🔹 Agrégations (COUNT, SUM)
- 🔹 Jointures complexes
- 🔹 Groupement et HAVING
- 🔹 Sous-requêtes
- 🔹 Tri et limitation de résultats
- 🔹 Gestion des relations Many-to-One
- 🔹 Clés composites

---

**Note** : Cette structure respecte entièrement les exigences de l'exercice 3 et implémente toutes les fonctionnalités demandées.

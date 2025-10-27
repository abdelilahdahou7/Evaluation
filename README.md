# Application de Gestion de l'État Civil

Application Java pour gérer les citoyens et leurs relations matrimoniales dans une province, développée avec Hibernate/JPA et MySQL.

## 📋 Description

Cette application permet de :
- Enregistrer des hommes et des femmes
- Gérer les mariages entre personnes
- Suivre le nombre d'enfants par mariage
- Effectuer des requêtes complexes sur les données

## 🏗️ Architecture du Projet

Le projet suit une architecture en couches :

```
gestion-de-civil/
├── src/main/java/ma/projet/
│   ├── beans/          # Entités JPA
│   │   ├── Personne.java
│   │   ├── Homme.java
│   │   ├── Femme.java
│   │   ├── Mariage.java
│   │   └── MariagePK.java
│   ├── dao/            # Interface DAO
│   │   └── IDao.java
│   ├── service/        # Services métier
│   │   ├── HommeService.java
│   │   ├── FemmeService.java
│   │   └── MariageService.java
│   ├── util/           # Utilitaires
│   │   └── HibernateUtil.java
│   └── test/           # Tests
│       └── TestGestionCivil.java
└── src/main/resources/
    └── hibernate.cfg.xml
```

## 🔧 Technologies Utilisées

- **Java 24**
- **Hibernate 6.4.4** - ORM pour la persistance
- **MySQL 8.3** - Base de données
- **JPA (Jakarta Persistence)** - API de persistance
- **Maven** - Gestion des dépendances

## 📦 Entités

### Personne (Classe abstraite)
- Classe parente pour Homme et Femme
- Attributs : id, nom, prenom, telephone, adresse, dateNaissance

### Homme
- Hérite de Personne
- Relation OneToMany avec Mariage

### Femme
- Hérite de Personne
- Relation OneToMany avec Mariage
- Contient une requête nommée pour trouver les femmes mariées 2+ fois

### Mariage
- Clé composite (MariagePK) : homme, femme, dateDebut
- Attributs : dateFin, nbrEnfants
- Relations ManyToOne avec Homme et Femme

## 🚀 Installation et Configuration

### Prérequis
- JDK 24 ou supérieur
- MySQL 8.0 ou supérieur
- Maven 3.6 ou supérieur

### Configuration de la Base de Données

1. Créer la base de données MySQL :
```sql
CREATE DATABASE gestion_civil;
```

2. Configurer les paramètres de connexion dans `src/main/resources/hibernate.cfg.xml` :
```xml
<property name="hibernate.connection.url">jdbc:mysql://localhost:3306/gestion_civil</property>
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">VOTRE_MOT_DE_PASSE</property>
```

3. Le schéma de la base de données sera généré automatiquement par Hibernate (hbm2ddl.auto=update)

### Compilation et Exécution

```bash
# Compiler le projet
mvn clean compile

# Exécuter le programme de test
mvn exec:java -Dexec.mainClass="ma.projet.test.TestGestionCivil"
```

## 📊 Fonctionnalités Implémentées

### Services Homme (HommeService)

1. **getEpousesEntreDeuxDates(hommeId, dateDebut, dateFin)**
   - Retourne les épouses d'un homme entre deux dates
   - Utilise HQL

2. **getMariagesAvecDetails(hommeId)**
   - Affiche tous les mariages d'un homme avec détails complets
   - Inclut : femme, dates, nombre d'enfants

3. **getNombreHommesMariesCriteria(dateDebut, dateFin)**
   - Utilise l'API Criteria
   - Compte les hommes mariés à 4 femmes entre deux dates

4. **afficherMariagesHomme(hommeId)**
   - Affiche les mariages en cours et échoués
   - Format d'affichage structuré

### Services Femme (FemmeService)

1. **getNombreEnfantsEntreDeuxDates(femmeId, dateDebut, dateFin)**
   - Requête SQL native
   - Calcule le nombre total d'enfants d'une femme

2. **getFemmesMarieesDeuxFoisOuPlus()**
   - Utilise une requête nommée (@NamedQuery)
   - Retourne les femmes mariées au moins 2 fois

3. **getFemmeLaPlusAgee()**
   - Trouve la femme la plus âgée dans la base

### Services Mariage (MariageService)

- CRUD complet pour les mariages
- Gestion de la clé composite

## 🧪 Programme de Test

Le programme `TestGestionCivil.java` effectue les opérations suivantes :

1. ✅ Créer 10 femmes et 5 hommes
2. ✅ Afficher la liste des femmes
3. ✅ Afficher la femme la plus âgée
4. ✅ Créer des mariages de test
5. ✅ Afficher les épouses d'un homme entre deux dates
6. ✅ Afficher le nombre d'enfants d'une femme entre deux dates
7. ✅ Afficher les femmes mariées deux fois ou plus
8. ✅ Afficher le nombre d'hommes mariés à 4 femmes entre deux dates
9. ✅ Afficher les mariages d'un homme avec tous les détails

### Exemple de Sortie

```
Nom : SAFI SAID

Mariages En Cours :
Femme : SALIMA RAMI Date Début : 1990-09-03 Nbr Enfants : 4
Femme : AMAL ALI Date Début : 1995-09-03 Nbr Enfants : 2
Femme : WAFA ALAOUI Date Début : 2000-11-04 Nbr Enfants : 3

Mariages échoués :
Femme : KARIMA ALAMI Date Début : 1989-09-03 Date Fin : 1990-09-03 Nbr Enfants : 0
```

## 🔍 Requêtes Avancées Utilisées

### 1. Requête HQL (HommeService)
```java
String hql = "SELECT m.femme FROM Mariage m WHERE m.homme.id = :hommeId 
              AND m.id.dateDebut BETWEEN :dateDebut AND :dateFin";
```

### 2. Requête SQL Native (FemmeService)
```java
String sql = "SELECT SUM(m.nbr_enfants) FROM mariage m 
              WHERE m.femme = :femmeId 
              AND m.date_debut BETWEEN :dateDebut AND :dateFin";
```

### 3. Requête Nommée (Femme Entity)
```java
@NamedQuery(
    name = "Femme.findMarriedTwiceOrMore",
    query = "SELECT f FROM Femme f WHERE (SELECT COUNT(m) FROM Mariage m WHERE m.femme = f) >= 2"
)
```

### 4. API Criteria (HommeService)
```java
CriteriaBuilder cb = session.getCriteriaBuilder();
CriteriaQuery<Long> cq = cb.createQuery(Long.class);
Root<Homme> homme = cq.from(Homme.class);
Join<Homme, Mariage> mariages = homme.join("mariages", JoinType.LEFT);
// ... conditions et groupBy
```

## 📝 Notes Importantes

- La propriété `hibernate.hbm2ddl.auto=update` génère automatiquement le schéma
- Les relations sont configurées avec `FetchType.EAGER` pour charger les mariages
- La clé composite de Mariage nécessite une classe `MariagePK` avec `@Embeddable`
- Les requêtes SQL utilisent les noms de tables/colonnes générés par Hibernate

## 🐛 Dépannage

### Erreur de connexion MySQL
- Vérifiez que MySQL est démarré
- Vérifiez les identifiants dans `hibernate.cfg.xml`
- Assurez-vous que la base `gestion_civil` existe

### Erreur de compilation
- Vérifiez que Java 24 est installé
- Exécutez `mvn clean install` pour télécharger les dépendances

## 👨‍💻 Auteur

Projet développé dans le cadre de l'exercice 3 - Application de gestion de l'état civil

## 📄 Licence

Ce projet est à usage éducatif.

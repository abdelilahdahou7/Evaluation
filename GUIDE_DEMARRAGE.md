# Guide de Démarrage Rapide

## 🚀 Étapes pour Exécuter l'Application

### 1. Prérequis

Assurez-vous d'avoir installé :
- ✅ Java JDK 24 ou supérieur
- ✅ MySQL 8.0 ou supérieur
- ✅ Maven 3.6 ou supérieur

### 2. Configuration de MySQL

#### Démarrer MySQL
```bash
# Windows
net start MySQL80

# Linux/Mac
sudo systemctl start mysql
# ou
sudo service mysql start
```

#### Créer la base de données
```sql
mysql -u root -p
CREATE DATABASE gestion_civil;
EXIT;
```

Ou utilisez le script fourni :
```bash
mysql -u root -p < database_setup.sql
```

### 3. Configuration de l'Application

Ouvrez le fichier `src/main/resources/hibernate.cfg.xml` et modifiez si nécessaire :

```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">VOTRE_MOT_DE_PASSE</property>
```

### 4. Compilation du Projet

```bash
# Se placer dans le répertoire du projet
cd gestion-de-civil

# Nettoyer et compiler
mvn clean compile
```

### 5. Exécution du Programme de Test

```bash
# Méthode 1 : Avec Maven
mvn exec:java -Dexec.mainClass="ma.projet.test.TestGestionCivil"

# Méthode 2 : Depuis votre IDE
# Ouvrir TestGestionCivil.java et cliquer sur Run
```

## 📊 Ce que fait le Programme de Test

Le programme effectue automatiquement :

1. **Création de données** :
   - 10 femmes avec des informations complètes
   - 5 hommes avec des informations complètes
   - Plusieurs mariages (en cours et terminés)

2. **Affichage des résultats** :
   - Liste de toutes les femmes
   - La femme la plus âgée
   - Épouses d'un homme entre deux dates
   - Nombre d'enfants d'une femme
   - Femmes mariées au moins 2 fois
   - Hommes mariés à 4 femmes
   - Détails complets des mariages

3. **Démonstration des technologies** :
   - ✅ Requêtes HQL
   - ✅ Requêtes SQL natives
   - ✅ Requêtes nommées (@NamedQuery)
   - ✅ API Criteria de JPA

## 🔍 Vérification dans MySQL

Après l'exécution, vous pouvez vérifier les données :

```sql
USE gestion_civil;

-- Voir toutes les tables créées
SHOW TABLES;

-- Voir les personnes
SELECT * FROM personne;

-- Voir les hommes
SELECT * FROM homme;

-- Voir les femmes
SELECT * FROM femme;

-- Voir les mariages
SELECT * FROM mariage;

-- Requête complexe : mariages avec détails
SELECT 
    h.nom AS homme_nom,
    h.prenom AS homme_prenom,
    f.nom AS femme_nom,
    f.prenom AS femme_prenom,
    m.date_debut,
    m.date_fin,
    m.nbr_enfants
FROM mariage m
JOIN homme h ON m.homme = h.id
JOIN femme f ON m.femme = f.id
JOIN personne ph ON h.id = ph.id
JOIN personne pf ON f.id = pf.id;
```

## 🛠️ Dépannage

### Erreur : "Access denied for user"
```bash
# Vérifiez vos identifiants MySQL
mysql -u root -p
# Modifiez hibernate.cfg.xml avec le bon mot de passe
```

### Erreur : "Unknown database 'gestion_civil'"
```bash
# Créez la base de données
mysql -u root -p -e "CREATE DATABASE gestion_civil;"
```

### Erreur : "Could not create connection to database"
```bash
# Vérifiez que MySQL est démarré
# Windows
net start MySQL80

# Linux
sudo systemctl status mysql
```

### Erreur de compilation Maven
```bash
# Nettoyez et réinstallez les dépendances
mvn clean install -U
```

## 📝 Modification du Code

### Ajouter de nouvelles personnes

Éditez `TestGestionCivil.java` dans la méthode `creerPersonnes()` :

```java
femmeService.create(new Femme("NOM", "PRENOM", "0612345678", 
    "Ville", sdf.parse("01/01/1990")));
```

### Créer de nouveaux mariages

Éditez la méthode `creerMariages()` :

```java
MariagePK pk = new MariagePK(homme.getId(), femme.getId(), dateDebut);
Mariage mariage = new Mariage(pk, homme, femme, dateFin, nbrEnfants);
mariageService.create(mariage);
```

### Ajouter de nouvelles requêtes

Créez de nouvelles méthodes dans les services :

```java
// Dans HommeService.java
public List<Homme> getMaMethode() {
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        // Votre requête HQL ou Criteria
    }
}
```

## 🎯 Prochaines Étapes

1. **Explorez les services** :
   - `HommeService.java` - Requêtes sur les hommes
   - `FemmeService.java` - Requêtes sur les femmes
   - `MariageService.java` - Gestion des mariages

2. **Testez les fonctionnalités** :
   - Modifiez les dates dans le programme de test
   - Ajoutez plus de personnes et mariages
   - Créez vos propres requêtes

3. **Personnalisez l'application** :
   - Ajoutez de nouveaux attributs aux entités
   - Créez de nouvelles requêtes métier
   - Implémentez une interface utilisateur

## 📚 Ressources

- [Documentation Hibernate](https://hibernate.org/orm/documentation/)
- [JPA Specification](https://jakarta.ee/specifications/persistence/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [Maven Guide](https://maven.apache.org/guides/)

## ✅ Checklist de Vérification

Avant de demander de l'aide, vérifiez :

- [ ] MySQL est installé et démarré
- [ ] La base de données `gestion_civil` existe
- [ ] Les identifiants dans `hibernate.cfg.xml` sont corrects
- [ ] Java 24+ est installé (`java -version`)
- [ ] Maven est installé (`mvn -version`)
- [ ] Le projet compile sans erreur (`mvn clean compile`)
- [ ] Les dépendances sont téléchargées

## 💡 Conseils

- **Première exécution** : Le schéma de la base sera créé automatiquement
- **Données de test** : Elles sont recréées à chaque exécution
- **Logs SQL** : Activés par défaut pour voir les requêtes générées
- **Performance** : Utilisez `FetchType.LAZY` pour de grandes bases de données

Bon développement ! 🚀

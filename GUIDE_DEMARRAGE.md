# Guide de Démarrage Rapide

## Étape 1 : Prérequis

Assurez-vous d'avoir installé :

- **Java JDK 24** (ou version compatible)
- **MySQL Server 8.0** ou supérieur
- **Maven** (pour la gestion des dépendances)
- Un IDE Java (IntelliJ IDEA, Eclipse, VS Code, etc.)

## Étape 2 : Configuration de MySQL

1. Démarrez MySQL Server
2. Connectez-vous à MySQL :
   ```bash
   mysql -u root -p
   ```

3. (Optionnel) Créez un utilisateur dédié :
   ```sql
   CREATE USER 'gestion_stock_user'@'localhost' IDENTIFIED BY 'votre_mot_de_passe';
   GRANT ALL PRIVILEGES ON gestion_stock.* TO 'gestion_stock_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

## Étape 3 : Configuration de l'Application

1. Ouvrez le fichier `src/main/resources/application.properties`

2. Modifiez les paramètres de connexion si nécessaire :
   ```properties
   hibernate.connection.username=root
   hibernate.connection.password=votre_mot_de_passe
   ```

## Étape 4 : Compilation du Projet

Depuis la racine du projet, exécutez :

```bash
mvn clean install
```

Cette commande va :
- Télécharger toutes les dépendances nécessaires
- Compiler le code source
- Préparer le projet pour l'exécution

## Étape 5 : Exécution des Tests

### Option A : Depuis la ligne de commande

```bash
mvn exec:java -Dexec.mainClass="ma.projet.test.TestGestionStock"
```

### Option B : Depuis votre IDE

1. Ouvrez le projet dans votre IDE
2. Naviguez vers `src/main/java/ma/projet/test/TestGestionStock.java`
3. Cliquez droit sur le fichier → Run 'TestGestionStock.main()'

## Étape 6 : Vérification

Si tout fonctionne correctement, vous devriez voir :

```
=== INITIALISATION DES DONNÉES ===

✓ Catégories créées
✓ Produits créés
✓ Commandes créées
✓ Lignes de commande créées

=== TESTS DES FONCTIONNALITÉS ===

--- Test 1 : Produits par catégorie ---
...
```

## Problèmes Courants

### Erreur de connexion MySQL

**Problème** : `Communications link failure`

**Solution** :
- Vérifiez que MySQL Server est démarré
- Vérifiez le nom d'utilisateur et le mot de passe dans `application.properties`
- Vérifiez que le port 3306 est disponible

### Erreur "Access denied"

**Problème** : `Access denied for user 'root'@'localhost'`

**Solution** :
- Vérifiez le mot de passe dans `application.properties`
- Assurez-vous que l'utilisateur a les droits nécessaires

### Erreur de dépendances Maven

**Problème** : Dépendances non téléchargées

**Solution** :
```bash
mvn clean
mvn dependency:resolve
mvn install
```

## Structure des Tests

Le fichier `TestGestionStock.java` contient 5 tests principaux :

1. **Test 1** : Afficher les produits par catégorie
2. **Test 2** : Afficher les produits commandés entre deux dates
3. **Test 3** : Afficher les produits d'une commande donnée (format demandé)
4. **Test 4** : Afficher les produits avec prix > 100 DH (requête nommée)
5. **Test 5** : Afficher toutes les commandes

## Personnalisation

### Ajouter vos propres données

Modifiez la méthode `main()` dans `TestGestionStock.java` pour ajouter vos propres catégories, produits et commandes.

### Créer de nouveaux tests

Créez une nouvelle classe dans le package `ma.projet.test` et utilisez les services existants :

```java
package ma.projet.test;

import ma.projet.service.*;

public class MesTests {
    public static void main(String[] args) {
        ProduitService produitService = new ProduitService();
        // Votre code ici
    }
}
```

## Commandes Maven Utiles

```bash
# Nettoyer le projet
mvn clean

# Compiler
mvn compile

# Exécuter les tests
mvn test

# Créer un package JAR
mvn package

# Installer dans le repository local
mvn install
```

## Support

Pour toute question ou problème, consultez :
- Le fichier `README.md` pour plus de détails
- La documentation Hibernate : https://hibernate.org/orm/documentation/
- La documentation MySQL : https://dev.mysql.com/doc/

## Prochaines Étapes

Une fois que vous avez exécuté les tests avec succès :

1. Explorez les différentes méthodes des services
2. Créez vos propres requêtes personnalisées
3. Ajoutez de nouvelles fonctionnalités selon vos besoins
4. Testez différents scénarios métier

Bon développement ! 🚀

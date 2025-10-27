-- Script de création de la base de données pour l'application de gestion de l'état civil
-- Ce script est optionnel car Hibernate génère automatiquement le schéma

-- Créer la base de données
CREATE DATABASE IF NOT EXISTS gestion_civil CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE gestion_civil;

-- Note: Les tables seront créées automatiquement par Hibernate avec la configuration hbm2ddl.auto=update
-- Voici la structure attendue pour référence :

/*
Table: personne
- id (INT, PRIMARY KEY, AUTO_INCREMENT)
- nom (VARCHAR(255), NOT NULL)
- prenom (VARCHAR(255), NOT NULL)
- telephone (VARCHAR(255), NOT NULL)
- adresse (VARCHAR(255), NOT NULL)
- date_naissance (DATE, NOT NULL)

Table: homme
- id (INT, PRIMARY KEY, FOREIGN KEY -> personne.id)

Table: femme
- id (INT, PRIMARY KEY, FOREIGN KEY -> personne.id)

Table: mariage
- homme (INT, PRIMARY KEY, FOREIGN KEY -> homme.id)
- femme (INT, PRIMARY KEY, FOREIGN KEY -> femme.id)
- date_debut (DATE, PRIMARY KEY)
- date_fin (DATE, NULL)
- nbr_enfants (INT, NOT NULL, DEFAULT 0)
*/

-- Vérifier que la base de données a été créée
SELECT 'Base de données gestion_civil créée avec succès!' AS message;

-- Script SQL pour créer la base de données gestion_stock
-- Ce script est optionnel car Hibernate peut créer automatiquement les tables

-- Créer la base de données
CREATE DATABASE IF NOT EXISTS gestion_stock 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

USE gestion_stock;

-- Table categorie
CREATE TABLE IF NOT EXISTS categorie (
    id INT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(100) NOT NULL,
    libelle VARCHAR(200) NOT NULL,
    INDEX idx_code (code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table produit
CREATE TABLE IF NOT EXISTS produit (
    id INT AUTO_INCREMENT PRIMARY KEY,
    reference VARCHAR(50) NOT NULL UNIQUE,
    prix DOUBLE NOT NULL,
    categorie_id INT NOT NULL,
    FOREIGN KEY (categorie_id) REFERENCES categorie(id) ON DELETE CASCADE,
    INDEX idx_reference (reference),
    INDEX idx_prix (prix)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table commande
CREATE TABLE IF NOT EXISTS commande (
    id INT AUTO_INCREMENT PRIMARY KEY,
    date DATE NOT NULL,
    INDEX idx_date (date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table ligne_commande
CREATE TABLE IF NOT EXISTS ligne_commande (
    id INT AUTO_INCREMENT PRIMARY KEY,
    quantite INT NOT NULL,
    commande_id INT NOT NULL,
    produit_id INT NOT NULL,
    FOREIGN KEY (commande_id) REFERENCES commande(id) ON DELETE CASCADE,
    FOREIGN KEY (produit_id) REFERENCES produit(id) ON DELETE CASCADE,
    INDEX idx_commande (commande_id),
    INDEX idx_produit (produit_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Données de test (optionnel)
-- Vous pouvez décommenter ces lignes pour insérer des données de test

/*
-- Insertion de catégories
INSERT INTO categorie (code, libelle) VALUES 
('ORD', 'Ordinateurs'),
('ACC', 'Accessoires'),
('PER', 'Périphériques');

-- Insertion de produits
INSERT INTO produit (reference, prix, categorie_id) VALUES 
('ES12', 120.0, 1),
('ZR85', 100.0, 1),
('EE85', 200.0, 2),
('MX45', 85.0, 2),
('KL90', 150.0, 3),
('OP78', 95.0, 3);

-- Insertion de commandes
INSERT INTO commande (date) VALUES 
('2013-03-14'),
('2013-03-20'),
('2013-03-25');

-- Insertion de lignes de commande
INSERT INTO ligne_commande (quantite, commande_id, produit_id) VALUES 
(7, 1, 1),
(14, 1, 2),
(5, 1, 3),
(3, 2, 4),
(10, 2, 5),
(2, 3, 6);
*/

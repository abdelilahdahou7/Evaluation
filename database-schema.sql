-- Script SQL pour créer manuellement la base de données
-- (Hibernate peut créer automatiquement les tables avec hibernate.hbm2ddl.auto=update)

-- Création de la base de données
CREATE DATABASE IF NOT EXISTS gestion_projets;
USE gestion_projets;

-- Table des employés
CREATE TABLE IF NOT EXISTS employes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(50) NOT NULL,
    prenom VARCHAR(50) NOT NULL,
    telephone VARCHAR(15)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table des projets
CREATE TABLE IF NOT EXISTS projets (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    date_debut DATE NOT NULL,
    date_fin DATE,
    chef_projet_id INT,
    FOREIGN KEY (chef_projet_id) REFERENCES employes(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table des tâches
CREATE TABLE IF NOT EXISTS taches (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    date_debut_prevue DATE NOT NULL,
    date_fin_prevue DATE NOT NULL,
    prix DOUBLE NOT NULL,
    projet_id INT NOT NULL,
    FOREIGN KEY (projet_id) REFERENCES projets(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Table de liaison employé-tâche (avec dates réelles)
CREATE TABLE IF NOT EXISTS employe_tache (
    employe_id INT NOT NULL,
    tache_id INT NOT NULL,
    date_debut_reelle DATE NOT NULL,
    date_fin_reelle DATE,
    PRIMARY KEY (employe_id, tache_id),
    FOREIGN KEY (employe_id) REFERENCES employes(id) ON DELETE CASCADE,
    FOREIGN KEY (tache_id) REFERENCES taches(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Index pour améliorer les performances
CREATE INDEX idx_projet_chef ON projets(chef_projet_id);
CREATE INDEX idx_tache_projet ON taches(projet_id);
CREATE INDEX idx_tache_prix ON taches(prix);
CREATE INDEX idx_employe_tache_dates ON employe_tache(date_debut_reelle, date_fin_reelle);

-- Données de test (optionnel)
-- Décommentez pour insérer des données de test

/*
-- Insertion d'employés
INSERT INTO employes (nom, prenom, telephone) VALUES
('ALAMI', 'Ahmed', '0612345678'),
('BENNANI', 'Fatima', '0623456789'),
('TAZI', 'Mohammed', '0634567890');

-- Insertion de projets
INSERT INTO projets (nom, date_debut, date_fin, chef_projet_id) VALUES
('Gestion de stock', '2013-01-14', '2013-06-30', 1),
('Application mobile', '2013-02-01', '2013-12-31', 2);

-- Insertion de tâches
INSERT INTO taches (nom, date_debut_prevue, date_fin_prevue, prix, projet_id) VALUES
('Analyse', '2013-01-20', '2013-02-10', 800.0, 1),
('Conception', '2013-02-11', '2013-03-05', 1200.0, 1),
('Développement', '2013-03-06', '2013-04-20', 2500.0, 1),
('Tests', '2013-04-21', '2013-05-10', 900.0, 1),
('Analyse des besoins', '2013-02-05', '2013-02-20', 1500.0, 2),
('Design UI/UX', '2013-02-21', '2013-03-15', 1800.0, 2),
('Développement Backend', '2013-03-16', '2013-05-30', 3500.0, 2);

-- Affectation des tâches aux employés
INSERT INTO employe_tache (employe_id, tache_id, date_debut_reelle, date_fin_reelle) VALUES
(1, 1, '2013-02-10', '2013-02-20'),
(1, 2, '2013-03-10', '2013-03-15'),
(2, 3, '2013-04-10', '2013-04-25'),
(3, 5, '2013-02-08', '2013-02-22'),
(2, 6, '2013-02-25', '2013-03-18'),
(3, 7, '2013-03-20', '2013-06-05');
*/

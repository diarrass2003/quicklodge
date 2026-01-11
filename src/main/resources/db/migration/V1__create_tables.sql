-- Migration Flyway V1: Création des tables
-- Base de données: quicklodge

-- Table des rôles
CREATE TABLE IF NOT EXISTS roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(500)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des utilisateurs
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    phone VARCHAR(20),
    statut VARCHAR(50) NOT NULL DEFAULT 'ACTIF',
    avatar_url VARCHAR(500),
    email_verified BOOLEAN DEFAULT FALSE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    last_login DATETIME
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table de liaison user_roles
CREATE TABLE IF NOT EXISTS user_roles (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des voyageurs
CREATE TABLE IF NOT EXISTS voyageurs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    date_naissance DATE,
    numero_piece_identite VARCHAR(50),
    type_piece_identite VARCHAR(50),
    adresse VARCHAR(500),
    ville VARCHAR(100),
    code_postal VARCHAR(10),
    pays VARCHAR(100),
    badge VARCHAR(50) DEFAULT 'NOUVEAU',
    points_fidelite INT DEFAULT 0,
    preferences_alimentaires VARCHAR(500),
    preferences_particulieres TEXT,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des établissements
CREATE TABLE IF NOT EXISTS etablissements (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(200) NOT NULL,
    description VARCHAR(1000),
    adresse VARCHAR(500) NOT NULL,
    ville VARCHAR(100) NOT NULL,
    code_postal VARCHAR(10),
    pays VARCHAR(100) NOT NULL,
    latitude DECIMAL(10, 8),
    longitude DECIMAL(11, 8),
    numero_telephone VARCHAR(20),
    email VARCHAR(100),
    site_web VARCHAR(200),
    statut VARCHAR(50) NOT NULL DEFAULT 'EN_ATTENTE',
    nombre_etoiles INT,
    note_moyenne DECIMAL(3, 2),
    nombre_avis INT DEFAULT 0,
    proprietaire_id BIGINT NOT NULL,
    image_principale_url VARCHAR(500),
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (proprietaire_id) REFERENCES users(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des images d'établissements
CREATE TABLE IF NOT EXISTS etablissement_images (
    etablissement_id BIGINT NOT NULL,
    image_url VARCHAR(500),
    FOREIGN KEY (etablissement_id) REFERENCES etablissements(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des types de chambres
CREATE TABLE IF NOT EXISTS type_chambres (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    capacite_max INT,
    surface_m2 INT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des équipements de type de chambre
CREATE TABLE IF NOT EXISTS type_chambre_equipements (
    type_chambre_id BIGINT NOT NULL,
    equipement VARCHAR(255),
    FOREIGN KEY (type_chambre_id) REFERENCES type_chambres(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des chambres
CREATE TABLE IF NOT EXISTS chambres (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero VARCHAR(50) NOT NULL,
    etablissement_id BIGINT NOT NULL,
    type_chambre_id BIGINT,
    statut VARCHAR(50) NOT NULL DEFAULT 'DISPONIBLE',
    prix_nuit DECIMAL(10, 2) NOT NULL,
    description VARCHAR(1000),
    FOREIGN KEY (etablissement_id) REFERENCES etablissements(id) ON DELETE CASCADE,
    FOREIGN KEY (type_chambre_id) REFERENCES type_chambres(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des images de chambres
CREATE TABLE IF NOT EXISTS chambre_images (
    chambre_id BIGINT NOT NULL,
    image_url VARCHAR(500),
    FOREIGN KEY (chambre_id) REFERENCES chambres(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des disponibilités
CREATE TABLE IF NOT EXISTS disponibilites (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    chambre_id BIGINT NOT NULL,
    date DATE NOT NULL,
    disponible BOOLEAN NOT NULL DEFAULT TRUE,
    prix_specifique DECIMAL(10, 2),
    UNIQUE KEY unique_chambre_date (chambre_id, date),
    FOREIGN KEY (chambre_id) REFERENCES chambres(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des réservations
CREATE TABLE IF NOT EXISTS reservations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero_reservation VARCHAR(50) NOT NULL UNIQUE,
    voyageur_id BIGINT NOT NULL,
    chambre_id BIGINT NOT NULL,
    date_arrivee DATE NOT NULL,
    date_depart DATE NOT NULL,
    nombre_personnes INT NOT NULL,
    nombre_nuits INT,
    prix_total DECIMAL(10, 2) NOT NULL,
    statut VARCHAR(50) NOT NULL DEFAULT 'EN_ATTENTE',
    commentaires VARCHAR(1000),
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (voyageur_id) REFERENCES voyageurs(id) ON DELETE RESTRICT,
    FOREIGN KEY (chambre_id) REFERENCES chambres(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des catégories de services
CREATE TABLE IF NOT EXISTS categorie_services (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    icone_url VARCHAR(500)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des services
CREATE TABLE IF NOT EXISTS services (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(200) NOT NULL,
    description VARCHAR(1000),
    type_service VARCHAR(50) NOT NULL,
    etablissement_id BIGINT NOT NULL,
    categorie_id BIGINT,
    prix DECIMAL(10, 2),
    est_gratuit BOOLEAN DEFAULT FALSE,
    disponible BOOLEAN DEFAULT TRUE,
    image_url VARCHAR(500),
    FOREIGN KEY (etablissement_id) REFERENCES etablissements(id) ON DELETE CASCADE,
    FOREIGN KEY (categorie_id) REFERENCES categorie_services(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des services réservés
CREATE TABLE IF NOT EXISTS services_reserves (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    reservation_id BIGINT NOT NULL,
    service_id BIGINT NOT NULL,
    quantite INT DEFAULT 1,
    prix_unitaire DECIMAL(10, 2),
    prix_total DECIMAL(10, 2),
    FOREIGN KEY (reservation_id) REFERENCES reservations(id) ON DELETE CASCADE,
    FOREIGN KEY (service_id) REFERENCES services(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des avis
CREATE TABLE IF NOT EXISTS avis (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    reservation_id BIGINT NOT NULL UNIQUE,
    etablissement_id BIGINT NOT NULL,
    voyageur_id BIGINT NOT NULL,
    note INT NOT NULL,
    titre VARCHAR(200),
    commentaire TEXT,
    statut VARCHAR(50) NOT NULL DEFAULT 'EN_ATTENTE',
    note_qualite INT,
    note_service INT,
    note_rapport_qualite_prix INT,
    note_emplacement INT,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (reservation_id) REFERENCES reservations(id) ON DELETE CASCADE,
    FOREIGN KEY (etablissement_id) REFERENCES etablissements(id) ON DELETE CASCADE,
    FOREIGN KEY (voyageur_id) REFERENCES voyageurs(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des paiements
CREATE TABLE IF NOT EXISTS paiements (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero_transaction VARCHAR(100) UNIQUE,
    reservation_id BIGINT NOT NULL,
    methode_paiement VARCHAR(50) NOT NULL,
    montant DECIMAL(10, 2) NOT NULL,
    statut VARCHAR(50) NOT NULL DEFAULT 'EN_ATTENTE',
    date_paiement DATETIME,
    details_transaction TEXT,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (reservation_id) REFERENCES reservations(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des favoris
CREATE TABLE IF NOT EXISTS favoris (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    voyageur_id BIGINT NOT NULL,
    etablissement_id BIGINT NOT NULL,
    UNIQUE KEY unique_voyageur_etablissement (voyageur_id, etablissement_id),
    FOREIGN KEY (voyageur_id) REFERENCES voyageurs(id) ON DELETE CASCADE,
    FOREIGN KEY (etablissement_id) REFERENCES etablissements(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des promotions
CREATE TABLE IF NOT EXISTS promotions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(200) NOT NULL,
    description VARCHAR(1000),
    etablissement_id BIGINT NOT NULL,
    pourcentage_reduction DECIMAL(5, 2),
    montant_reduction DECIMAL(10, 2),
    date_debut DATE NOT NULL,
    date_fin DATE NOT NULL,
    actif BOOLEAN DEFAULT TRUE,
    code_promotion VARCHAR(50) UNIQUE,
    FOREIGN KEY (etablissement_id) REFERENCES etablissements(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Table des notifications
CREATE TABLE IF NOT EXISTS notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    titre VARCHAR(200) NOT NULL,
    message TEXT NOT NULL,
    type_notification VARCHAR(50),
    est_lue BOOLEAN DEFAULT FALSE,
    lien_url VARCHAR(500),
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

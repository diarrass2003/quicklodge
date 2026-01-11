-- Migration Flyway V2: Insertion des données initiales

-- Insertion des rôles
INSERT INTO roles (name, description) VALUES 
('ROLE_USER', 'Rôle utilisateur de base'),
('ROLE_VOYAGEUR', 'Rôle voyageur'),
('ROLE_PROPRIETAIRE', 'Rôle propriétaire d''établissement'),
('ROLE_ADMIN', 'Rôle administrateur')
ON DUPLICATE KEY UPDATE description = VALUES(description);

-- Insertion d'un utilisateur administrateur par défaut (mot de passe: admin123)
-- Le mot de passe doit être hashé avec BCrypt
INSERT INTO users (username, email, password, first_name, last_name, statut, email_verified, created_at)
VALUES ('admin', 'admin@quicklodge.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVqD3e', 'Admin', 'QuickLodge', 'ACTIF', TRUE, NOW())
ON DUPLICATE KEY UPDATE username = username;

-- Attribution du rôle admin au premier utilisateur admin
INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id 
FROM users u, roles r 
WHERE u.username = 'admin' AND r.name = 'ROLE_ADMIN'
ON DUPLICATE KEY UPDATE user_id = VALUES(user_id);

-- Insertion de catégories de services
INSERT INTO categorie_services (nom, description) VALUES
('Restauration', 'Services de restauration'),
('Transport', 'Services de transport'),
('Bien-être', 'Services de bien-être et spa'),
('Loisirs', 'Services de loisirs et divertissement'),
('Confort', 'Services de confort')
ON DUPLICATE KEY UPDATE description = VALUES(description);

-- Insertion de types de chambres
INSERT INTO type_chambres (nom, description, capacite_max, surface_m2) VALUES
('Chambre Simple', 'Chambre pour une personne', 1, 15),
('Chambre Double', 'Chambre pour deux personnes', 2, 20),
('Chambre Familiale', 'Chambre pour famille', 4, 35),
('Suite', 'Suite de luxe', 2, 50),
('Appartement', 'Appartement avec cuisine', 4, 60)
ON DUPLICATE KEY UPDATE description = VALUES(description);

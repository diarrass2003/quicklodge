-- Données de test pour le développement
-- Ce script insère des données de test pour faciliter le développement

-- Utilisateurs de test
-- Mot de passe pour tous: password123 (hashé avec BCrypt: $2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVqD3e)
INSERT INTO users (username, email, password, first_name, last_name, statut, email_verified, created_at)
VALUES 
('testuser', 'test@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVqD3e', 'Test', 'User', 'ACTIF', TRUE, NOW()),
('proprietaire1', 'proprietaire@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVqD3e', 'Propriétaire', 'Un', 'ACTIF', TRUE, NOW()),
('voyageur1', 'voyageur@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVqD3e', 'Voyageur', 'Un', 'ACTIF', TRUE, NOW())
ON DUPLICATE KEY UPDATE username = username;

-- Attribution des rôles
INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u, roles r 
WHERE u.username = 'testuser' AND r.name = 'ROLE_USER'
ON DUPLICATE KEY UPDATE user_id = VALUES(user_id);

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u, roles r 
WHERE u.username = 'proprietaire1' AND r.name = 'ROLE_PROPRIETAIRE'
ON DUPLICATE KEY UPDATE user_id = VALUES(user_id);

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id FROM users u, roles r 
WHERE u.username = 'voyageur1' AND r.name = 'ROLE_VOYAGEUR'
ON DUPLICATE KEY UPDATE user_id = VALUES(user_id);

-- Voyageur de test
INSERT INTO voyageurs (user_id, ville, pays, badge, points_fidelite)
SELECT id, 'Paris', 'France', 'BRONZE', 150
FROM users WHERE username = 'voyageur1'
ON DUPLICATE KEY UPDATE user_id = VALUES(user_id);

-- Établissement de test
INSERT INTO etablissements (nom, description, adresse, ville, code_postal, pays, latitude, longitude, numero_telephone, email, statut, nombre_etoiles, proprietaire_id, created_at)
SELECT 'Hôtel Test', 'Un bel hôtel de test', '123 Rue de Test', 'Paris', '75001', 'France', 
       48.8566, 2.3522, '+33123456789', 'hotel@test.com', 'ACTIF', 4, 
       u.id, NOW()
FROM users u WHERE u.username = 'proprietaire1'
ON DUPLICATE KEY UPDATE nom = VALUES(nom);

-- Type de chambre de test (si non déjà créé)
INSERT INTO type_chambres (nom, description, capacite_max, surface_m2)
VALUES ('Chambre Test', 'Chambre de test', 2, 25)
ON DUPLICATE KEY UPDATE description = VALUES(description);

-- Chambre de test
INSERT INTO chambres (numero, etablissement_id, type_chambre_id, statut, prix_nuit, description)
SELECT '101', e.id, (SELECT id FROM type_chambres LIMIT 1), 'DISPONIBLE', 100.00, 'Belle chambre de test'
FROM etablissements e WHERE e.nom = 'Hôtel Test'
ON DUPLICATE KEY UPDATE numero = VALUES(numero);

-- Disponibilité de test (prochains 30 jours)
INSERT INTO disponibilites (chambre_id, date, disponible, prix_specifique)
SELECT c.id, DATE_ADD(CURDATE(), INTERVAL n DAY), TRUE, 100.00
FROM chambres c
CROSS JOIN (
    SELECT 0 as n UNION SELECT 1 UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5 UNION SELECT 6 UNION SELECT 7 UNION SELECT 8 UNION SELECT 9 UNION
    SELECT 10 UNION SELECT 11 UNION SELECT 12 UNION SELECT 13 UNION SELECT 14 UNION SELECT 15 UNION SELECT 16 UNION SELECT 17 UNION SELECT 18 UNION SELECT 19 UNION
    SELECT 20 UNION SELECT 21 UNION SELECT 22 UNION SELECT 23 UNION SELECT 24 UNION SELECT 25 UNION SELECT 26 UNION SELECT 27 UNION SELECT 28 UNION SELECT 29
) days
WHERE c.numero = '101'
ON DUPLICATE KEY UPDATE disponible = VALUES(disponible);

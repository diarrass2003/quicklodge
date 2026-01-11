-- Migration Flyway V3: Ajout des index pour améliorer les performances

-- Index sur la table users
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_username ON users(username);
CREATE INDEX idx_users_statut ON users(statut);

-- Index sur la table etablissements
CREATE INDEX idx_etablissements_ville ON etablissements(ville);
CREATE INDEX idx_etablissements_pays ON etablissements(pays);
CREATE INDEX idx_etablissements_statut ON etablissements(statut);
CREATE INDEX idx_etablissements_proprietaire ON etablissements(proprietaire_id);
CREATE INDEX idx_etablissements_nombre_etoiles ON etablissements(nombre_etoiles);

-- Index sur la table chambres
CREATE INDEX idx_chambres_etablissement ON chambres(etablissement_id);
CREATE INDEX idx_chambres_statut ON chambres(statut);

-- Index sur la table reservations
CREATE INDEX idx_reservations_voyageur ON reservations(voyageur_id);
CREATE INDEX idx_reservations_chambre ON reservations(chambre_id);
CREATE INDEX idx_reservations_statut ON reservations(statut);
CREATE INDEX idx_reservations_date_arrivee ON reservations(date_arrivee);
CREATE INDEX idx_reservations_date_depart ON reservations(date_depart);
CREATE INDEX idx_reservations_numero ON reservations(numero_reservation);

-- Index sur la table disponibilites
CREATE INDEX idx_disponibilites_chambre ON disponibilites(chambre_id);
CREATE INDEX idx_disponibilites_date ON disponibilites(date);
CREATE INDEX idx_disponibilites_chambre_date ON disponibilites(chambre_id, date);

-- Index sur la table avis
CREATE INDEX idx_avis_etablissement ON avis(etablissement_id);
CREATE INDEX idx_avis_voyageur ON avis(voyageur_id);
CREATE INDEX idx_avis_statut ON avis(statut);

-- Index sur la table paiements
CREATE INDEX idx_paiements_reservation ON paiements(reservation_id);
CREATE INDEX idx_paiements_statut ON paiements(statut);
CREATE INDEX idx_paiements_numero_transaction ON paiements(numero_transaction);

-- Index sur la table services
CREATE INDEX idx_services_etablissement ON services(etablissement_id);
CREATE INDEX idx_services_type ON services(type_service);

-- Index sur la table notifications
CREATE INDEX idx_notifications_user ON notifications(user_id);
CREATE INDEX idx_notifications_est_lue ON notifications(est_lue);
CREATE INDEX idx_notifications_user_lue ON notifications(user_id, est_lue);

-- Index sur la table favoris
CREATE INDEX idx_favoris_voyageur ON favoris(voyageur_id);
CREATE INDEX idx_favoris_etablissement ON favoris(etablissement_id);

-- Index sur la table promotions
CREATE INDEX idx_promotions_etablissement ON promotions(etablissement_id);
CREATE INDEX idx_promotions_actif ON promotions(actif);
CREATE INDEX idx_promotions_code ON promotions(code_promotion);
CREATE INDEX idx_promotions_dates ON promotions(date_debut, date_fin);

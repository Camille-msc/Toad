-- Script de migration pour la base de données peach
-- Transformation d'une application de vente vers une application de location pure
-- Version 1.5 - Migration

-- Pas oublier de mettre les infos de connexion dans le fichier de config de l’appli :
-- DB_HOST=localhost
-- DB_NAME=peach
-- DB_USER=Toad
-- DB_PASSWORD=MotDePasseUltraSecret!

-- ============================================================================

-- Supprimer l'utilisateur s'il existe déjà
DROP USER IF EXISTS 'Toad'@'localhost';

-- 1. Créer l'utilisateur 'Toad' avec un mot de passe fort
CREATE USER 'Toad'@'localhost' IDENTIFIED BY 'MotDePasseUltraSecret!';

-- 2. Lui accorder tous les privilèges sur la base peach
GRANT ALL PRIVILEGES ON peach.* TO 'Toad'@'localhost';

-- 3. Appliquer les changements
FLUSH PRIVILEGES;

-- ============================================================================

-- RÉSUMÉ DES MODIFICATIONS
-- ✓ Vue sales_by_film_category : SUPPRIMÉE et remplacée par rentals_by_film_category
-- ✓ Vue sales_by_store : SUPPRIMÉE et remplacée par rentals_by_store
-- ✓ Procédure rewards_report : SUPPRIMÉE
-- ✓ Fonction get_customer_balance : SUPPRIMÉE
--
-- NOUVELLES VUES CRÉÉES :
-- ✓ rentals_by_film_category : Compte les locations par catégorie de film
-- ✓ rentals_by_store : Statistiques de location par magasin (total, en cours, terminées)
-- ============================================================================

SET NAMES utf8mb4;
SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='TRADITIONAL';

USE peach;

-- ============================================================================

-- ÉTAPE 1 : Suppression de la vue sales_by_film_category
DROP VIEW IF EXISTS sales_by_film_category;

-- ÉTAPE 2 : Création de la nouvelle vue rentals_by_film_category
CREATE OR REPLACE VIEW rentals_by_film_category AS
SELECT
    c.name AS category,
    COUNT(r.rental_id) AS total_rentals
FROM category AS c
INNER JOIN film_category AS fc ON c.category_id = fc.category_id
INNER JOIN film AS f ON fc.film_id = f.film_id
INNER JOIN inventory AS i ON f.film_id = i.film_id
INNER JOIN rental AS r ON i.inventory_id = r.inventory_id
GROUP BY c.name
ORDER BY total_rentals DESC;

-- ÉTAPE 3 : Suppression de la vue sales_by_store
DROP VIEW IF EXISTS sales_by_store;

-- ÉTAPE 4 : Création de la nouvelle vue rentals_by_store
CREATE OR REPLACE VIEW rentals_by_store AS
SELECT
    CONCAT(c.city, ', ', cy.country) AS store,
    CONCAT(m.first_name, ' ', m.last_name) AS manager,
    COUNT(r.rental_id) AS total_rentals,
    SUM(CASE WHEN r.return_date IS NULL THEN 1 ELSE 0 END) AS ongoing_rentals,
    SUM(CASE WHEN r.return_date IS NOT NULL THEN 1 ELSE 0 END) AS completed_rentals
FROM rental AS r
INNER JOIN inventory AS i ON r.inventory_id = i.inventory_id
INNER JOIN store AS s ON i.store_id = s.store_id
INNER JOIN address AS a ON s.address_id = a.address_id
INNER JOIN city AS c ON a.city_id = c.city_id
INNER JOIN country AS cy ON c.country_id = cy.country_id
INNER JOIN staff AS m ON s.manager_staff_id = m.staff_id
GROUP BY s.store_id, c.city, cy.country, m.first_name, m.last_name
ORDER BY cy.country, c.city;

-- ÉTAPE 5 : Suppression de la procédure rewards_report
DROP PROCEDURE IF EXISTS rewards_report;
DROP FUNCTION IF EXISTS get_customer_balance;

SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;

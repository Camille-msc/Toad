-- ============================================
-- Migration V0.6 : Ajout ON DELETE CASCADE pour film
-- Base de données : peach
-- ============================================

USE peach;

SET FOREIGN_KEY_CHECKS = 0;

-- ============================================
-- 1. film_actor
-- ============================================
ALTER TABLE film_actor 
DROP FOREIGN KEY fk_film_actor_film;

ALTER TABLE film_actor 
ADD CONSTRAINT fk_film_actor_film 
    FOREIGN KEY (film_id) REFERENCES film(film_id) 
    ON DELETE CASCADE ON UPDATE CASCADE;

-- ============================================
-- 2. film_category
-- ============================================
ALTER TABLE film_category 
DROP FOREIGN KEY fk_film_category_film;

ALTER TABLE film_category 
ADD CONSTRAINT fk_film_category_film 
    FOREIGN KEY (film_id) REFERENCES film(film_id) 
    ON DELETE CASCADE ON UPDATE CASCADE;

-- ============================================
-- 3. inventory
-- ============================================
ALTER TABLE inventory 
DROP FOREIGN KEY fk_inventory_film;

ALTER TABLE inventory 
ADD CONSTRAINT fk_inventory_film 
    FOREIGN KEY (film_id) REFERENCES film(film_id) 
    ON DELETE CASCADE ON UPDATE CASCADE;

-- ============================================
-- 4. rental → inventory (cascade en chaîne)
-- ============================================
ALTER TABLE rental 
DROP FOREIGN KEY fk_rental_inventory;

ALTER TABLE rental 
ADD CONSTRAINT fk_rental_inventory 
    FOREIGN KEY (inventory_id) REFERENCES inventory(inventory_id) 
    ON DELETE CASCADE ON UPDATE CASCADE;

SET FOREIGN_KEY_CHECKS = 1;


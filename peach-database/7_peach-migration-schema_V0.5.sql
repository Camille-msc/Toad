ALTER TABLE rental DROP FOREIGN KEY fk_rental_inventory;

-- Recréer avec ON DELETE CASCADE
ALTER TABLE rental
ADD CONSTRAINT fk_rental_inventory
FOREIGN KEY (inventory_id) REFERENCES inventory (inventory_id)
ON DELETE CASCADE ON UPDATE CASCADE;

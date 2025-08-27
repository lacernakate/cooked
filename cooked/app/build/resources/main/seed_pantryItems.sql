BEGIN TRANSACTION;
INSERT OR IGNORE INTO pantryItems (ingredientName, amount) VALUES ('Tomato', '1');
INSERT OR IGNORE INTO pantryItems (ingredientName, amount) VALUES ('Milk', '2');
INSERT OR IGNORE INTO pantryItems (ingredientName, amount) VALUES ('Flour', '3');
INSERT OR IGNORE INTO pantryItems (ingredientName, amount) VALUES ('Oil', '200');
COMMIT;
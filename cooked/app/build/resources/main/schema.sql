-- Create the ingredients table
CREATE TABLE IF NOT EXISTS ingredients (
    ingredientName TEXT CHECK(LENGTH(ingredientName) > 0) PRIMARY KEY,
    unitType TEXT NOT NULL
);

-- Create the pantryItems table
CREATE TABLE IF NOT EXISTS pantryItems (
    ingredientName TEXT CHECK(LENGTH(ingredientName) > 0) PRIMARY KEY,
    amount REAL,
    FOREIGN KEY (ingredientName) REFERENCES ingredients(ingredientName)
);

-- Create the recipes table
CREATE TABLE IF NOT EXISTS recipes (
    recipeName TEXT CHECK(LENGTH(recipeName) > 0) PRIMARY KEY,
    description TEXT NOT NULL,
    instructions TEXT NOT NULL
);

-- Create the ingredientInRecipe table
-- Note that the amount here may be distinct from the amount in the pantry (in the pantryItems table)
CREATE TABLE IF NOT EXISTS ingredientInRecipe (
    ingredientName TEXT CHECK(LENGTH(ingredientName) > 0),
    recipeName TEXT CHECK(LENGTH(recipeName) > 0),
    amount REAL,
    PRIMARY KEY (ingredientName, recipeName),
    FOREIGN KEY (ingredientName) REFERENCES ingredients(ingredientName),
    FOREIGN KEY (recipeName) REFERENCES recipes(recipeName)
);

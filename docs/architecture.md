# Overview
Our project uses a 3-tier architecture:

1. Presentation Layer:
    - AddRecipe.java - Displays interface that allows user to input recipe details and add recipe to collection
    - CookedApp.java - Creates main app display with menu buttons
    - IngredientSearch.java - Coming soon page
    - MenuPage.java - Holds similar functionality between Pantry, Ingredient Search and My Recipe Pages
    - MyRecipes.java - Displays current recipes and their details
    - Pantry.java - Displays current pantry items and their quantites
    - RecipeDetailsViewer.java - Handles recipe view popup
    - Presentation additionally contains the following subfolders to handle repeated UI elements such as rendering, popups and panels:
        - dropdownhandlers
        - panels
        - popupmanager
        - render
        - searchclickhandlers

2. Logic Layer:
    - RecipeController.java - Add, remove, and search for Recipe
    - PantryController.java - Add, remove, search, and edit Pantry Items
    - IngredientSearchController.java - Search for ingredients by name and recipes by ingredient
    - The following are helper classes to perfrom specific logic to the presentation UI:
        - DropdownTrigger.java
        - ListCloner.java
        - ListFormatter.java
        - PlaceHolder.java

3. Persistence Layer: 
    - IngredientStub.java - Implements iIngredientTable.java, handles creation, and searching of ingredient stub db
    - PantryItemStub.java - Implementats iPantryItemTable.java, handles creation, editing, deletion, and searching of pantryItem stub db
    - RecipeStub.java - Implements iRecipeTable.java, handles creation, editing, deletion, and searching of recipe stub db
    - IngredientDB.java - SQLite implementation of iIngredientTable.java
    - PantryItemDB.java - SQLite implementation of iPantryItemTable.java
    - RecipeDB.java - SQLite implementation of iRecipeTable.java
    - StubFactory.java - Creates an instance of IngredientStub and PantryItemStub
    - PersistenceFactory.java - Handles intialization of different database types 

Our application also includes the following DSO's:
- Ingredient.java
- PantryItem.java
- Recipe.java

# Architecture Diagram
Our current architecture of the project can be seen in the following diagram which shows the classes and interfaces in each of the architectural layers

- Note: presentation layer subfolders (myrecipe, addrecipe, pantry and ingredientsearch) contain the class to make the page and addtional helper classes specific to each page.

![Iteration3.jepg](iteration3.jpeg)
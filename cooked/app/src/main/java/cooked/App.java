package cooked;

import javax.swing.SwingUtilities;

import cooked.logic.ingredientsearch.IngredientSearchController;
import cooked.logic.pantry.PantryController;
import cooked.logic.recipe.RecipeController;
import cooked.persistence.PersistenceFactory;
import cooked.persistence.PersistenceType;
import cooked.presentation.CookedApp;
import cooked.presentation.MenuPageFactory;

public class App
{
    public static void main(String[] args)
    {
        // Step 1: Initialize shared DB connection
        PersistenceFactory.initialize(PersistenceType.PROD, true);

        // Step 2: Initialize menu logic controllers
        PantryController pantryController = new PantryController(PersistenceFactory.getIngredientPersistence(), PersistenceFactory.getPantryItemPersistence());

        RecipeController recipeController = new RecipeController(PersistenceFactory.getRecipePersistence(), pantryController);

        IngredientSearchController ingredientSearchController = new IngredientSearchController(PersistenceFactory.getIngredientPersistence(), PersistenceFactory.getRecipePersistence());
        
        // Step 3: Initialize menu page factory 
        MenuPageFactory menuPageFactory = new MenuPageFactory(pantryController, recipeController, ingredientSearchController);

        // Step 4: Launch UI
        SwingUtilities.invokeLater(() -> new CookedApp(menuPageFactory));
    }
}

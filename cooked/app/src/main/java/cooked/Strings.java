package cooked;

public class Strings {
    // common message suffixes
    private static String nullMessage = " cannot be null. ";
    private static String nullOrEmpty = " cannot be null or empty. ";
    private static String nonPositive = " cannot be non-positive. "; 
    private static String negative = " cannot be negative. ";
    private static String zero = " cannot be zero. ";
    private static String nonExisting = " does not exist. ";
    private static String nonExistingInList = " does not exist in the list. ";
    private static String alreadyExisting = " is already in the list. ";
    private static String invalidNumber = " must be a valid number. ";

    // null or empty checks 
    public static String ingredientNull = "Ingredient" + nullMessage;
    public static String ingredientTableNull = "Ingredient table" + nullMessage;
    public static String ingredientListNull = "Ingredient list" + nullMessage;
    public static String ingredientNameNull = "Name of ingredient" + nullMessage;
    public static String ingredientNameNullOrEmpty = "Name of ingredient" + nullOrEmpty;
    public static String ingredientMeasurementNullOrEmpty = "Unit of measurement of ingredient" + nullOrEmpty;

    public static String pantryItemNull = "Pantry item" + nullMessage;
    public static String pantryItemListNull = "Pantry item list" + nullMessage;
    public static String pantryItemNameNullOrEmpty = "Name of pantry item" + nullOrEmpty;
    public static String pantryItemTableNull = "Pantry item table" + nullMessage;
    public static String pantryItemNameNull = "Name of pantry item" + nullMessage;

    public static String recipeNull = "Recipe" + nullMessage;
    public static String recipeTableNull = "Recipe table" + nullMessage;
    public static String recipeNameNullOrEmpty = "Name of recipe" + nullOrEmpty;
    public static String recipeDescriptionNullOrEmpty = "Description of recipe" + nullOrEmpty;
    public static String recipeInstructionsNullOrEmpty = "Instructions of recipe" + nullOrEmpty;
    public static String recipeIngredientsNullOrEmpty = "Ingredients of recipe" + nullOrEmpty;

    public static String listNotEmpty = "List is not empty!";
    
    // already exists 
    public static String ingredientExists = "Ingredient" + alreadyExisting;
    public static String pantryItemExists = "Pantry item" + alreadyExisting;
    public static String recipeExists = "Recipe" + alreadyExisting; 

    // does not exist
    public static String nonExistingPantryItem = "Pantry item" + nonExisting;
    public static String nonExistingRecipe = "Recipe" + nonExisting;
    public static String nonExistingIngredientInList = "Ingredient" + nonExistingInList;
    public static String nonExistingPantryItemInList = "Pantry item" + nonExistingInList;
    public static String nonExistingRecipeInList = "Recipe" + nonExistingInList;

    // invalid
    public static String nonNumericalPantryItem = "Quantity of pantry item" + invalidNumber;
    public static String nonPositivePantryItem = "Quantity of pantry item" + nonPositive;
    public static String negativePantryItem = "Quantity of pantry item" + negative; 
    public static String negativeIngredient = "Quantity of ingredient" + negative; 
    public static String zeroPantryItem = "Quantity of pantry" + zero;
    public static String notEnoughIngredient = "Pantry does not have enough of ingredient.";
    public static String notEnoughPantryItem(int max)
    {
        return "Quantity of pantry item cannot be larger than " + max + ".";
    }

    // action-related messages 
    public static String cannotEdit = "Editing failed! "; 
    public static String cannotGet = "Retrieving failed! "; 
    public static String cannotRemove = "Removing failed! "; 
    public static String cannotAdd = "Adding failed! ";
    public static String cannotSearch = "Searching failed! ";
    public static String useDefaultConstructor = "Consider using the default constructor instead.";
    public static String noFoundRecipes = "No matching recipes found for the provided ingredients.";

    // UI-related messages 
    public static String invalidInput = "Invalid input! "; 
    public static String warning = "Warning! "; 
    public static String cancel = "Cancel"; 
    public static String edit = "Edit"; 
    public static String delete = "Delete"; 
    public static String view = "View";
    public static String ok = "Ok";
    public static String yes = "Yes";
    public static String no = "No";

    // Page loading failure messages
    public static String cannotLoadPageElement = "Could not properly load the elements for this page. This page may not work properly.";
}



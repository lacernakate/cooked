package cooked.persistence.stub;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cooked.persistence.IIngredientTable;
import cooked.Strings;
import cooked.exceptions.ItemAlreadyExistsException;
import cooked.exceptions.NullException;
import cooked.objects.Ingredient;
import cooked.objects.UnitType;

public class IngredientStub implements IIngredientTable
{
    private Map<String, Ingredient> ingredients;

    public IngredientStub(boolean addTestIngredients)
    {
        confirmCreation();
        if (addTestIngredients)
            addTestIngredients();
    }

    /**
     * Returns an immutable list of all ingredients in ingredient table that contain entered ingredientName 
     */
    public List<Ingredient> getIngredientsContaining(String ingredientName) 
    {
        ArrayList<Ingredient> list = new ArrayList<Ingredient>();
        for (String key : ingredients.keySet()) 
        {
            if (key.toLowerCase().contains(ingredientName.toLowerCase()))
                list.add(ingredients.get(key));
        }
        return Collections.unmodifiableList(list);
    }

    /**
     * Returns Ingredient with the given name, returns null if ingredient doesn't exist
     */
    public Ingredient getIngredient(String name)
    {
        confirmCreation();
        return ingredients.get(name);
    }

    /**
     * Adds an ingredient to the table if it doesn't already exist
     */
    public void addIngredient(Ingredient ingredient)
    {
        confirmCreation();
        Ingredient newIngredient = null;
        if (ingredient != null) 
        {
            if (!(ingredients.containsKey(ingredient.getName()))) 
            {   
                String unitStr = ingredient.getUnifOfMeasurement();
                UnitType unit = UnitType.fromString(unitStr);
                newIngredient = new Ingredient(ingredient.getName(), unit);
                ingredients.put(newIngredient.getName(), newIngredient);
            }
            else
                throw new ItemAlreadyExistsException(Strings.cannotAdd + Strings.ingredientExists);
        }
        else
            throw new NullException(Strings.cannotAdd + Strings.ingredientNull);
    }

    private void confirmCreation() 
    {
        if (ingredients == null) 
            ingredients = new HashMap<>();
    }

    private void addTestIngredients() 
    {
        addIngredient(new Ingredient("Tomato", UnitType.fromString("large")));
        addIngredient(new Ingredient("Milk", UnitType.fromString("cup")));
        addIngredient(new Ingredient("Flour", UnitType.fromString("cup")));
        addIngredient(new Ingredient("Oil", UnitType.fromString("tbsp")));
        addIngredient(new Ingredient("Pasta", UnitType.fromString("cup")));
        addIngredient(new Ingredient("Chedder Cheese", UnitType.fromString("cup")));
        addIngredient(new Ingredient("Celery", UnitType.fromString("sticks")));
        addIngredient(new Ingredient("Egg", UnitType.fromString("large")));
    }
}
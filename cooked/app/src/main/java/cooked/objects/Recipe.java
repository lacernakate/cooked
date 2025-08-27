package cooked.objects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Recipe
{
    private String name; 
    private String description;
    private String instructions; 
    private boolean isUserOwned;
    private List<PantryItem> ingredients; 

    public Recipe(String name, String description, String instructions, boolean isUserOwned, List<PantryItem> ingredients)
    {
        this.name = name; 
        this.description = description; 
        this.instructions = instructions; 
        this.ingredients = new ArrayList<>(ingredients);
        this.isUserOwned = isUserOwned;
    }

    public String getName()
    {
        return name; 
    }

    public String getDescription(){
        return description; 
    }

    public String getInstructions()
    {
        return instructions;
    }

    public List<PantryItem> getIngredients()
    {
        return Collections.unmodifiableList(ingredients); 
    }

    public void addIngredient(PantryItem ingredient)
    {
        ingredients.add(ingredient);
    }

    public boolean getIsUserOwned()
    {
        return isUserOwned;
    }
}


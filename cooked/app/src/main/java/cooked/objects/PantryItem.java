package cooked.objects;

public class PantryItem
{
    private Ingredient ingredient; 
    private double amountOfUnits;

    public PantryItem(Ingredient ingredient, double amountOfUnits)
    {
        this.ingredient = ingredient; 
        this.amountOfUnits = amountOfUnits; 
    }

    public Ingredient getIngredient()
    {
        return ingredient; 
    }

    public double getAmountOfUnits()
    {
        return amountOfUnits;
    }

    public String getIngredientName()
    {
        return getIngredient().getName();
    }
}
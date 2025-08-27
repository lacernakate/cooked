package cooked.persistence.stub;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import cooked.persistence.testerinterfaces.IIngredientTableTester;

public class IngredientStubTest 
{
    private IngredientStub ingredientStub;

    @BeforeEach
    public void initialize()
    {
        ingredientStub = new IngredientStub(true);
    }

    @Test
    public void testAddIngredient() 
    {
        IIngredientTableTester.testAddIngredient(ingredientStub);
    }

    @Test
    public void testGetIngredient()
    {
        IIngredientTableTester.testGetIngredient(ingredientStub);
    }

    @Test
    public void testGetIngredientsContaining() 
    {
        IIngredientTableTester.testGetIngredientsContaining(ingredientStub);
    }
}

package cooked.persistence.stub;

import org.junit.Test;

import cooked.persistence.testerinterfaces.IRecipeTableTester;

import org.junit.Before;

public class RecipeStubTest 
{
    private RecipeStub recipeStub;

    @Before
    public void setUp()
    {
        recipeStub = new RecipeStub(true);     
        IRecipeTableTester.setUp();
    }
    
    @Test
    public void testAddRecipe()
    {
        IRecipeTableTester.testAddRecipe(recipeStub);    
    }

    @Test
    public void testGetRecipesContaining()
    {
        IRecipeTableTester.testGetRecipesContaining(recipeStub);
    }  
    
    @Test
    public void testRecipeRemove()
    {
        IRecipeTableTester.testRecipeRemove(recipeStub);
    }  

    @Test
    public void testGetAllUserRecipes()
    {
        IRecipeTableTester.testGetAllUserRecipes(recipeStub);    
    }  

    @Test
    public void testfindRecipesByIngredients()
    {
        IRecipeTableTester.testfindRecipesByIngredients(recipeStub);    
    }
}

package cooked.persistence.stub;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cooked.persistence.testerinterfaces.IPantryItemTableTester;

public class PantryItemStubTest 
{
    private PantryItemStub pantryItemStub;

    @BeforeEach
    public void setUp() 
    {
        pantryItemStub = new PantryItemStub(true);
        IPantryItemTableTester.setUp(); 
    }

    @Test
    public void testAddPantryItem() 
    {
        IPantryItemTableTester.testAddPantryItem(pantryItemStub);
    }

    @Test
    public void testGetPantryItem() 
    {
        IPantryItemTableTester.testGetPantryItem(pantryItemStub);
    }

    @Test
    public void testGetAllPantryItems() 
    {
        IPantryItemTableTester.testGetAllPantryItems(pantryItemStub);
    }

    @Test
    public void testHasPantryItem() 
    {
        IPantryItemTableTester.testHasPantryItem(pantryItemStub);
    }

    @Test
    public void testEditPantryItemQuantity() 
    {
        IPantryItemTableTester.testEditPantryItemQuantity(pantryItemStub);
    }

    @Test
    public void testRemovePantryItem() 
    {
        IPantryItemTableTester.testRemovePantryItem(pantryItemStub);
    }
}

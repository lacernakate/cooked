package cooked.persistence.sqlite;

import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import cooked.Strings;
import cooked.exceptions.ItemActionFailedException;
import cooked.persistence.Validate;
import cooked.objects.Ingredient;
import cooked.objects.PantryItem;
import cooked.objects.UnitType;
import cooked.persistence.IPantryItemTable;

public class PantryItemDB implements IPantryItemTable
{
    private Connection connection; 

    public PantryItemDB(Connection connection)
    {
        this.connection = connection; 
    }

    /**
     * Returns an immutable list of all PantryItems curently in the Pantry 
     */
    public List<PantryItem> getAllPantryItems()
    {
        ArrayList<PantryItem> list = new ArrayList<>();
        String sql = "SELECT i.ingredientName, i.unitType, p.amount " +
                    "FROM pantryItems p JOIN ingredients i ON p.ingredientName = i.ingredientName"; 
    
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql))
        {
            while(rs.next())
            {
                String unitStr = rs.getString("unitType");
                UnitType unit = UnitType.fromString(unitStr);
                Ingredient ing = new Ingredient(rs.getString("ingredientName"),unit);
                PantryItem item = new PantryItem(ing, rs.getDouble("amount"));
                list.add(item);
            }
            
        } 
        catch (SQLException e)
        {
            throw new ItemActionFailedException("Error retrieving Pantry Items"); 
        }
        return Collections.unmodifiableList(list); 
    }

    /**
     * Returns a single PantryItem by the name of ingredient
     */
    public PantryItem getPantryItem(String name) 
    {
        Validate.notNullOrEmpty(name, Strings.pantryItemNameNullOrEmpty);

        String sql = "SELECT i.ingredientName, i.unitType, p.amount " +
                    "FROM pantryItems p JOIN ingredients i ON p.ingredientName = i.ingredientName " +
                    "WHERE LOWER(i.ingredientName) = LOWER(?)"; 
        
        try(PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            pstmt.setString(1, name); 
            ResultSet rs = pstmt.executeQuery();

            if(rs.next())
            {
                String unitStr = rs.getString("unitType");
                UnitType unit = UnitType.fromString(unitStr);
                Ingredient ing = new Ingredient(rs.getString("ingredientName"), unit); 
                return new PantryItem(ing, rs.getDouble("amount")); 
            }

            return null; // Item not found
        } 
        catch (SQLException e)
        {
            throw new ItemActionFailedException("Error retrieving Pantry item"); 
        }
    }

    /**
     * Check if a PantryItem with provided name exists. 
     */
    public boolean hasPantryItem(String name) 
    {
        Validate.notNullOrEmpty(name, Strings.pantryItemNameNullOrEmpty);

        return getPantryItem(name) != null;
    }

    /**
     * Add a new PantryItem to the Pantry 
     */
    public void addPantryItem(PantryItem pantryItem) 
    {
        Validate.condition(!hasPantryItem(pantryItem.getIngredient().getName()), Strings.pantryItemExists);
        
        insertIngredientIfNotExists(pantryItem.getIngredient());

        String sql = "INSERT INTO pantryItems (ingredientName, amount) VALUES (?, ?)"; 
        try(PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            pstmt.setString(1, pantryItem.getIngredient().getName()); 
            pstmt.setDouble(2, pantryItem.getAmountOfUnits());
            pstmt.executeUpdate(); 
        } 
        catch (SQLException e)
        {
            throw new ItemActionFailedException("Unable to add item in Pantry"); 
        }

    }

    /**
     * Removes a PantryItem from the pantry 
     */
    public void removePantryItem(PantryItem pantryItem) 
    {   
        String name = pantryItem.getIngredient().getName(); 
        
        if(!hasPantryItem(name))
            throw new ItemActionFailedException("Pantry item not found: " +name); 

        String sql = "DELETE FROM pantryItems WHERE ingredientName = ? ";
        
        try(PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            pstmt.setString(1, pantryItem.getIngredient().getName()); 
            pstmt.executeUpdate(); 
        } 
        catch (SQLException e)
        {
            throw new ItemActionFailedException("There is no such item exist in Pantry"); 
        }
    }

    /**
     * Updates the amount of units for a PantryItem using provided name 
     */
    public void editPantryItemQuantity(String name, double amount) 
    {
       Validate.condition(hasPantryItem(name), Strings.cannotEdit + Strings.nonExistingPantryItem);

        String sql = "UPDATE pantryItems SET amount = ? WHERE LOWER(ingredientName) = LOWER(?)"; 
        try(PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            pstmt.setDouble(1, amount); 
            pstmt.setString(2, name); 
            pstmt.executeUpdate(); 
        } 
        catch(SQLException e)
        {
            throw new ItemActionFailedException("Failed to edit quantity for pantry item");
        }
    }

    private void insertIngredientIfNotExists(Ingredient ingredient)
    {
        String sql = "INSERT OR IGNORE INTO ingredients (ingredientName, unitType) VALUES (?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql))
        {
            stmt.setString(1, ingredient.getName());
            stmt.setString(2, ingredient.getUnifOfMeasurement());
            stmt.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new ItemActionFailedException("Failed to insert ingredient: " + ingredient.getName());
        }
    }

    @Override
    public void removePantryItem(String name) 
    {
        if (!hasPantryItem(name))
            throw new ItemActionFailedException("Pantry item not found: " + name);

        String sql = "DELETE FROM pantryItems WHERE LOWER(ingredientName) = LOWER(?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) 
        {
            pstmt.setString(1, name);
            pstmt.executeUpdate();
        } 
        catch (SQLException e) 
        {
            throw new ItemActionFailedException("Failed to remove pantry item: " + name);
        }
    }
}

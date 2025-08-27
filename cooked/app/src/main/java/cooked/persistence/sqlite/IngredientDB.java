package cooked.persistence.sqlite;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import cooked.Strings;
import cooked.exceptions.ItemActionFailedException;
import cooked.exceptions.ItemAlreadyExistsException;
import cooked.persistence.Validate;
import cooked.objects.Ingredient;
import cooked.objects.UnitType;
import cooked.persistence.IIngredientTable;

public class IngredientDB implements IIngredientTable
{
    private Connection connection;

    public IngredientDB(Connection connection) 
    {
        this.connection = connection;
    }

    /**
     * Returns an immutable list of all ingredients in ingredient table that contain entered name 
     */
    public List<Ingredient> getIngredientsContaining(String name) 
    {
        Validate.notNullOrEmpty(name, Strings.ingredientNameNullOrEmpty);

        ArrayList<Ingredient> foundIngredients = new ArrayList<Ingredient>();

        String sql = "SELECT ingredientName, unitType FROM ingredients WHERE LOWER(ingredientName) LIKE LOWER(?)";
        try (PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setString(1, "%" + name + "%");
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) // Add ingredients until none are left (first call to .next() gives first element)
            {
                String unitStr = resultSet.getString("unitType");
                UnitType unit = UnitType.fromString(unitStr);
                foundIngredients.add(new Ingredient(resultSet.getString("ingredientName"), unit));
            }
        }
        catch (SQLException ex)
        {
            throw new ItemActionFailedException("Couldn't get ingredients containing " + name);
        }

        return Collections.unmodifiableList(foundIngredients); // Empty if no valid matches
    }

    /**
     * Returns Ingredient with the given name
     */
    public Ingredient getIngredient(String name)
    {
        Validate.notNullOrEmpty(name, Strings.ingredientNameNullOrEmpty);

        Ingredient foundIngredient = null;

        String sql = "SELECT ingredientName, unitType FROM ingredients WHERE LOWER(ingredientName) = LOWER(?)";
        try (PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setString(1, name);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) // Only create an ingredient object if a valid ingredient was found
            { 
                String unitStr = resultSet.getString("unitType");
                UnitType unit = UnitType.fromString(unitStr);
                foundIngredient = new Ingredient(resultSet.getString("ingredientName"),unit);
            }
        }
        catch (SQLException ex)
        {
            throw new ItemActionFailedException("Couldn't get ingredient " + name);
        }
        return foundIngredient; 
    }

    /**
     * Adds an ingredient to the table if it doesn't already exist
     */
    public void addIngredient(Ingredient ingredient)
    {
        Validate.notNull(ingredient, Strings.cannotAdd + Strings.ingredientNull);
        if (getIngredient(ingredient.getName()) != null)
            throw new ItemAlreadyExistsException(Strings.cannotAdd + Strings.ingredientExists);

        String sql = "INSERT OR IGNORE INTO ingredients (ingredientName, unitType) VALUES (?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setString(1, ingredient.getName());
            statement.setString(2, ingredient.getUnifOfMeasurement());
            statement.executeUpdate();
        }
        catch (SQLException ex)
        {
            throw new ItemActionFailedException("Couldn't add ingredient");
        }
    }
}

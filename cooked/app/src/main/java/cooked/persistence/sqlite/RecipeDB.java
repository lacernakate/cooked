package cooked.persistence.sqlite;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import cooked.Strings;
import cooked.exceptions.DatabaseConnectionErrorException;
import cooked.exceptions.ItemActionFailedException;
import cooked.exceptions.ItemNotFoundException;
import cooked.persistence.Validate;
import cooked.objects.Ingredient;
import cooked.objects.PantryItem;
import cooked.objects.Recipe;
import cooked.objects.UnitType;
import cooked.persistence.IRecipeTable;

public class RecipeDB implements IRecipeTable
{
    private Connection connection; 
    
    public RecipeDB (Connection connection)
    {
        this.connection = connection; 
    }

    public List<Recipe> findRecipesByIngredients(List<String> requiredIngredients) 
    {
        int ingredientCount = 0;
        String sql = prepQuery(ingredientCount);
        List<Recipe> recipes = new ArrayList<>();
        boolean filterByIngredients = !requiredIngredients.isEmpty();

        if (filterByIngredients) 
        {
            ingredientCount = requiredIngredients.size();
            sql = prepQuery(ingredientCount);
        } 
        else   
            sql = "SELECT DISTINCT recipeName FROM Recipes";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) 
        {
            if (filterByIngredients)
            {
                for (int i = 0; i < requiredIngredients.size(); i++)
                {
                    stmt.setString(i + 1, requiredIngredients.get(i));
                }
                stmt.setInt(requiredIngredients.size() + 1, requiredIngredients.size());
            }

            try (ResultSet rs = stmt.executeQuery()) 
            {
                boolean hasAny = rs.next();
                if (!hasAny && filterByIngredients) 
                    throw new ItemNotFoundException(Strings.noFoundRecipes);
                

                while(hasAny || rs.next())
                {
                    String recipeName = rs.getString("recipeName"); 
                    recipes.add(getRecipe(recipeName));
                    hasAny = false;
                }
            }
        }
        catch (SQLException e) 
        {
            throw new ItemNotFoundException("Failed to retrieve recipes");
        }

        return Collections.unmodifiableList(recipes);
    }

    /**
     * This method will return a recipe with exact name. 
     */
    public Recipe getRecipe(String name) 
    {
        Validate.notNullOrEmpty(name, Strings.recipeNameNullOrEmpty);

        String sql = "SELECT description, instructions, isUserOwned FROM recipes WHERE recipeName = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) 
        {
            stmt.setString(1, name);
            try (ResultSet rs = stmt.executeQuery()) 
            {
                if (rs.next()) 
                {
                    String description = rs.getString("description");
                    String instructions = rs.getString("instructions");
                    Boolean isUserOwned = rs.getBoolean("isUserOwned");
                    List<PantryItem> ingredients = getIngredientsForRecipe(name);
                    return new Recipe(name, description, instructions, isUserOwned, ingredients);
                } 
                else 
                {
                    throw new ItemNotFoundException("No recipe found with name: " + name);
                }
            }
        } 
        catch (SQLException e) 
        {
            throw new ItemNotFoundException("Failed to retrieve recipe: " + name);
        }
    }


    /**
     * Returns a list of recipes whose names contain the given substring
     */
    public List<Recipe> getUserRecipesContaining(String name) 
    {
        Validate.notNullOrEmpty(name, Strings.recipeNameNullOrEmpty);

        ArrayList<Recipe> list = new ArrayList<>(); 
        String sql = "SELECT recipeName, description, instructions, isUserOwned FROM recipes " +
                    "WHERE LOWER(recipeName) LIKE LOWER(?) AND isUserOwned = 1"; 

        try(PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            pstmt.setString(1, "%" + name + "%");
            try (ResultSet rs = pstmt.executeQuery())
            {
                while(rs.next())
                {
                    addRecipeToList (list, rs);
                }
            }
        } 
        catch(SQLException e)
        {
            throw new ItemNotFoundException("Unable to find recipe under this " + name);
        }

        return Collections.unmodifiableList(list); 
    }

    /**
     * Retrieves a list of all recipes in the database
     */
    public List<Recipe> getAllUserRecipes() 
    {
        List<Recipe> list = new ArrayList<>();
        String sql = "SELECT recipeName, description, instructions, isUserOwned FROM recipes WHERE isUserOwned = 1"; 

        try (PreparedStatement pstmt = connection.prepareStatement(sql); 
            ResultSet rs = pstmt.executeQuery())
        {
            while(rs.next())
            {
                addRecipeToList (list, rs); 
            }
        } 
        catch (SQLException e)
        {
            throw new ItemActionFailedException("Unable to retrieve all user recipes"); 
        }

        return Collections.unmodifiableList(list); 
    }

    /**
     * Adds a new recipe and itsingredient mappings into the DB
     */
    public void addRecipe(Recipe recipe) 
    {
        Validate.notNull(recipe, Strings.recipeNull);

        String sql = "INSERT INTO recipes (recipeName, description, instructions, isUserOwned) VALUES (?, ?, ?, ?) "; 
        try
        {
            connection.setAutoCommit(false);

            try(PreparedStatement pstmt = connection.prepareStatement(sql))
            {
                pstmt.setString(1, recipe.getName());
                pstmt.setString(2, recipe.getDescription()); 
                pstmt.setString(3, recipe.getInstructions());
                pstmt.setInt(4, convert(recipe.getIsUserOwned()));

                pstmt.executeUpdate(); 
            } 
            
            for (PantryItem item : recipe.getIngredients())
            {
                checkIngredientExists(item.getIngredient());
                insertIngredientInRecipe(item.getIngredient().getName(), recipe.getName(), item.getAmountOfUnits()); 
            }
            connection.commit(); 
        } 
        catch (SQLException e)
        {
            try 
            {
                connection.rollback();
            } 
            catch (SQLException ex) {}
            
            throw new ItemActionFailedException(Strings.cannotAdd + Strings.recipeExists);
        } 
        finally 
        {
            try 
            {
                connection.setAutoCommit(true);
            } 
            catch (SQLException e)
            {
                throw new DatabaseConnectionErrorException("Could not enable auto-commit on the database connection.");
            }
        }
    }

    /**
     * Removes a recipe and its ingredient mapping from the DB.
     */
    public void removeRecipe(Recipe recipe) 
    {
        Validate.notNull(recipe, Strings.recipeNull);
        
        try
        {
            connection.setAutoCommit(false);
            
            // Firsty check if recipe exists
            String checkSql = "SELECT 1 FROM recipes WHERE recipename = ?"; 

            try (PreparedStatement checkPstmt = connection.prepareStatement(checkSql))
            {
                checkPstmt.setString(1, recipe.getName());
                ResultSet rs = checkPstmt.executeQuery(); 
                if(!rs.next())
                {
                    throw new ItemActionFailedException("Recipe not found: " +recipe.getName()); 
                }
            }

            String deleteJoin = "DELETE FROM ingredientInRecipe WHERE recipename = ?"; 

            try (PreparedStatement pstmt = connection.prepareStatement(deleteJoin))
            {
                pstmt.setString(1, recipe.getName());
                pstmt.executeUpdate(); 
            }

            String deleteRecipe = "DELETE FROM recipes WHERE recipeName = ?"; 
            
            try (PreparedStatement pstmt = connection.prepareStatement(deleteRecipe))
            {
                pstmt.setString(1, recipe.getName()); 
                pstmt.executeUpdate(); 
            }

            connection.commit();
        } 
        catch (SQLException e)
        {
            try 
            {
                connection.rollback();
            } 
            catch (SQLException ex)
            {
                throw new ItemActionFailedException("Failed to rollback transaction");
            }
        } 
        finally 
        {
            try
            {
                connection.setAutoCommit(true);
            }
            catch (SQLException  e)
            {
                throw new ItemActionFailedException("Unable to remove recipe");
            }
        }

    }

    private void addRecipeToList (List <Recipe> list, ResultSet rs)
    {
        try
        {
            String recipeName = rs.getString("recipeName"); 
            String description = rs.getString("description"); 
            String instructions = rs.getString("instructions");
            Boolean isUserOwned = rs.getBoolean("isUserOwned");
            List<PantryItem> ingredients = getIngredientsForRecipe(recipeName);
            list.add(new Recipe(recipeName, description, instructions, isUserOwned, ingredients));
        }
        catch(SQLException e)
        {
            throw new ItemActionFailedException("Unable to find recipe");
        }
    }

    /**
     * Helper method inserts an ingredient to the recipe with required amount.
     */
    private void insertIngredientInRecipe(String ingredientName, String recipeName, double amount) throws SQLException 
    {
        Validate.notNullOrEmpty(ingredientName, Strings.ingredientNameNullOrEmpty);
        Validate.notNullOrEmpty(recipeName, Strings.recipeNameNullOrEmpty);
        Validate.notNegative(amount, Strings.negativeIngredient);

        String sql = "INSERT INTO ingredientInRecipe (ingredientName, recipeName, amount) VALUES (?, ?, ?)"; 

        try (PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            pstmt.setString(1, ingredientName);
            pstmt.setString(2, recipeName);
            pstmt.setDouble(3, amount); 
            pstmt.executeUpdate(); 
        }
        catch(SQLException e)
        {
            throw new ItemActionFailedException("Inserting Ingredients failed!");
        }
    }

    /**
     * Ensures an ingredient exists in the Ingredient table, insert if not.
     */
    private void checkIngredientExists(Ingredient ingredient) throws SQLException
    {
        Validate.notNull(ingredient, Strings.ingredientNull);

        String sql = "INSERT OR IGNORE INTO ingredients (ingredientName, unitType) VALUES (?, ?)"; 

        try (PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            pstmt.setString(1, ingredient.getName());
            pstmt.setString(2, ingredient.getUnifOfMeasurement());
            pstmt.executeUpdate(); 
        }
        catch(SQLException e)
        {
            throw new ItemActionFailedException("Ingredients check failed!");
        }
    }    

    /**
     * Returns ingredients and their amount for a given recipe. 
     */
    private List<PantryItem> getIngredientsForRecipe(String recipeName) throws SQLException 
    {
        Validate.notNullOrEmpty(recipeName, Strings.recipeNameNullOrEmpty);

        ArrayList<PantryItem> list = new ArrayList<>();

        String sql = "SELECT i.ingredientName, i.unitType, ir.amount FROM ingredientInRecipe ir " +
                    "JOIN ingredients i ON ir.ingredientName = i.ingredientName WHERE " +
                    "ir.recipeName = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql))
        {
            pstmt.setString(1, recipeName);
            try (ResultSet rs = pstmt.executeQuery())
            {
                while (rs.next())
                {
                    String unitStr = rs.getString("unitType");
                    UnitType unit = UnitType.fromString(unitStr);
                    Ingredient ing = new Ingredient(rs.getString("ingredientName"), unit);
                    PantryItem item = new PantryItem(ing, rs.getDouble("amount"));
                    list.add(item); 
                }
            }
        } 
        catch (SQLException e)
        {
            throw new ItemActionFailedException("Unable to find ingredients for recipe");
        }

        return Collections.unmodifiableList(list); 
    }

    private int convert (boolean toConvert)
    {
        return toConvert ? 1 : 0;
    }
    
    private String prepQuery(int ingredientCount){

        String placeholders = String.join(", ", Collections.nCopies(ingredientCount, "?"));
        String sql = "SELECT r.recipeName " +
             "FROM recipes r " +
             "JOIN ingredientInRecipe ir ON r.recipeName = ir.recipeName " +
             "JOIN ingredients i ON ir.ingredientName = i.ingredientName " +
             "WHERE i.ingredientName IN (" + placeholders + ") " +
             "GROUP BY r.recipeName " +
             "HAVING COUNT(DISTINCT i.ingredientName) = ?" +
             "ORDER BY COUNT(DISTINCT i.ingredientName)";
        return sql;
    }
}

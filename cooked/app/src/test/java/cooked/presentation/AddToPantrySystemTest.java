package cooked.presentation;

import static org.assertj.core.api.Assertions.assertThat;

import java.sql.Connection;

import javax.swing.JFrame;
import javax.swing.JPanel;

import org.assertj.swing.core.matcher.JButtonMatcher;
import org.assertj.swing.core.matcher.JTextComponentMatcher;
import org.assertj.swing.edt.GuiActionRunner;
import org.assertj.swing.fixture.FrameFixture;
import org.assertj.swing.fixture.JOptionPaneFixture;
import org.assertj.swing.junit.testcase.AssertJSwingJUnitTestCase;
import org.junit.Test;
import org.junit.jupiter.api.AfterEach;

import cooked.logic.pantry.PantryController;
import cooked.objects.PantryItem;
import cooked.persistence.ConnectionController;
import cooked.persistence.PersistenceFactory;
import cooked.persistence.PersistenceType;
import cooked.logic.recipe.RecipeController;
import cooked.logic.ingredientsearch.IngredientSearchController;

public class AddToPantrySystemTest extends AssertJSwingJUnitTestCase 
{

    private FrameFixture window;
    private PantryController pantryController;
    private Connection connection;

    @Override
    protected void onSetUp() throws Exception 
    {
        PersistenceFactory.initialize(PersistenceType.TEST, false);

        pantryController = new PantryController(
            PersistenceFactory.getIngredientPersistence(),
            PersistenceFactory.getPantryItemPersistence()
        );

        RecipeController recipeController = new RecipeController(
            PersistenceFactory.getRecipePersistence(), pantryController);

        IngredientSearchController searchController = new IngredientSearchController(
            PersistenceFactory.getIngredientPersistence(), PersistenceFactory.getRecipePersistence()
        );

        MenuPageFactory factory = new MenuPageFactory(pantryController, recipeController, searchController);
        CookedApp app = GuiActionRunner.execute(() -> new CookedApp(factory));
        window = new FrameFixture(robot(), app.getFrame());
        robot().waitForIdle();
        Thread.sleep(2000);
        window.show();
        window.target().pack();

        connection = ConnectionController.get();
        connection.setAutoCommit(false);
    }

    // Undo changes after each test
    @AfterEach
    public void teardown() throws Exception
    {
        if (connection != null && !connection.isClosed())
        {
            connection.rollback();  // Roll back everything done in the test
            connection.close();
        }
    }

    @Test
    public void testAddIngredientToPantry() throws Exception 
    {
        openPantryPage();
        addIngredient("celery", "5.0");
        assertIngredientAmount("celery", 5.0);
    }

    @Test
    public void testInvalidAmountShowsError() throws Exception 
    {
        openPantryPage();
        triggerIngredientSelection("Milk");
        enterPopupValue("abc");
        clickOkOnPopup();

        JOptionPaneFixture errorPopup = window.optionPane();
        errorPopup.requireVisible();
        assertThat(extractPopupText(errorPopup)).containsIgnoringCase("invalid input");

        errorPopup.textBox().deleteText().enterText("2.5");
        robot().waitForIdle();
        errorPopup.button(JButtonMatcher.withText("Ok")).click();
        robot().waitForIdle();

        assertIngredientAmount("Milk", 2.5);
    }

    @Test
    public void testDuplicateIngredient() throws Exception 
    {
        openPantryPage();
        addIngredient("Tomato", "1.0");
        triggerIngredientSelection("Tomato");

        JOptionPaneFixture duplicatePopup = window.optionPane();
        duplicatePopup.requireVisible();
        assertThat(extractPopupText(duplicatePopup)).containsIgnoringCase("already in your pantry");
        duplicatePopup.buttonWithText("Edit").click();

        JOptionPaneFixture editPopup = window.optionPane();
        editPopup.requireVisible();
        editPopup.textBox().deleteText().enterText("3.5");
        editPopup.button(JButtonMatcher.withText("Ok")).click();
        robot().waitForIdle();

        assertIngredientAmount("Tomato", 3.5);
    }

    private void openPantryPage() 
    {
        window.button(JButtonMatcher.withText("Pantry")).click();
        window.target().setExtendedState(JFrame.MAXIMIZED_BOTH);  
        robot().waitForIdle();
    }

    /**
     * helper to select the ingredient from dropdown but user will have to click it. 
     */
    private void triggerIngredientSelection(String name) throws InterruptedException 
    {
        window.textBox(JTextComponentMatcher.any()).deleteText().enterText(name);
        robot().waitForIdle();
        Thread.sleep(1500);
        robot().finder().findAll(c -> c instanceof JPanel && c.isShowing())
        .stream()
        .findFirst()
        .ifPresent(panel -> robot().click(panel));
        robot().waitForIdle();
    }

    /**
     * helper to add ingredient
     */
    private void addIngredient(String name, String amount) throws Exception 
    {
        triggerIngredientSelection(name);
        enterPopupValue(amount);
        clickOkOnPopup();
    }

    /**
     * Entering value in Popup 
     */
    private void enterPopupValue(String value) 
    {
        JOptionPaneFixture popup = window.optionPane();
        popup.requireVisible();
        popup.textBox().deleteText().enterText(value);
        robot().waitForIdle();
    }

    /**
     * helper for clicking Ok button
     */
    private void clickOkOnPopup() 
    {
        window.optionPane().button(JButtonMatcher.withText("Ok")).click();
        robot().waitForIdle();
    }

    /**
     * helper method just to check if the amount is as it was expected
     */
    private void assertIngredientAmount(String name, double expected) 
    {
        PantryItem item = pantryController.getAllPantryItems().stream()
            .filter(p -> p.getIngredient().getName().equalsIgnoreCase(name))
            .findFirst()
            .orElseThrow(() -> new AssertionError(name + " not found in pantry"));
        assertThat(item.getAmountOfUnits()).isEqualTo(expected);
    }

    /**
     * helper to get the Popup text as String 
     */
    private String extractPopupText(JOptionPaneFixture popup) 
    {
        Object message = popup.target().getMessage();

        if (message instanceof String string) return string;
        if (message instanceof JPanel panel)
        {
            StringBuilder stringbuilder = new StringBuilder();
            for (var comp : panel.getComponents()) 
            {
                if (comp instanceof javax.swing.JLabel label) 
                    stringbuilder.append(label.getText()).append(" ");
            }
            return stringbuilder.toString().trim();
        }
        if (message instanceof Object[] array) 
        {
            StringBuilder stringbuilder = new StringBuilder();
            for (Object object : array) stringbuilder.append(object.toString()).append(" ");
            return stringbuilder.toString().trim();
        }
        return message.toString();
    }
}

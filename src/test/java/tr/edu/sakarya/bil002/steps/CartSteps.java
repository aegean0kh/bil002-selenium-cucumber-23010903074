package tr.edu.sakarya.bil002.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.hooks.Hooks;
import tr.edu.sakarya.bil002.pages.InventoryPage;
import tr.edu.sakarya.bil002.pages.LoginPage;

public class CartSteps {

    private final LoginPage loginPage = new LoginPage(Hooks.getDriver());
    private final InventoryPage inventoryPage = new InventoryPage(Hooks.getDriver());

    @Given("user is logged in as {string} with password {string}")
    public void userIsLoggedInAs(String username, String password) {
        loginPage.open();
        loginPage.login(username, password);
    }

    @When("user adds product {string} to the cart")
    public void userAddsProductToTheCart(String productId) {
        inventoryPage.addProductBySlug(productId);
    }

    @Then("the cart badge count should be {string}")
    public void theCartBadgeCountShouldBe(String expectedCount) {
        assertEquals(expectedCount, inventoryPage.getCartBadgeCount());
    }
}
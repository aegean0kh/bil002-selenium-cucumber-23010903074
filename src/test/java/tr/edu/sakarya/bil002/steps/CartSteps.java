package tr.edu.sakarya.bil002.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.hooks.Hooks;
import tr.edu.sakarya.bil002.pages.CartPage;
import tr.edu.sakarya.bil002.pages.InventoryPage;
import tr.edu.sakarya.bil002.pages.LoginPage;

public class CartSteps {

    private LoginPage loginPage() {
        return new LoginPage(Hooks.getDriver());
    }

    private InventoryPage inventoryPage() {
        return new InventoryPage(Hooks.getDriver());
    }

    private CartPage cartPage() {
        return new CartPage(Hooks.getDriver());
    }

    @Given("user is logged in as {string} with password {string}")
    public void userIsLoggedInAs(String username, String password) {
        loginPage().open();
        loginPage().login(username, password);
        assertTrue(loginPage().isOnProductsPage(), "Giris sonrasi urunler sayfasi acilmadi");
    }

    @When("user adds {string} to the cart")
    public void userAddsToTheCart(String productName) {
        inventoryPage().addProductByName(productName);
    }

    @When("user opens the shopping cart")
    public void userOpensTheShoppingCart() {
        inventoryPage().openCart();
        assertTrue(cartPage().isOnCartPage(), "Sepet sayfasi acilmadi");
    }

    @When("user removes {string} from the cart")
    public void userRemovesFromTheCart(String productName) {
        cartPage().removeProductByName(productName);
    }

    @Then("the cart badge count should be {string}")
    public void theCartBadgeCountShouldBe(String expectedCount) {
        assertEquals(expectedCount, inventoryPage().getCartBadgeCount());
    }

    @Then("the cart should contain {string}")
    public void theCartShouldContain(String productName) {
        assertTrue(cartPage().containsProduct(productName), "Sepette beklenen urun bulunamadi: " + productName);
    }

    @Then("the cart should be empty")
    public void theCartShouldBeEmpty() {
        assertEquals(0, cartPage().getItemCount(), "Sepetin bos olmasi bekleniyordu");
    }
}

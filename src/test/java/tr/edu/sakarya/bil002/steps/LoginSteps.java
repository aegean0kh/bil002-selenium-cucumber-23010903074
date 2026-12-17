package tr.edu.sakarya.bil002.steps;

import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.hooks.Hooks;
import tr.edu.sakarya.bil002.pages.LoginPage;

public class LoginSteps {

    private LoginPage loginPage() {
        return new LoginPage(Hooks.getDriver());
    }

    @Given("user is on the login page")
    public void userIsOnTheLoginPage() {
        loginPage().open();
    }

    @When("user logs in with username {string} and password {string}")
    public void userLogsInWithUsernameAndPassword(String username, String password) {
        loginPage().login(username, password);
    }

    @Then("user should see the products page")
    public void userShouldSeeTheProductsPage() {
        assertTrue(loginPage().isOnProductsPage(), "Products sayfasina gecis yapilamadi");
    }

    @Then("an error message containing {string} should be displayed")
    public void anErrorMessageContainingShouldBeDisplayed(String expectedText) {
        String actual = loginPage().getErrorMessage();
        assertTrue(actual.contains(expectedText),
                "Beklenen hata metni bulunamadi. Beklenen: " + expectedText + " | Gerceklesen: " + actual);
    }
}

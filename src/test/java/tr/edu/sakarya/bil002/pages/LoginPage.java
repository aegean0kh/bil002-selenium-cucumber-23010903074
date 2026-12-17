package tr.edu.sakarya.bil002.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorBanner = By.cssSelector("[data-test='error']");
    private final By inventoryTitle = By.className("title");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get("https://www.saucedemo.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
    }

    public void login(String username, String password) {
        WebElement userEl = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
        userEl.clear();
        if (username != null && !username.isEmpty()) {
            userEl.sendKeys(username);
        }

        WebElement passEl = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        passEl.clear();
        if (password != null && !password.isEmpty()) {
            passEl.sendKeys(password);
        }

        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public boolean isOnProductsPage() {
        WebElement titleEl = wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryTitle));
        return "Products".equals(titleEl.getText().trim());
    }

    public String getErrorMessage() {
        WebElement banner = wait.until(ExpectedConditions.visibilityOfElementLocated(errorBanner));
        return banner.getText().trim();
    }
}

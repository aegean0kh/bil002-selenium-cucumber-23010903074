package tr.edu.sakarya.bil002.pages;

import java.time.Duration;
import java.util.List;
import java.util.Locale;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pageTitle = By.className("title");
    private final By cartItems = By.className("cart_item");
    private final By itemNames = By.className("inventory_item_name");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isOnCartPage() {
        WebElement titleEl = wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle));
        return "Your Cart".equals(titleEl.getText().trim());
    }

    public boolean containsProduct(String productName) {
        List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(itemNames));
        return items.stream().anyMatch(el -> productName.equals(el.getText().trim()));
    }

    public void removeProductByName(String productName) {
        String slug = productName.toLowerCase(Locale.ROOT).replace(" ", "-");
        By removeBtn = By.id("remove-" + slug);
        wait.until(ExpectedConditions.elementToBeClickable(removeBtn)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(removeBtn));
    }

    public int getItemCount() {
        return driver.findElements(cartItems).size();
    }
}

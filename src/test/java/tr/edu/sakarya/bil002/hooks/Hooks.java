package tr.edu.sakarya.bil002.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Hooks {

    private static WebDriver driver;

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080", "--no-sandbox", "--disable-dev-shm-usage");
        } else {
            options.addArguments("--start-maximized");
        }
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--incognito", "--disable-notifications", "--disable-features=PasswordLeakDetection");
        driver = new ChromeDriver(options);
    }

    @After
    public void tearDown(Scenario scenario) {
        if (driver != null) {
            if (scenario.isFailed() && driver instanceof TakesScreenshot screenshotDriver) {
                byte[] png = screenshotDriver.getScreenshotAs(OutputType.BYTES);
                scenario.attach(png, "image/png", scenario.getName());
                try {
                    Path dir = Path.of("target", "screenshots");
                    Files.createDirectories(dir);
                    String safeName = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");
                    Files.write(dir.resolve(safeName + ".png"), png);
                } catch (IOException ignored) {
                    // Ekran goruntusu yazilamasa da driver kapatilmalidir
                }
            }
            driver.quit();
            driver = null;
        }
    }

    public static WebDriver getDriver() {
        return driver;
    }
}

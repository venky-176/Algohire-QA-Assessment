
package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    // Website URL
    protected final String BASE_URL =
            "https://automationintesting.online/";

    @BeforeMethod
    public void setUp() {

        // Configure Chrome
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--window-size=1366,900");

        // Launch browser
        driver = new ChromeDriver(options);

        // Configure explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Open application
        driver.get(BASE_URL);
    }

    @AfterMethod
    public void tearDown() {

        // Close browser after each test
        if (driver != null) {
            driver.quit();
        }
    }
}

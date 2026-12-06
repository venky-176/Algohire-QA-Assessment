
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By roomCards = By.cssSelector(".room-card");

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }



    public void clickBookNow(String roomName) {

        wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(roomCards)
        );

        for (WebElement room : driver.findElements(roomCards)) {

            String name = room.findElement(
                    By.cssSelector(".card-title")
            ).getText().trim();

            if (name.equalsIgnoreCase(roomName)) {

                WebElement bookNow = room.findElement(
                        By.cssSelector("a.btn-primary")
                );

                // Scroll the button into view
                ((JavascriptExecutor) driver).executeScript(
                        "window.scrollTo(0, arguments[0].getBoundingClientRect().top + window.scrollY - 150);",
                        bookNow
                );

                // Wait for the button to become visible
                wait.until(
                        ExpectedConditions.visibilityOf(bookNow)
                );

                // Wait for the button to be enabled
                wait.until(
                        ExpectedConditions.elementToBeClickable(bookNow)
                );

                // Perform normal Selenium click
                bookNow.click();

                // Wait until navigation occurs
                wait.until(
                        ExpectedConditions.urlContains("/reservation/")
                );

                return;
            }
        }

        throw new RuntimeException("Room not found: " + roomName);
    }


}


package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
public class ContactPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By name = By.cssSelector("[data-testid='ContactName']");
    private By email = By.cssSelector("[data-testid='ContactEmail']");
    private By phone = By.cssSelector("[data-testid='ContactPhone']");
    private By subject = By.cssSelector("[data-testid='ContactSubject']");
    private By message = By.cssSelector("[data-testid='ContactDescription']");

    private By submitButton = By.xpath("//button[normalize-space()='Submit']");

    private By successMessage = By.xpath(
            "//h3[contains(text(),'Thanks for getting in touch')]"
    );

    public ContactPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void enterContactDetails(
            String customerName,
            String customerEmail,
            String customerPhone,
            String customerSubject,
            String customerMessage) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(name))
                .sendKeys(customerName);

        driver.findElement(email).sendKeys(customerEmail);
        driver.findElement(phone).sendKeys(customerPhone);
        driver.findElement(subject).sendKeys(customerSubject);
        driver.findElement(message).sendKeys(customerMessage);
    }


    public void submitForm() {

        WebElement submit = wait.until(
                ExpectedConditions.presenceOfElementLocated(submitButton)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center', inline:'nearest'});",
                submit
        );

        // Get button position
        Object position = js.executeScript(
                "return arguments[0].getBoundingClientRect().toJSON();",
                submit
        );

        System.out.println("Button position: " + position);

        // Identify the element covering the button
        Object coveringElement = js.executeScript(
                "const r = arguments[0].getBoundingClientRect();" +
                        "return document.elementFromPoint(" +
                        "r.left + r.width/2, r.top + r.height/2).outerHTML;",
                submit
        );

        System.out.println("Element at button position: " + coveringElement);

        System.out.println("Button displayed: " + submit.isDisplayed());
        System.out.println("Button enabled: " + submit.isEnabled());

        // Do not click yet; inspect the diagnostic output first.
    }


    public String getSuccessMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(successMessage)
        ).getText();
    }
}

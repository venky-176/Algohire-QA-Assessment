
package tests;

import base.BaseTest;
import pages.ContactPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactFormTest extends BaseTest {

    @Test
    public void verifyContactFormSubmission() {

        ContactPage contactPage =
                new ContactPage(driver, wait);

        contactPage.enterContactDetails(
                "QA Automation",
                "qa.automation@example.com",
                "919876543210",
                "Automation Test",
                "This is a valid test message submitted through Selenium automation."
        );
        contactPage.submitForm();

        String actualMessage = contactPage.getSuccessMessage();

        Assert.assertTrue(
                actualMessage.contains("Thanks for getting in touch"),
                "Contact form success message was not displayed"
        );
    }
}

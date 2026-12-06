
package tests;

import base.BaseTest;
import pages.AdminLoginPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AdminLoginTest extends BaseTest {

    @Test
    public void verifyAdminLoginWithInvalidCredentials() {

        driver.get(BASE_URL + "admin");

        AdminLoginPage adminPage =
                new AdminLoginPage(driver, wait);

        adminPage.login(
                "invalid_user",
                "wrong_password"
        );

        String error = adminPage.getErrorMessage();

        Assert.assertEquals(
                error,
                "Invalid credentials",
                "Expected invalid credentials message"
        );
    }
}
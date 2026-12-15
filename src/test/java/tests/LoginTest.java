package tests;

import base.BaseTest;
import pages.LoginPage;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Feature("Login")
public class LoginTest extends BaseTest {

    @Test(groups = {"smoke"}, priority = 1, description = "A valid login TC")
    @Severity(SeverityLevel.BLOCKER)
    public void validUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), "Didn't login right");
    }

    @DataProvider(name = "badLogin")
    public Object[][] loginDataProvider() {
        return new Object[][]{
                {"locked_out_user", "secret_sauce", "locked out"},
                {"standard_user", "wrong_password", "do not match"},
                {"", "", "Username is required"}
        };
    }

    @Test(groups = "hotfix", priority = 2, dataProvider = "badLogin", description = "Different login TCs")
    @Severity(SeverityLevel.NORMAL)
    public void badLogin(String username, String password, String expectedError) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);
        Assert.assertFalse(driver.getCurrentUrl().contains("inventory.html"), "Bad login should not log in");
        Assert.assertTrue(loginPage.errorMessage().contains(expectedError),
                "Wrong error: " + loginPage.errorMessage());
    }
}

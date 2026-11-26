package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.JsonDataReader;

public class LoginTests extends BaseTest {

    @DataProvider(name = "validLoginData")
    public Object[][] getValidLoginData() {
        return new Object[][]{
                {
                        JsonDataReader.getTestData("validLogin", "username"),
                        JsonDataReader.getTestData("validLogin", "password")
                }
        };
    }

    @DataProvider(name = "invalidLoginData")
    public Object[][] getInvalidLoginData() {
        return new Object[][]{
                {
                        JsonDataReader.getTestData("invalidLogin", "username"),
                        JsonDataReader.getTestData("invalidLogin", "password")
                }
        };
    }

    @Test(priority = 1, dataProvider = "validLoginData", description = "Test Case #1: Login with valid credentials")
    @Description("Verify user can login with valid credentials and see Dashboard")
    public void testValidLogin(String username, String password) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(username, password);

        DashboardPage dashboardPage = new DashboardPage(getDriver());
        Assert.assertTrue(dashboardPage.isDashboardHeaderDisplayed(),
                "Dashboard header is not displayed");
        Assert.assertTrue(getDriver().getCurrentUrl().contains("/dashboard/index"),
                "URL does not contain /dashboard/index");
    }


    @Test(priority = 2, dataProvider = "invalidLoginData", description = "Test Case #2: Login with invalid credentials")
    @Description("Verify error message is displayed when logging in with invalid credentials")
    public void testInvalidLogin(String username, String password) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(username, password);

        Assert.assertEquals(loginPage.getInvalidCredentialsMessage(), "Invalid credentials",
                "Invalid credentials error message mismatch!");
    }

    @Test(priority = 3, description = "Test Case #3: Login with empty fields")
    @Description("Verify 'Required' validation messages appear under both username and password fields")
    public void testEmptyFieldsLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.clickLogin();

        Assert.assertEquals(loginPage.getRequiredMessagesCount(), 2,
                "Expected 'Required' validation messages under both fields!");
    }
}

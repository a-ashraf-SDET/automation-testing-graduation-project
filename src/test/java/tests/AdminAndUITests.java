package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AdminPage;
import pages.DashboardPage;
import pages.LoginPage;
import utils.JsonDataReader;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class AdminAndUITests extends BaseTest {

    private DashboardPage dashboardPage;

    @BeforeMethod
    public void loginToDashboard() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(
                JsonDataReader.getTestData("validLogin", "username"),
                JsonDataReader.getTestData("validLogin", "password")
        );
        dashboardPage = new DashboardPage(getDriver());
    }

    @Test(priority = 1, description = "Test Case #9: Admin Module - Navigate to Add User Page")
    @Description("Verify navigating to Admin -> Add opens form with User Role, Employee Name, Username, and Password fields")
    public void testAdminAddUserForm() {
        dashboardPage.navigateToAdmin();
        AdminPage adminPage = new AdminPage(getDriver());
        adminPage.clickAddButton();

        Assert.assertTrue(adminPage.areAddUserFormFieldsDisplayed(),
                "One or more required fields on Add User page are missing!");
    }

    @Test(priority = 2, description = "Test Case #10: Verify Footer Copyright Text & Link")
    @Description("Verify footer contains 'OrangeHRM, Inc' and clicking it opens official site in a new tab")
    public void testFooterCopyrightAndLink() {
        dashboardPage.scrollToFooter();
        String footer = dashboardPage.getFooterText();
        Assert.assertTrue(footer.contains("OrangeHRM, Inc"),
                "Footer text does not contain 'OrangeHRM, Inc'! Actual: " + footer);

        String originalWindow = getDriver().getWindowHandle();
        dashboardPage.clickFooterLink();

        Set<String> allWindows = getDriver().getWindowHandles();
        Assert.assertTrue(allWindows.size() > 1, "Footer link did not open in a new tab!");

        for (String window : allWindows) {
            if (!window.equals(originalWindow)) {
                getDriver().switchTo().window(window);
                break;
            }
        }

        Assert.assertTrue(getDriver().getCurrentUrl().contains("orangehrm.com"),
                "New tab URL does not point to OrangeHRM official website!");
    }

    @Test(priority = 3, description = "Test Case #11: Sidebar Menu Navigation Verification")
    @Description("Verify main sidebar modules (Admin, PIM, Leave, Time, Recruitment, My Info, Performance, Dashboard) are visible")
    public void testSidebarMenuItems() {
        List<String> actualModules = dashboardPage.getSidebarMenuNames();
        List<String> expectedModules = Arrays.asList(
                "Admin", "PIM", "Leave", "Time", "Recruitment", "My Info", "Performance", "Dashboard"
        );

        for (String expected : expectedModules) {
            Assert.assertTrue(actualModules.contains(expected),
                    "Sidebar menu is missing expected module: " + expected);
        }
    }
}

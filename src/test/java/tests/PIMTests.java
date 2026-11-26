package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import pages.PIMPage;
import utils.JsonDataReader;

public class PIMTests extends BaseTest {

    private DashboardPage dashboardPage;
    private PIMPage pimPage;

    @BeforeMethod
    public void loginAndNavigateToPIM() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(
                JsonDataReader.getTestData("validLogin", "username"),
                JsonDataReader.getTestData("validLogin", "password")
        );
        dashboardPage = new DashboardPage(getDriver());
        dashboardPage.navigateToPIM();
        pimPage = new PIMPage(getDriver());
    }

    @DataProvider(name = "existingEmployeeData")
    public Object[][] getExistingEmployeeData() {
        return new Object[][]{
                {JsonDataReader.getTestData("searchEmployee", "existingEmployee")}
        };
    }

    @DataProvider(name = "nonExistingEmployeeData")
    public Object[][] getNonExistingEmployeeData() {
        return new Object[][]{
                {JsonDataReader.getTestData("searchEmployee", "nonExistingEmployee")}
        };
    }

    @DataProvider(name = "newEmployeeData")
    public Object[][] getNewEmployeeData() {
        return new Object[][]{
                {
                        JsonDataReader.getTestData("newEmployee", "firstName"),
                        JsonDataReader.getTestData("newEmployee", "lastName")
                }
        };
    }

    @Test(priority = 1, dataProvider = "existingEmployeeData", description = "Test Case #4: Search Existing Employee")
    @Description("Verify searching for an existing employee displays matching record in results table")
    public void testSearchExistingEmployee(String employeeName) {
        pimPage.clickEmployeeList();
        pimPage.searchEmployeeByName(employeeName);
        Assert.assertTrue(pimPage.isEmployeeInResults(employeeName),
                "Existing employee was not found in the search results!");
    }

    @Test(priority = 2, dataProvider = "nonExistingEmployeeData", description = "Test Case #5: Search Non-Existing Employee")
    @Description("Verify searching for a non-existing employee displays 'No Records Found'")
    public void testSearchNonExistingEmployee(String randomName) {
        pimPage.clickEmployeeList();
        pimPage.searchEmployeeByName(randomName);
        Assert.assertTrue(pimPage.isNoRecordsFoundDisplayed(),
                "'No Records Found' message was not displayed!");
    }

    @Test(priority = 3, description = "Test Case #6: Navigate to Add Employee Page")
    @Description("Verify Add Employee page loads and First Name & Last Name fields are visible")
    public void testNavigateToAddEmployee() {
        pimPage.clickAddEmployee();
        Assert.assertTrue(pimPage.areAddEmployeeFieldsDisplayed(),
                "First Name and Last Name fields are not visible on Add Employee page!");
    }

    @Test(priority = 4, description = "Test Case #7: Add Employee - Missing Required Field")
    @Description("Verify 'Required' validation message appears when First Name is left empty")
    public void testAddEmployeeMissingFirstName() {
        pimPage.clickAddEmployee();
        pimPage.enterEmployeeDetails("", "TestLastName");
        pimPage.clickSave();
        Assert.assertEquals(pimPage.getFirstNameRequiredError(), "Required",
                "Expected 'Required' validation error under First Name!");
    }

    @Test(priority = 5, dataProvider = "newEmployeeData", description = "Test Case #8: Add Employee - Full End-to-End Flow")
    @Description("Add a new employee, verify Personal Details page, then search and find them in Employee List")
    public void testAddEmployeeEndToEnd(String firstName, String lastName) {
        // Add unique suffix so repeated runs never collide
        String uniqueFirstName = firstName + System.currentTimeMillis() % 10000;

        pimPage.clickAddEmployee();
        pimPage.enterEmployeeDetails(uniqueFirstName, lastName);
        pimPage.clickSave();

        Assert.assertTrue(pimPage.isPersonalDetailsDisplayed(),
                "Personal Details page did not load after saving new employee!");

        pimPage.clickEmployeeList();
        pimPage.searchEmployeeByName(uniqueFirstName);
        Assert.assertTrue(pimPage.isEmployeeInResults(uniqueFirstName),
                "Newly added employee was not found in Employee List!");
    }
}

package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class PIMPage extends BasePage {

    // Navigation Tabs
    private final By employeeListTab = By.xpath("//a[text()='Employee List']");
    private final By addEmployeeTab = By.xpath("//a[text()='Add Employee']");

    // Search Employee Locators
    private final By employeeNameSearchInput = By.xpath("//label[text()='Employee Name']/../following-sibling::div//input");
    private final By searchButton = By.cssSelector("button[type='submit']");
    private final By tableRows = By.cssSelector(".oxd-table-body .oxd-table-card");
    private final By noRecordsFoundMessage = By.xpath("//span[text()='No Records Found']");

    // Add Employee Locators
    private final By formLoader = By.cssSelector(".oxd-form-loader");
    private final By firstNameField = By.name("firstName");
    private final By lastNameField = By.name("lastName");
    private final By saveButton = By.cssSelector("button[type='submit']");
    private final By requiredErrorMessage = By.cssSelector(".oxd-input-field-error-message");
    private final By personalDetailsHeader = By.xpath("//h6[text()='Personal Details']");

    public PIMPage(WebDriver driver) {
        super(driver);
    }

    @Step("Click Employee List tab")
    public void clickEmployeeList() {
        click(employeeListTab);
    }

    @Step("Click Add Employee tab")
    public void clickAddEmployee() {
        click(addEmployeeTab);
    }

    @Step("Search for employee: {name}")
    public void searchEmployeeByName(String name) {
        type(employeeNameSearchInput, name);
        click(searchButton);
    }

    public boolean isEmployeeInResults(String expectedName) {
        try {
            waitForVisibility(tableRows);
            List<WebElement> rows = driver.findElements(tableRows);
            for (WebElement row : rows) {
                if (row.getText().toLowerCase().contains(expectedName.toLowerCase())) {
                    return true;
                }
            }
        } catch (Exception e) {
            return false;
        }
        return false;
    }

    public boolean isNoRecordsFoundDisplayed() {
        return isDisplayed(noRecordsFoundMessage);
    }

    public boolean areAddEmployeeFieldsDisplayed() {
        return isDisplayed(firstNameField) && isDisplayed(lastNameField);
    }

    @Step("Enter First Name: {firstName} and Last Name: {lastName}")
    public void enterEmployeeDetails(String firstName, String lastName) {
        if (firstName != null && !firstName.isEmpty()) {
            type(firstNameField, firstName);
        }
        if (lastName != null && !lastName.isEmpty()) {
            type(lastNameField, lastName);
        }
    }

    @Step("Click Save button")
    public void clickSave() {
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.invisibilityOfElementLocated(formLoader));
        click(saveButton);
    }


    public String getFirstNameRequiredError() {
        return getText(requiredErrorMessage);
    }

    public boolean isPersonalDetailsDisplayed() {
        return isDisplayed(personalDetailsHeader);
    }
}

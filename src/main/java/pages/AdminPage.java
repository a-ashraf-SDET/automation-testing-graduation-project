package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage extends BasePage {

    // Locators
    private final By addButton = By.xpath("//button[normalize-space()='Add']");
    private final By userRoleLabel = By.xpath("//label[text()='User Role']");
    private final By employeeNameLabel = By.xpath("//label[text()='Employee Name']");
    private final By usernameLabel = By.xpath("//label[text()='Username']");
    private final By passwordLabel = By.xpath("//label[text()='Password']");

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    @Step("Click Add User button")
    public void clickAddButton() {
        click(addButton);
    }

    public boolean areAddUserFormFieldsDisplayed() {
        return isDisplayed(userRoleLabel)
                && isDisplayed(employeeNameLabel)
                && isDisplayed(usernameLabel)
                && isDisplayed(passwordLabel);
    }
}

package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    // Locators
    private final By usernameField = By.name("username");
    private final By passwordField = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By invalidCredentialsError = By.cssSelector(".oxd-alert-content-text");
    private final By requiredFieldErrors = By.cssSelector(".oxd-input-field-error-message");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Enter username: {username}")
    public void enterUsername(String username) {
        if (username != null && !username.isEmpty()) {
            type(usernameField, username);
        }
    }

    @Step("Enter password")
    public void enterPassword(String password) {
        if (password != null && !password.isEmpty()) {
            type(passwordField, password);
        }
    }

    @Step("Click Login button")
    public void clickLogin() {
        click(loginButton);
    }

    @Step("Login with username: {username}")
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getInvalidCredentialsMessage() {
        return getText(invalidCredentialsError);
    }

    public int getRequiredMessagesCount() {
        waitForVisibility(requiredFieldErrors);
        return driver.findElements(requiredFieldErrors).size();
    }
}

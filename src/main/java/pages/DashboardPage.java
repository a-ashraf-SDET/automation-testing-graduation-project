package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class DashboardPage extends BasePage {

    // Locators
    private final By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
    private final By sidebarMenuItems = By.cssSelector(".oxd-main-menu-item--name");
    private final By pimMenuLink = By.xpath("//span[text()='PIM']");
    private final By adminMenuLink = By.xpath("//span[text()='Admin']");
    private final By footerText = By.cssSelector(".oxd-layout-footer");
    private final By footerLink = By.cssSelector(".oxd-layout-footer a");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDashboardHeaderDisplayed() {
        return isDisplayed(dashboardHeader);
    }

    public List<String> getSidebarMenuNames() {
        waitForVisibility(sidebarMenuItems);
        List<WebElement> items = driver.findElements(sidebarMenuItems);
        return items.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    @Step("Navigate to PIM module")
    public void navigateToPIM() {
        click(pimMenuLink);
    }

    @Step("Navigate to Admin module")
    public void navigateToAdmin() {
        click(adminMenuLink);
    }

    @Step("Scroll to footer")
    public void scrollToFooter() {
        scrollToBottom();
    }

    public String getFooterText() {
        return getText(footerText);
    }

    @Step("Click OrangeHRM footer link")
    public void clickFooterLink() {
        click(footerLink);
    }
}

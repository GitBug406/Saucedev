package pom_pages;

import org.openqa.selenium.By;
import util.BaseUtil;

public class LoginPage extends BaseUtil {

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public void enterUsername(String username) {
        getDriver().findElement(usernameField).clear();
        getDriver().findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        getDriver().findElement(passwordField).clear();
        getDriver().findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        getDriver().findElement(loginButton).click();
    }

    public String getErrorMessage() {
        return getDriver().findElement(errorMessage).getText();
    }
}
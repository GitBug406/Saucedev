package stepdefinitions;

import io.cucumber.java.en.*;
import org.junit.Assert;
import pom_pages.LoginPage;

public class LoginSteps extends LoginPage {

    @Given("I open the SauceDemo login page")
    public void i_open_the_sauce_demo_login_page() {
        getDriver().get("https://www.saucedemo.com/");
    }

    @When("I login with username {string} and password {string}")
    public void i_login_with_username_and_password(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    @Then("I should see {string}")
    public void i_should_see(String expectedResult) {
        if (expectedResult.equalsIgnoreCase("Products")) {
            Assert.assertTrue(getDriver().getCurrentUrl().contains("inventory.html"));
        } else {
            Assert.assertTrue(getErrorMessage().contains(expectedResult));
        }
    }
}
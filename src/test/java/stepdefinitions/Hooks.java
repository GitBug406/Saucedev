package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import util.BaseUtil;

public class Hooks extends BaseUtil  {

    @Before
    public void setupBrowser() {
        getDriver(); // triggers WebDriver init
    }

    @After
    public void closeBrowser() {
        quitDriver(); // clean shutdown
    }
}
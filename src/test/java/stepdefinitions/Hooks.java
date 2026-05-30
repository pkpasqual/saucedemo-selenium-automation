package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.DriverManager;

public class Hooks {

    @Before
    public void setUp() {
        // Driver is initialized on-demand via DriverManager.getDriver()
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }
}

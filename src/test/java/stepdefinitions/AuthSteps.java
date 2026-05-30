package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.InventoryPage;
import utils.DriverManager;
import utils.TestData;

public class AuthSteps {
    private final WebDriver driver = DriverManager.getDriver();
    private final LoginPage loginPage = new LoginPage(driver);
    private final InventoryPage inventoryPage = new InventoryPage(driver);

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        loginPage.navigateTo(TestData.BASE_URL);
    }

    @When("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials() {
        loginPage.login(
            TestData.User.STANDARD.getUsername(),
            TestData.User.STANDARD.getPassword()
        );
    }

    @Then("the user should be redirected to the product catalog")
    public void theUserShouldBeRedirectedToTheProductCatalog() {
        Assertions.assertTrue(inventoryPage.isOnInventoryPage(), 
            "User was not redirected to the product catalog inventory page!");
    }

    @When("the user logs in with invalid credentials")
    public void theUserLogsInWithInvalidCredentials() {
        loginPage.login(
            TestData.User.INVALID.getUsername(),
            TestData.User.INVALID.getPassword()
        );
    }

    @Then("the user should see an authentication error message {string}")
    public void theUserShouldSeeAnAuthenticationErrorMessage(String expectedMessage) {
        Assertions.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message was not displayed!");
        Assertions.assertEquals(expectedMessage, loginPage.getErrorMessage(), "Error message text does not match!");
    }

    @When("the user attempts to log in as a locked out user")
    public void theUserAttemptsToLogInAsALockedOutUser() {
        loginPage.login(
            TestData.User.LOCKED_OUT.getUsername(),
            TestData.User.LOCKED_OUT.getPassword()
        );
    }

    @When("the user attempts to access the product catalog page directly")
    public void theUserAttemptsToAccessTheProductCatalogPageDirectly() {
        loginPage.navigateDirectlyToInventory();
    }

    @Then("the user should be redirected to the login page")
    public void theUserShouldBeRedirectedToTheLoginPage() {
        String currentUrl = driver.getCurrentUrl();
        Assertions.assertTrue(currentUrl.contains("saucedemo.com") && !currentUrl.contains("inventory.html"),
            "User was not redirected to the login page! Current URL: " + currentUrl);
    }

    @And("the user clears the error and logs in with valid credentials")
    public void theUserClearsTheErrorAndLogsInWithValidCredentials() {
        loginPage.clearError();
        loginPage.login(
            TestData.User.STANDARD.getUsername(),
            TestData.User.STANDARD.getPassword()
        );
    }
}

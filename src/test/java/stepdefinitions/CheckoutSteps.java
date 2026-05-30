package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import pages.*;
import utils.DriverManager;

public class CheckoutSteps {
    private final WebDriver driver = DriverManager.getDriver();
    private final InventoryPage inventoryPage = new InventoryPage(driver);
    private final CartPage cartPage = new CartPage(driver);
    private final CheckoutInformationPage checkoutInfoPage = new CheckoutInformationPage(driver);
    private final CheckoutOverviewPage checkoutOverviewPage = new CheckoutOverviewPage(driver);
    private final CheckoutSuccessPage checkoutSuccessPage = new CheckoutSuccessPage(driver);

    @And("the user has added {string} to the cart")
    public void theUserHasAddedToTheCart(String productName) {
        inventoryPage.addProductToCart(productName);
    }

    @When("the user proceeds to checkout")
    public void theUserProceedsToCheckout() {
        inventoryPage.goToCart();
        cartPage.clickCheckout();
    }

    @And("the user enters checkout information with first name {string}, last name {string}, and postal code {string}")
    public void theUserEntersCheckoutInformationWithFirstNameLastNameAndPostalCode(String firstName, String lastName, String postalCode) {
        checkoutInfoPage.fillInformation(firstName, lastName, postalCode);
        checkoutInfoPage.clickContinue();
    }

    @And("the user reviews the checkout summary")
    public void theUserReviewsTheCheckoutSummary() {
        Assertions.assertTrue(driver.getCurrentUrl().contains("checkout-step-two.html"), "Not on Checkout Step Two page!");
    }

    @And("the user completes the checkout")
    public void theUserCompletesTheCheckout() {
        checkoutOverviewPage.clickFinish();
    }

    @Then("the user should see a successful checkout confirmation message")
    public void theUserShouldSeeASuccessfulCheckoutConfirmationMessage() {
        Assertions.assertTrue(driver.getCurrentUrl().contains("checkout-complete.html"), "Not on checkout success page!");
        Assertions.assertEquals("Thank you for your order!", checkoutSuccessPage.getSuccessHeader(), "Header does not match!");
        Assertions.assertTrue(checkoutSuccessPage.getSuccessText().contains("Your order has been dispatched"), "Body text does not match!");
    }

    @And("the user attempts to continue without entering first name")
    public void theUserAttemptsToContinueWithoutEnteringFirstName() {
        checkoutInfoPage.clickContinue();
    }

    @Then("the user should see a checkout error {string}")
    public void theUserShouldSeeACheckoutError(String expectedMessage) {
        Assertions.assertTrue(checkoutInfoPage.isErrorMessageDisplayed(), "Error message was not displayed!");
        Assertions.assertEquals(expectedMessage, checkoutInfoPage.getErrorMessage(), "Error message text does not match!");
    }

    @When("the user enters first name {string} but leaves last name blank")
    public void theUserEntersFirstNameButLeavesLastNameBlank(String firstName) {
        checkoutInfoPage.enterFirstName(firstName);
        checkoutInfoPage.enterLastName("");
        checkoutInfoPage.enterPostalCode("12345");
    }

    @And("the user attempts to continue")
    public void theUserAttemptsToContinue() {
        checkoutInfoPage.clickContinue();
    }

    @When("the user enters last name {string} but leaves postal code blank")
    public void theUserEntersLastNameButLeavesPostalCodeBlank(String lastName) {
        checkoutInfoPage.enterLastName(lastName);
        checkoutInfoPage.enterPostalCode("");
    }

    @And("the user cancels checkout")
    public void theUserCancelsCheckout() {
        checkoutInfoPage.clickCancel();
    }

    @Then("the user should be returned to the cart page")
    public void theUserShouldBeReturnedToTheCartPage() {
        Assertions.assertTrue(driver.getCurrentUrl().contains("cart.html"), "Not returned to the cart page! URL: " + driver.getCurrentUrl());
    }
}

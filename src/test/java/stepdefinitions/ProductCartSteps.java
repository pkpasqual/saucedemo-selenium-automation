package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import pages.*;
import utils.DriverManager;
import utils.TestData;
import java.util.List;

public class ProductCartSteps {
    private final WebDriver driver = DriverManager.getDriver();
    private final LoginPage loginPage = new LoginPage(driver);
    private final InventoryPage inventoryPage = new InventoryPage(driver);
    private final CartPage cartPage = new CartPage(driver);
    private final ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);
    private final CheckoutInformationPage checkoutInfoPage = new CheckoutInformationPage(driver);
    private final CheckoutOverviewPage checkoutOverviewPage = new CheckoutOverviewPage(driver);

    @Given("the user is logged in to the application")
    public void theUserIsLoggedInToTheApplication() {
        loginPage.navigateTo(TestData.BASE_URL);
        loginPage.login(
            TestData.User.STANDARD.getUsername(),
            TestData.User.STANDARD.getPassword()
        );
        Assertions.assertTrue(inventoryPage.isOnInventoryPage(), "Failed to log in!");
    }

    @When("the user adds a product to the cart")
    public void theUserAddsAProductToTheCart() {
        inventoryPage.addProductToCart("Sauce Labs Backpack");
    }

    @When("the user adds {string} to the cart")
    public void theUserAddsToTheCart(String productName) {
        inventoryPage.addProductToCart(productName);
    }

    @Then("the cart badge should show {string} item")
    @And("the cart badge should still show {string} item")
    public void theCartBadgeShouldShowItem(String count) {
        Assertions.assertTrue(inventoryPage.isCartBadgeDisplayed(), "Cart badge is not displayed!");
        Assertions.assertEquals(count, inventoryPage.getCartBadgeCount(), "Cart badge count is incorrect!");
    }

    @When("the user removes the product from the cart")
    public void theUserRemovesTheProductFromTheCart() {
        inventoryPage.removeProductFromCart("Sauce Labs Backpack");
    }

    @Then("the cart badge should not be displayed")
    public void theCartBadgeShouldNotBeDisplayed() {
        Assertions.assertFalse(inventoryPage.isCartBadgeDisplayed(), "Cart badge is still displayed!");
    }

    @When("the user adds {string} and {string} to the cart")
    public void theUserAddsAndToTheCart(String product1, String product2) {
        inventoryPage.addProductToCart(product1);
        inventoryPage.addProductToCart(product2);
    }

    @And("the user views the cart")
    public void theUserViewsTheCart() {
        inventoryPage.goToCart();
    }

    @And("the user removes {string} from the cart")
    public void theUserRemovesFromTheCart(String productName) {
        cartPage.removeItem(productName);
    }

    @Then("the cart should only contain {string}")
    public void theCartShouldOnlyContain(String productName) {
        List<String> items = cartPage.getCartItemNames();
        Assertions.assertEquals(1, items.size(), "Cart should contain exactly 1 item!");
        Assertions.assertEquals(productName, items.get(0), "Cart does not contain the expected item!");
    }

    @When("the user adds the following products to the cart:")
    public void theUserAddsTheFollowingProductsToTheCart(List<String> products) {
        for (String product : products) {
            inventoryPage.addProductToCart(product);
        }
    }

    @And("the user completes the first step of checkout with valid information")
    public void theUserCompletesTheFirstStepOfCheckoutWithValidInformation() {
        inventoryPage.goToCart();
        cartPage.clickCheckout();
        checkoutInfoPage.fillInformation("Jane", "Doe", "94103");
        checkoutInfoPage.clickContinue();
    }

    @Then("the checkout summary should display the correct item total, tax, and grand total")
    public void theCheckoutSummaryShouldDisplayTheCorrectItemTotalTaxAndGrandTotal() {
        List<Double> prices = checkoutOverviewPage.getItemPrices();
        double calculatedSubtotal = prices.stream().mapToDouble(Double::doubleValue).sum();
        double displayedSubtotal = checkoutOverviewPage.getSubtotal();
        double displayedTax = checkoutOverviewPage.getTax();
        double displayedGrandTotal = checkoutOverviewPage.getGrandTotal();

        Assertions.assertEquals(calculatedSubtotal, displayedSubtotal, 0.01, "Displayed subtotal does not match sum of individual items!");
        Assertions.assertEquals(displayedSubtotal + displayedTax, displayedGrandTotal, 0.01, "Grand total does not equal subtotal + tax!");
    }

    @And("the user navigates to the details page for {string}")
    public void theUserNavigatesToTheDetailsPageFor(String productName) {
        inventoryPage.clickProductLink(productName);
    }

    @When("the user returns to the product catalog")
    public void theUserReturnsToTheProductCatalog() {
        productDetailsPage.backToProducts();
    }
}

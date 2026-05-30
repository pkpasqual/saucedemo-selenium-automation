package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;
import java.util.stream.Collectors;

public class CartPage {
    private final WebDriver driver;

    // Locators
    private final By itemNameLabel = By.className("inventory_item_name");
    private final By checkoutButton = By.id("checkout");
    private final By continueShoppingButton = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<String> getCartItemNames() {
        List<WebElement> items = driver.findElements(itemNameLabel);
        return items.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    private String formatProductNameForId(String productName) {
        return productName.toLowerCase().replace(" ", "-");
    }

    public void removeItem(String productName) {
        String buttonId = "remove-" + formatProductNameForId(productName);
        driver.findElement(By.id(buttonId)).click();
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }

    public void clickContinueShopping() {
        driver.findElement(continueShoppingButton).click();
    }
}

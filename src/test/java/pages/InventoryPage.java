package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    private final WebDriver driver;

    // Locators
    private final By title = By.cssSelector(".title");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By cartButton = By.cssSelector(".shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isOnInventoryPage() {
        try {
            return driver.findElement(title).getText().equalsIgnoreCase("Products");
        } catch (Exception e) {
            return false;
        }
    }

    private String formatProductNameForId(String productName) {
        return productName.toLowerCase().replace(" ", "-");
    }

    public void addProductToCart(String productName) {
        String buttonId = "add-to-cart-" + formatProductNameForId(productName);
        driver.findElement(By.id(buttonId)).click();
    }

    public void removeProductFromCart(String productName) {
        String buttonId = "remove-" + formatProductNameForId(productName);
        driver.findElement(By.id(buttonId)).click();
    }

    public boolean isCartBadgeDisplayed() {
        try {
            return driver.findElement(cartBadge).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getCartBadgeCount() {
        return driver.findElement(cartBadge).getText();
    }

    public void goToCart() {
        driver.findElement(cartButton).click();
    }

    public void clickProductLink(String productName) {
        By productLink = By.xpath("//div[text()='" + productName + "']");
        driver.findElement(productLink).click();
    }
}

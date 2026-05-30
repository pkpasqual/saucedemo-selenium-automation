package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage {
    private final WebDriver driver;

    // Locators
    private final By productNameLabel = By.cssSelector(".inventory_details_name");
    private final By actionButton = By.cssSelector(".btn_inventory");
    private final By backButton = By.id("back-to-products");

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getProductName() {
        return driver.findElement(productNameLabel).getText();
    }

    public void clickActionButton() {
        driver.findElement(actionButton).click();
    }

    public String getActionButtonText() {
        return driver.findElement(actionButton).getText();
    }

    public void backToProducts() {
        driver.findElement(backButton).click();
    }
}

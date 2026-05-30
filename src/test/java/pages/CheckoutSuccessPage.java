package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutSuccessPage {
    private final WebDriver driver;

    // Locators
    private final By successHeader = By.className("complete-header");
    private final By successText = By.className("complete-text");
    private final By backHomeButton = By.id("back-to-products");

    public CheckoutSuccessPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getSuccessHeader() {
        return driver.findElement(successHeader).getText();
    }

    public String getSuccessText() {
        return driver.findElement(successText).getText();
    }

    public void clickBackHome() {
        driver.findElement(backHomeButton).click();
    }
}

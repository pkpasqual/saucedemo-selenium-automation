package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;
import java.util.stream.Collectors;

public class CheckoutOverviewPage {
    private final WebDriver driver;

    // Locators
    private final By itemNameLabel = By.className("inventory_item_name");
    private final By itemPriceLabel = By.className("inventory_item_price");
    private final By subtotalLabel = By.className("summary_subtotal_label");
    private final By taxLabel = By.className("summary_tax_label");
    private final By totalLabel = By.className("summary_total_label");
    private final By finishButton = By.id("finish");
    private final By cancelButton = By.id("cancel");

    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<String> getItemNames() {
        return driver.findElements(itemNameLabel).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<Double> getItemPrices() {
        return driver.findElements(itemPriceLabel).stream()
                .map(element -> parsePrice(element.getText()))
                .collect(Collectors.toList());
    }

    public double getSubtotal() {
        return parsePrice(driver.findElement(subtotalLabel).getText());
    }

    public double getTax() {
        return parsePrice(driver.findElement(taxLabel).getText());
    }

    public double getGrandTotal() {
        return parsePrice(driver.findElement(totalLabel).getText());
    }

    public void clickFinish() {
        driver.findElement(finishButton).click();
    }

    public void clickCancel() {
        driver.findElement(cancelButton).click();
    }

    private double parsePrice(String text) {
        String cleaned = text.replaceAll("[^0-9.]", "");
        if (cleaned.isEmpty()) {
            return 0.0;
        }
        return Double.parseDouble(cleaned);
    }
}

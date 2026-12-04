package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    private final By addBackpackToCartBtn = By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']");
    private final By checkCounterCart = By.cssSelector("[data-test='shopping-cart-badge']");
    private final By removeBackpackBtn = By.cssSelector("[data-test='remove-sauce-labs-backpack']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean inventoryPageOpen() {
        return driver.getCurrentUrl().contains("inventory.html");
    }

    public void addBackpackToCart() {
        driver.findElement(addBackpackToCartBtn).click();
        }

        public String getCartBadgeText() {
            return driver.findElement(checkCounterCart).getText();
    }

    public String getRemoveButtonText() {
        return driver.findElement(removeBackpackBtn).getText();
    }
}

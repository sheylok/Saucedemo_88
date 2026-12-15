package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Product card page
 */

public class ProductsPage extends BasePage {

    private final By addBackpackToCartBtn = By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']");
    private final By cartBadge = By.cssSelector("[data-test='shopping-cart-badge']");
    private final By cartIcon = By.cssSelector("[data-test='shopping-cart-link']");
    private final By removeBackpackBtn = By.cssSelector("[data-test='remove-sauce-labs-backpack']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean inventoryPageOpen() {
        return driver.getCurrentUrl().contains("inventory.html");
    }

    @Step("Добавить в корзину товар: {productName}")
    public void addProductToCart(String productName) {
        By productBtn = By.cssSelector("[data-test='add-to-cart-" + productName + "']");
        driver.findElement(productBtn).click();
    }

    @Step("Добавить рюкзак в корзину")
    public void addBackpackToCart() {
        driver.findElement(addBackpackToCartBtn).click();
    }

    public String getCartBadgeText() {
        return driver.findElement(cartBadge).getText();
    }

    public String getRemoveButtonText() {
        return driver.findElement(removeBackpackBtn).getText();
    }

    @Step("Открыть корзину")
    public void openCart() {
        driver.findElement(cartIcon).click();
    }
}

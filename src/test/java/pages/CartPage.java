package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Shopping cart page
 */

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean cartPageOpened() {
        return driver.getCurrentUrl().contains("cart.html");
    }

    public int getProductsCount() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.numberOfElementsToBe(productsNameInCart, 3));

        return driver.findElements(productsNameInCart).size();
    }

    public String getCheckoutButtonColor() {
        return driver.findElement(checkoutBtn).getCssValue("background-color");
    }

    public void clickCheckoutButton() {
        driver.findElement(checkoutBtn).click();
    }

    private final By productsNameInCart = By.className("inventory_item_name");
    private final By checkoutBtn = By.cssSelector("[data-test='checkout']");
}

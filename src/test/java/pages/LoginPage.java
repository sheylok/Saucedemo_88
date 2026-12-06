package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Authorization page
 */

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    private final By loginInput = By.cssSelector("#user-name");
    private final By passwordInput = By.cssSelector("#password");
    private final By submitBtn = By.cssSelector("#login-button");
    private final By error = By.cssSelector("[data-test='error']");

    public void open() {
        driver.get("https://www.saucedemo.com/");
    }

    public void login(String username, String password) {
        driver.findElement(loginInput).sendKeys(username);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(submitBtn).click();
    }

    public boolean erorrVisible() {
        return driver.findElement(error).isDisplayed();
    }

    public String getErorrText() {
        return driver.findElement(error).getText();
    }
}

package tests;

import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;
import utils.AllureScreenshotExtension;
import utils.PropertyReader;

@ExtendWith(AllureScreenshotExtension.class)

public class BaseTest {

    private static final ThreadLocal<WebDriver> DRIVER =
            new ThreadLocal<>();

    LoginPage loginPage;
    ProductsPage productsPage;
    CartPage cartPage;
    protected SoftAssertions softly;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("incognito");

        WebDriver driver = new ChromeDriver(options);
        DRIVER.set(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
        softly = new SoftAssertions();
    }
    public WebDriver getDriver() {
        return DRIVER.get();
    }

    @AfterEach
    public void tearDown() {
        WebDriver driver = DRIVER.get();

        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}

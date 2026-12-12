package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import user.User;
import user.UserFactory;

import java.util.Arrays;
import java.util.List;

import static enums.TitleNaming.PRODUCTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.*;

@Epic("Прверка добавления товаров")
@Feature("Авторизация и корзина")
@Owner("Oksana Avdyakova, TG: @Sheylok")


public class LoginTest extends BaseTest {

    @Severity(SeverityLevel.BLOCKER)
    @Story("Авторизация")

   @ParameterizedTest(name = "Проверка входа: логин {0} и пароль{1}")
    @CsvSource({
            "locked_out_user, secret_sauce, 'Epic sadface: Sorry, this user has been locked out.'",
            "Standard_user, secret_sauce, 'Epic sadface: Username and password do not match any user in this service'",
            "'', secret_sauce, 'Epic sadface: Username is required'",
            "standard_user, '', 'Epic sadface: Password is required'"
    })

    public void loginWithLockedOutUser(String username, String password, String expectedError) {
        loginPage.open();
        loginPage.login(withLockedUserPermission());

        assertTrue(loginPage.erorrVisible());
        assertEquals(loginPage.getErorrText(), expectedError);
    }

    @Test
    @TmsLink("Saucedemo_88")
    @Issue("Saucedemo_88")
    @DisplayName("Проверка авторизации с корректными данными")
    public void loginWithCorrectUser() {
        loginPage.open();
        loginPage.login(withAdminPermission());

        assertTrue(productsPage.inventoryPageOpen());
    }

    @Test
    @TmsLink("Saucedemo_88")
    @Issue("Saucedemo_88")
    @DisplayName("Проверка входа с задержкой")
    public void loginWithGlitchUser() {
        loginPage.open();
        long startTime = System.currentTimeMillis();
        loginPage.login(withGlitchUserPermission());
        assertTrue(productsPage.inventoryPageOpen());
        long duration = System.currentTimeMillis() - startTime;
        assertTrue(duration >= 5000);
    }

    @Story("Добавление товара")
    @Severity(SeverityLevel.BLOCKER)

    @Test
    @TmsLink("Saucedemo_88")
    @Issue("Saucedemo_88")
    @DisplayName("Проверка добавления товара в корзину")
    public void addItemToCart() {
        loginPage.open();
        loginPage.login(withAdminPermission());

        assertTrue(productsPage.inventoryPageOpen());

        productsPage.addBackpackToCart();
        assertEquals("1", productsPage.getCartBadgeText());
        assertEquals("Remove", productsPage.getRemoveButtonText());
    }

    @Test
    @TmsLink("Saucedemo_88")
    @Issue("Saucedemo_88")
    @DisplayName("Проверка перехода в корзину")
    public void pageCartOpened() {
        loginPage.open();
        loginPage.login(withAdminPermission());
        assertTrue(productsPage.inventoryPageOpen());

        productsPage.addBackpackToCart();
        productsPage.openCart();

        assertTrue(cartPage.cartPageOpened());
    }

    @Test
    @TmsLink("Saucedemo_88")
    @Issue("Saucedemo_88")
    @DisplayName("Проверка добавленных товаров в корзине")
    public void checkCartList() {
        loginPage.open();
        loginPage.login(withAdminPermission());
        assertTrue(productsPage.inventoryPageOpen());

        List<String> goodList = Arrays.asList(
                "sauce-labs-backpack",
                "sauce-labs-bike-light",
                "sauce-labs-bolt-t-shirt"
        );
        for (String product : goodList) {
            productsPage.addProductToCart(product);
        }

        productsPage.openCart();
        assertTrue(cartPage.cartPageOpened());

        assertEquals(3, cartPage.getProductsCount());
    }

    @Test
    @TmsLink("Saucedemo_88")
    @Issue("Saucedemo_88")
    @DisplayName("Проверка кнопки Checkout")
    public void checkoutButtonTest() {
        loginPage.open();
        loginPage.login(withAdminPermission());
        assertTrue(productsPage.inventoryPageOpen());

        productsPage.addBackpackToCart();
        productsPage.openCart();

        String expectedColor = "rgba(61, 220, 145, 1)";
        String actualColor = cartPage.getCheckoutButtonColor();
        assertEquals(expectedColor, actualColor);

        cartPage.clickCheckoutButton();
    }
}

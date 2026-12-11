package tests;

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

public class LoginTest extends BaseTest {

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
    @DisplayName("Проверка авторизации с корректными данными")
    public void loginWithCorrectUser() {
        loginPage.open();
        loginPage.login(withAdminPermission());

        assertTrue(productsPage.inventoryPageOpen());
    }

    @Test
    public void loginWithGlitchUser() {
        loginPage.open();
        long startTime = System.currentTimeMillis();
        loginPage.login(withGlitchUserPermission());
        assertTrue(productsPage.inventoryPageOpen());
        long duration = System.currentTimeMillis() - startTime;
        assertTrue(duration >= 5000);
    }

    @Test
    public void addItemToCart() {
        loginPage.open();
        loginPage.login(withAdminPermission());

        assertTrue(productsPage.inventoryPageOpen());

        productsPage.addBackpackToCart();
        assertEquals("1", productsPage.getCartBadgeText());
        assertEquals("Remove", productsPage.getRemoveButtonText());
    }

    @Test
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

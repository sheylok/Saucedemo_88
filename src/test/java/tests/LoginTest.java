package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
        loginPage.login(username, password);

        assertTrue(loginPage.erorrVisible());
        assertEquals(loginPage.getErorrText(), expectedError);
    }

    @Test
    @DisplayName("Проверка авторизации с корректными данными")
    public void loginWithCorrectUser() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        assertTrue(productsPage.inventoryPageOpen());
    }

    @Test
    public void loginWithGlitchUser() {
        loginPage.open();
        long startTime = System.currentTimeMillis();
        loginPage.login("performance_glitch_user", "secret_sauce");
        assertTrue(productsPage.inventoryPageOpen());
        long duration = System.currentTimeMillis() - startTime;
        assertTrue(duration >= 5000);
    }

    @Test
    public void addItemToCart() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        assertTrue(productsPage.inventoryPageOpen());

        productsPage.addBackpackToCart();
        assertEquals("1", productsPage.getCartBadgeText());
        assertEquals("Remove", productsPage.getRemoveButtonText());
    }
}

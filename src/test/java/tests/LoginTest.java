package tests;

import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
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
        SoftAssertions softly = new SoftAssertions();
        loginPage.open()
                .login(withAdminPermission());

        softly.assertThat(productsPage.inventoryPageOpen()).isTrue();
        softly.assertAll();
    }

    @Test
    @TmsLink("Saucedemo_88")
    @Issue("Saucedemo_88")
    @DisplayName("Проверка входа с задержкой")
    public void loginWithGlitchUser() {
        SoftAssertions softly = new SoftAssertions();
        loginPage.open();
        long startTime = System.currentTimeMillis();
        loginPage.login(withGlitchUserPermission());
        softly.assertThat(productsPage.inventoryPageOpen()).isTrue();
        long duration = System.currentTimeMillis() - startTime;
        softly.assertThat(duration >= 5000).isTrue();
        softly.assertAll();
    }

    @Story("Добавление товара")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    @TmsLink("Saucedemo_88")
    @Issue("Saucedemo_88")
    @DisplayName("Проверка добавления товара в корзину")
    public void addItemToCart() {
        SoftAssertions softly = new SoftAssertions();
        loginPage.open()
                .login(withAdminPermission());

        softly.assertThat(productsPage.inventoryPageOpen()).isTrue();

        productsPage.addBackpackToCart();
        softly.assertThat(productsPage.getCartBadgeText()).isEqualTo("1");
        softly.assertThat(productsPage.getRemoveButtonText()).isEqualTo("Remove");
        softly.assertAll();
    }

    @Test
    @TmsLink("Saucedemo_88")
    @Issue("Saucedemo_88")
    @DisplayName("Проверка перехода в корзину")
    public void pageCartOpened() {
        SoftAssertions softly = new SoftAssertions();
        loginPage.open()
                .login(withAdminPermission());
        softly.assertThat(productsPage.inventoryPageOpen()).isTrue();

        productsPage.addBackpackToCart()
                .openCart();

        softly.assertThat(cartPage.cartPageOpened()).isTrue();
        softly.assertAll();
    }

    @Test
    @TmsLink("Saucedemo_88")
    @Issue("Saucedemo_88")
    @DisplayName("Проверка добавленных товаров в корзине")
    public void checkCartList() {
        SoftAssertions softly = new SoftAssertions();
        loginPage.open()
                .login(withAdminPermission());
        softly.assertThat(productsPage.inventoryPageOpen()).isTrue();

        List<String> goodList = Arrays.asList(
                "sauce-labs-backpack",
                "sauce-labs-bike-light",
                "sauce-labs-bolt-t-shirt"
        );
        for (String product : goodList) {
            productsPage.addProductToCart(product);
        }

        productsPage.openCart();
        softly.assertThat(cartPage.cartPageOpened()).isTrue();

        softly.assertThat(cartPage.getProductsCount()).isEqualTo(3);
        softly.assertAll();
    }

    @Test
    @TmsLink("Saucedemo_88")
    @Issue("Saucedemo_88")
    @DisplayName("Проверка кнопки Checkout")
    public void checkoutButtonTest() {
        SoftAssertions softly = new SoftAssertions();
        loginPage.open()
                .login(withAdminPermission());
        softly.assertThat(productsPage.inventoryPageOpen()).isTrue();

        productsPage.addBackpackToCart()
                .openCart();

        softly.assertThat(cartPage.getCheckoutButtonColor()).isEqualTo("rgba(61, 220, 145, 1)");

        cartPage.clickCheckoutButton();
        softly.assertAll();
    }
}

package tests;

import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static enums.Colors.RED;
import static user.UserFactory.withStandardPermission;
import static utils.TestData.*;

@Epic("Интернет-магазин Saucedemo")
@Feature("Каталог товаров")
@Owner("Турчанинова Виктория, turchaninova.va@gmail.com")
public class ProductsTest extends BaseTest {

    @BeforeEach
    public void loginUser() {
        loginPage.open()
                .setLoginInput(withStandardPermission())
                .setPasswordInput(withStandardPermission())
                .login();
    }

    @Test
    @DisplayName("Добавление 1 товара в корзину")
    @Tag("Positive")
    @Severity(SeverityLevel.BLOCKER)
    public void addOneProductToCartTest() {
        System.out.println("Login correct thread: " + Thread.currentThread().getId());
        SoftAssertions softly = new SoftAssertions();

        productsPage.addProductToCart(PRODUCT_1);

        softly.assertThat(productsPage.cartCounterIsVisible())
                .as("Счетчик товаров отсутствует")
                .isTrue();
        softly.assertThat(productsPage.getCounterColor())
                .as("Неверный цвет счетчика добавленных товаров")
                .isEqualTo(RED.getRgba());
        softly.assertThat(productsPage.getCartCounterValue())
                .as("Счетчик добавленных товаров в корзину работает некорректно")
                .isEqualTo(1);
        softly.assertAll();
    }

    @Test
    @DisplayName("Добавление всех товаров в корзину")
    @Tag("Positive")
    @Severity(SeverityLevel.CRITICAL)
    public void addAllProductsToCartTest() {
        System.out.println("Login correct thread: " + Thread.currentThread().getId());
        SoftAssertions softly = new SoftAssertions();

        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }

        softly.assertThat(productsPage.cartCounterIsVisible())
                .as("Счетчик товаров отсутствует")
                .isTrue();
        softly.assertThat(productsPage.getCartCounterValue())
                .as("Счетчик добавленных товаров в корзину работает некорректно")
                .isEqualTo(goodsList.size());
        softly.assertAll();
    }
}

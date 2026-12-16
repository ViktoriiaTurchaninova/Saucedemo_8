package tests;

import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static enums.ButtonNaming.CHECKOUT;
import static enums.ButtonNaming.REMOVE;
import static enums.Colors.*;
import static enums.PageUrl.CART;
import static enums.TitleNaming.CARTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.withStandardPermission;
import static utils.TestData.*;

@Epic("Интернет-магазин Saucedemo")
@Feature("Корзина товаров")
@Owner("Турчанинова Виктория, turchaninova.va@gmail.com")
public class CartTest extends BaseTest {

    @BeforeEach
    public void loginUser() {
        loginPage.open()
                .setLoginInput(withStandardPermission())
                .setPasswordInput(withStandardPermission())
                .login();
    }

    @Test
    @DisplayName("Проверка наличия всех добавленных товаров в корзину")
    @Tag("Positive")
    @Severity(SeverityLevel.BLOCKER)
    public void addAllProductsToCart() {
        System.out.println("Login correct thread: " + Thread.currentThread().getId());
        SoftAssertions softly = new SoftAssertions();

        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }
        productsPage.openCart();

        softly.assertThat(cartPage.titleIsVisible())
                .as("Заголовок не отображается на странице")
                .isTrue();
        softly.assertThat(cartPage.getTextTitle())
                .as("Неверный текст заголовка страницы")
                .isEqualTo(CARTS.getDisplayName());
        softly.assertThat(cartPage.getCurrentUrl().contains(CART.getPageUrl()))
                .as("Текущий URL страницы не соответствует ожидаемому")
                .isTrue();
        softly.assertThat(cartPage.getProductsNames().equals(goodsList))
                .as("Список товаров в корзине не соотвествует ожидаемому")
                .isTrue();
        softly.assertAll();
    }

    @Test
    @DisplayName("Проверка наличия кнопки Remove у каждого добавленного товара в корзину")
    @Tag("Positive")
    @Severity(SeverityLevel.CRITICAL)
    public void checkRemoveButtonForAllProductsTest() {
        System.out.println("Login correct thread: " + Thread.currentThread().getId());
        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }
        productsPage.openCart();

        for (String goods : goodsList) {
            assertTrue(cartPage.removeButtonIsVisible(goods));
        }
    }

    @Test
    @DisplayName("Проверка отображения и визуала кнопки Remove")
    @Tag("Positive")
    @Severity(SeverityLevel.NORMAL)
    public void checkRemoveButtonTest() {
        System.out.println("Login correct thread: " + Thread.currentThread().getId());
        SoftAssertions softly = new SoftAssertions();

        productsPage.addProductToCart(PRODUCT_1)
                .openCart();

        softly.assertThat(cartPage.removeButtonIsVisible(PRODUCT_1))
                .as("Кнопка Remove отсутствует на странице")
                .isTrue();
        softly.assertThat(cartPage.getTextRemoveButton(PRODUCT_1))
                .as("Неверный текст кнопки Remove")
                .isEqualTo(REMOVE.getButtonName());
        softly.assertThat(cartPage.getColorBackgroundRemoveButton(PRODUCT_1))
                .as("Неверный цвет заливки кнопки Remove")
                .isEqualTo(WHITE.getRgba());
        softly.assertThat(cartPage.getColorBorderRemoveButton(PRODUCT_1))
                .as("Неверный цвет границы кнопки Remove")
                .isEqualTo(RED.getRgba());
        softly.assertAll();
    }

    @Test
    @DisplayName("Проверка отображения и визуала кнопки Checkout")
    @Tag("Positive")
    @Severity(SeverityLevel.CRITICAL)
    public void checkCheckoutButtonTest() {
        System.out.println("Login correct thread: " + Thread.currentThread().getId());
        SoftAssertions softly = new SoftAssertions();

        productsPage.addProductToCart(PRODUCT_3)
                .openCart();

        softly.assertThat(cartPage.checkoutButtonIsVisible())
                .as("Кнопка Checkout отсутствует")
                .isTrue();
        softly.assertThat(cartPage.getColorBackgroundCheckOutButton())
                .as("Неверный цвет заливки кнопки Checkout")
                .isEqualTo(GREEN.getRgba());
        softly.assertThat(cartPage.getTextCheckoutButton())
                .as("Неверный текст кнопки Checkout")
                .isEqualTo(CHECKOUT.getButtonName());
        softly.assertThat(cartPage.getColorTextCheckOutButton())
                .as("Неверный цвет текста кнопки Checkout")
                .isEqualTo(BLACK.getRgba());
        softly.assertAll();
    }
}

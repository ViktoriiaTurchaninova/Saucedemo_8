package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartTest extends BaseTest {

    @BeforeEach
    public void loginUser() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    @DisplayName("Проверка наличия всех добавленных товаров в корзину")
    @Tag("Positive")
    public void addTwoProductsToCart() {
        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }
        productsPage.openCart();

        assertTrue(cartPage.titleIsVisible());
        assertEquals("Your Cart", cartPage.getTextTitle(), "Неверный текст заголовка страницы");
        assertTrue(cartPage.getCurrentUrl().contains("cart.html"));
        assertTrue(cartPage.getProductsNames().equals(goodsList));
    }

    @Test
    @DisplayName("Проверка отображения и визуала кнопки Remove")
    @Tag("Positive")
    public void checkRemoveButtonTest() {
        productsPage.addProductToCart("Sauce Labs Backpack");

        assertTrue(cartPage.removeButtonIsVisible());
        assertEquals("Remove", cartPage.getTextRemoveButton(), "Неверный текст кнопки Remove");
        assertEquals("rgba(255, 255, 255, 1)", cartPage.getColorBackgroundRemoveButton(), "Неверный цвет заливки кнопки Remove");
        assertEquals("0.8px solid rgb(226, 35, 26)", cartPage.getColorBorderRemoveButton(), "Неверный цвет границы кнопки Remove");
    }
}

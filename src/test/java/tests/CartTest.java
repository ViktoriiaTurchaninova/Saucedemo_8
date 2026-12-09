package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import user.UserFactory;

import static enums.TitleNaming.CARTS;
import static enums.TitleNaming.PRODUCTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.withStandardPermission;
import static utils.TestData.*;

public class CartTest extends BaseTest {

    @BeforeEach
    public void loginUser() {
        loginPage.open();
        loginPage.login(withStandardPermission());
    }

    @Test
    @DisplayName("Проверка наличия всех добавленных товаров в корзину")
    @Tag("Positive")
    public void addAllProductsToCart() {
        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }
        productsPage.openCart();

        assertTrue(cartPage.titleIsVisible());
        assertEquals(CARTS.getDisplayName(), cartPage.getTextTitle(), "Неверный текст заголовка страницы");
        assertTrue(cartPage.getCurrentUrl().contains("cart.html"));
        assertTrue(cartPage.getProductsNames().equals(goodsList));
    }

    @Test
    @DisplayName("Проверка наличия кнопки Remove у каждого добавленного товара в корзину")
    @Tag("Positive")
    public void checkRemoveButtonForAllProductsTest() {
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
    public void checkRemoveButtonTest() {
        productsPage.addProductToCart(PRODUCT_1);
        productsPage.openCart();

        assertTrue(cartPage.removeButtonIsVisible(PRODUCT_1));
        assertEquals("Remove", cartPage.getTextRemoveButton(PRODUCT_1), "Неверный текст кнопки Remove");
        assertEquals("rgba(255, 255, 255, 1)", cartPage.getColorBackgroundRemoveButton(PRODUCT_1),
                "Неверный цвет заливки кнопки Remove");
        assertEquals("0.8px solid rgb(226, 35, 26)", cartPage.getColorBorderRemoveButton(PRODUCT_1),
                "Неверный цвет границы кнопки Remove");
    }
}

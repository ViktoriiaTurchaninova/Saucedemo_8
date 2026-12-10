package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static enums.Colors.RED;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.withStandardPermission;
import static utils.TestData.*;

public class ProductsTest extends BaseTest {

    @BeforeEach
    public void loginUser() {
        loginPage.open();
        loginPage.login(withStandardPermission());
    }

    @Test
    @DisplayName("Добавление 1 товара в корзину")
    @Tag("Positive")
    public void addOneProductToCartTest() {
        productsPage.addProductToCart(PRODUCT_1);
        assertTrue(productsPage.cartCounterIsVisible(), "Счетчик товаров отсутствует");
        assertEquals(RED.getRgba(), productsPage.getCounterColor(),
                "Неверный цвет счетчика добавленных товаров");
        assertEquals(1, productsPage.getCartCounterValue(),
                "Счетчик добавленных товаров в корзину работает некорректно");
    }

    @Test
    @DisplayName("Добавление всех товаров в корзину")
    @Tag("Positive")
    public void addAllProductsToCartTest() {
        for (String goods : goodsList) {
            productsPage.addProductToCart(goods);
        }
        assertTrue(productsPage.cartCounterIsVisible(), "Счетчик товаров отсутствует");
        assertEquals(goodsList.size(), productsPage.getCartCounterValue(),
                "Счетчик добавленных товаров в корзину работает некорректно");
    }
}

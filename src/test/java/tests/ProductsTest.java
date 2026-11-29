package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductsTest extends BaseTest{

    @BeforeEach
    public void loginUser(){
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    @DisplayName("Добавление 1 товара в корзину")
    @Tag("Positive")
    public void addOneProductToCart(){
        productsPage.productAddedCart();
        assertTrue(productsPage.cartCountIsVisible());
        assertEquals("1", productsPage.getCartCountValue(), "Счетчик добавленных товаров в корзину работает некорректно");
    }

    @Test
    @DisplayName("Добавление 2 товаров в корзину")
    @Tag("Positive")
    public void addTwoProductsToCart(){
        productsPage.productAddedCart();
        productsPage.productAddedCart();
        assertTrue(productsPage.cartCountIsVisible());
        assertEquals("2", productsPage.getCartCountValue(), "Счетчик добавленных товаров в корзину работает некорректно");
    }
}

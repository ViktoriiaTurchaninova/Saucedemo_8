package tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static utils.TestData.PASSWORD;
import static utils.TestData.STANDARD_USER;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoginTest extends BaseTest {

    @Test
    @DisplayName("Авторизация с валидными данными")
    @Order(2)
    @Tag("Positive")
    public void authorizationWithStandardValidUsernameTest() {
        loginPage.open();
        loginPage.login(STANDARD_USER, PASSWORD);
        assertTrue(productsPage.titleIsVisible());
        assertEquals("Products", productsPage.getTitleText(), "Текст заголовка не совпадает с ожидаемым");
        assertTrue(productsPage.getCurrentUrl().contains("inventory.html"));
    }

    @DisplayName("Авторизация с невалидным логином или паролем")
    @ParameterizedTest(name = "Проверка входа: логин {0}, пароль {1} ")
    @Order(1)
    @Tag("Negative")
    @CsvSource({
            "locked_out_user, secret_sauce, 'Epic sadface: Sorry, this user has been locked out.'",
            "'',              secret_sauce, 'Epic sadface: Username is required'",
            "standard_user,   '',           'Epic sadface: Password is required'",
            "'',              '',           'Epic sadface: Username is required'",
            "test@gmail.com,  secret_sauce, 'Epic sadface: Username and password do not match any user in this service'",
            "standard_user,   qwerty123,    'Epic sadface: Username and password do not match any user in this service'"
    })
    public void userLoginTest(String username, String password, String expectedErrorMessage) {
        loginPage.open();
        loginPage.login(username, password);
        assertTrue(loginPage.errorMessageIsVisible());
        assertEquals(expectedErrorMessage, loginPage.getErrorMessageText(), "Неверный текст сообщения об ошибке");
    }
}

package tests;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static enums.TitleNaming.PRODUCTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.withStandardPermission;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoginTest extends BaseTest {

    @Test
    @DisplayName("Авторизация с валидными данными")
    @Order(2)
    @Tag("Positive")
    public void authorizationWithStandardValidUsernameTest() {
        loginPage.open();
        loginPage.login(withStandardPermission());
        assertTrue(productsPage.titleIsVisible());
        assertEquals(PRODUCTS.getDisplayName(), productsPage.getTitleText(), "Текст заголовка не совпадает с ожидаемым");
        assertTrue(productsPage.getCurrentUrl().contains("inventory.html"));
    }

    @DisplayName("Авторизация с невалидным логином или паролем")
    @ParameterizedTest(name = "Проверка входа: логин {0}, пароль {1} ")
    @Order(1)
    @Tag("Negative")
    @CsvSource({
            "locked_out_user, secret_sauce, LOCKED_USER",
            "'',              secret_sauce, USERNAME_REQUIRED",
            "standard_user,   '',           PASSWORD_REQUIRED",
            "'',              '',           USERNAME_REQUIRED",
            "test@gmail.com,  secret_sauce, UNREGISTERED_USER",
            "standard_user,   qwerty123,    UNREGISTERED_USER"
    })
    public void userLoginTest(String username, String password, expectedErrorMessage) {
        loginPage.open();
        loginPage.login(username, password);
        assertTrue(loginPage.errorMessageIsVisible());
        assertEquals(expectedErrorMessage.getDisplayMsg, loginPage.getErrorMessageText(), "Неверный текст сообщения об ошибке");
    }

    //Я запуталась как убрать в этом тесте хардкод..
}

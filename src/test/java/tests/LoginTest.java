package tests;

import enums.ErrorMessage;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import user.User;
import user.UserFactory;

import java.util.stream.Stream;

import static enums.ErrorMessage.*;
import static enums.ErrorMessage.UNREGISTERED_USER;
import static enums.PageUrl.INVENTORY;
import static enums.TitleNaming.PRODUCTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.withInvalidPermission;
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
        assertTrue(productsPage.titleIsVisible(),
                "Заголовок страницы не отображается");
        assertEquals(PRODUCTS.getDisplayName(), productsPage.getTitleText(),
                "Текст заголовка не совпадает с ожидаемым");
        assertTrue(productsPage.getCurrentUrl().contains(INVENTORY.getPageUrl()),
                "Текущий URL не содержит ожидаемый путь" + INVENTORY.getPageUrl());
    }

    @DisplayName("Авторизация с невалидным логином или паролем")
    @ParameterizedTest(name = "Проверка входа: Ожидаемая ошибка {1} ")
    @Order(1)
    @Tag("Negative")
    @MethodSource("incorrectData")
    public void userLoginTest(User user, ErrorMessage expectedErrorMessage) {
        loginPage.open();
        loginPage.login(user);
        assertTrue(loginPage.errorMessageIsVisible(), "Сообщения об ошибке не отображается");
        assertEquals(expectedErrorMessage.getDisplayMsg(), loginPage.getErrorMessageText(),
                "Неверный текст сообщения об ошибке");
    }

    static Stream<Arguments> incorrectData() {
        User standardUser = UserFactory.withStandardPermission();

        return Stream.of(
                Arguments.of(
                        UserFactory.withLockedOutPermission(),
                        LOCKED_OUT_USER_MSG
                ),
                Arguments.of(
                        new User("", standardUser.getPassword()),
                        USERNAME_REQUIRED
                ),
                Arguments.of(
                        new User(standardUser.getLogin(), ""),
                        PASSWORD_REQUIRED
                ),
                Arguments.of(new User("", ""),
                        USERNAME_REQUIRED
                ),
                Arguments.of(
                        new User(withInvalidPermission().getLogin(), standardUser.getPassword()),
                        UNREGISTERED_USER
                ),
                Arguments.of(
                        new User(standardUser.getLogin(), withInvalidPermission().getPassword()),
                        UNREGISTERED_USER
                )
        );
    }
}

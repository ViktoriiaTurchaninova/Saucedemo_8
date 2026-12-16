package tests;

import enums.ErrorMessage;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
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
import static user.UserFactory.withInvalidPermission;
import static user.UserFactory.withStandardPermission;

@Epic("Интернет-магазин Saucedemo")
@Feature("Страница авторизации")
@Owner("Турчанинова Виктория, turchaninova.va@gmail.com")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoginTest extends BaseTest {

    @Test
    @DisplayName("Авторизация с валидными данными")
    @Order(2)
    @Tag("Positive")
    @Severity(SeverityLevel.BLOCKER)
    @TmsLink("Saucedemo_8")
    @Issue("PRCY6-98")
    public void authorizationWithStandardValidUsernameTest() {
        System.out.println("Login correct thread: " + Thread.currentThread().getId());
        SoftAssertions softly = new SoftAssertions();

        loginPage.open()
                .setLoginInput(withStandardPermission())
                .setPasswordInput(withStandardPermission())
                .login();

        softly.assertThat(productsPage.titleIsVisible())
                .as("Заголовок страницы не отображается")
                .isTrue();
        softly.assertThat(productsPage.getTitleText())
                .as("Текст заголовка не совпадает с ожидаемым")
                .isEqualTo(PRODUCTS.getDisplayName());
        softly.assertThat(productsPage.getCurrentUrl().contains(INVENTORY.getPageUrl()))
                .as("Текущий URL не содержит ожидаемый путь" + INVENTORY.getPageUrl())
                .isTrue();
        softly.assertAll();
    }

    @DisplayName("Авторизация с невалидным логином или паролем")
    @ParameterizedTest(name = "Проверка входа: Ожидаемая ошибка {1} ")
    @Order(1)
    @Tag("Negative")
    @Severity(SeverityLevel.CRITICAL)
    @MethodSource("incorrectData")
    public void userLoginTest(User user, ErrorMessage expectedErrorMessage) {
        System.out.println("Login correct thread: " + Thread.currentThread().getId());
        SoftAssertions softly = new SoftAssertions();

        loginPage.open();
        loginPage.login(user);

        softly.assertThat(loginPage.errorMessageIsVisible())
                .as("Сообщения об ошибке не отображается")
                .isTrue();
        softly.assertThat(loginPage.getErrorMessageText())
                .as("Неверный текст сообщения об ошибке")
                .isEqualTo(expectedErrorMessage.getDisplayMsg());
        softly.assertAll();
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
                Arguments.of(
                        new User("", ""),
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

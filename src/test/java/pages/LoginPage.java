package pages;

import io.qameta.allure.Step;
import org.junit.jupiter.params.provider.Arguments;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import user.User;
import user.UserFactory;

import java.util.stream.Stream;

import static enums.ErrorMessage.*;

public class LoginPage extends BasePage {
    private final By usernameLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("username"));
    private final By passwordLocator = By.cssSelector(String.format(DATA_TEST_PATTERN, "password"));
    private final By loginButtonLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("login-button"));
    private final By errorMessageLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("error"));

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(BASE_URL);
        return this;
    }

    @Step("Вводим login: {user.login}")
    public LoginPage setLoginInput(User user) {
        driver.findElement(usernameLocator).sendKeys(user.getLogin());
        return this;
    }

    @Step("Вводим пароль: {user.password}")
    public LoginPage setPasswordInput(User user) {
        driver.findElement(passwordLocator).sendKeys(user.getPassword());
        return this;
    }

    @Step("Нажимаем на кнопку Login")
    public ProductsPage login() {
        driver.findElement(loginButtonLocator).click();
        return new ProductsPage(driver);
    }

    @Step("Авторизовываемся на сайте с логином: {user.login} и паролем: {user.password}")
    public void login(User user) {
        driver.findElement(usernameLocator).sendKeys(user.getLogin());
        driver.findElement(passwordLocator).sendKeys(user.getPassword());
        driver.findElement(loginButtonLocator).click();
    }

    @Step("Проверяем, что сообщение об ошибке авторизации отображается на сранице")
    public boolean errorMessageIsVisible() {
        return driver.findElement(errorMessageLocator).isDisplayed();
    }

    @Step("Проверяем текст сообщения об ошибке")
    public String getErrorMessageText() {
        return driver.findElement(errorMessageLocator).getText();
    }
}

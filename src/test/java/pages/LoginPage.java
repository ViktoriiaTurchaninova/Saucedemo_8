package pages;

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

    public void open() {
        driver.get(BASE_URL);
    }

    public void login(User user) {
        driver.findElement(usernameLocator).sendKeys(user.getLogin());
        driver.findElement(passwordLocator).sendKeys(user.getPassword());
        driver.findElement(loginButtonLocator).click();
    }

    public void login(String username, String password) {
        driver.findElement(usernameLocator).sendKeys(username);
        driver.findElement(passwordLocator).sendKeys(password);
        driver.findElement(loginButtonLocator).click();
    }

    public boolean errorMessageIsVisible() {
        return driver.findElement(errorMessageLocator).isDisplayed();
    }

    public String getErrorMessageText() {
        return driver.findElement(errorMessageLocator).getText();
    }
}

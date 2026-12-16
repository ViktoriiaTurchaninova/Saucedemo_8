package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {
    private final String REMOVE_BUTTON = "//*[text()='%s']//ancestor::div[@class='cart_item']//child::button[text()='Remove']";
    private final By namesProductsLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("inventory-item-name"));
    private final By titleLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By checkoutButtonLocator = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверяем названия товаров добавленных в корзину")
    public ArrayList<String> getProductsNames() {
        List<WebElement> allProducts = driver.findElements(namesProductsLocator);
        ArrayList<String> names = new ArrayList<>();
        for (WebElement product : allProducts) {
            String productName = product.getText();
            names.add(productName);
        }
        return names;
    }

    @Step("Проверяем, что заголовок отображается на странице")
    public boolean titleIsVisible() {
        return driver.findElement(titleLocator).isDisplayed();
    }

    @Step("Проверяем текст заголовка")
    public String getTextTitle() {
        return driver.findElement(titleLocator).getText();
    }

    @Step("Проверяем текущий URL")
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Проверяем цвет границы кнопки Remove")
    public String getColorBorderRemoveButton(String goodsName) {
        By removeButton = By.xpath(REMOVE_BUTTON.formatted(goodsName));
        return driver.findElement(removeButton).getCssValue("border-top-color");
    }

    @Step("Проверяем цвет заливки кнопки Remove")
    public String getColorBackgroundRemoveButton(String goodsName) {
        By removeButton = By.xpath(REMOVE_BUTTON.formatted(goodsName));
        return driver.findElement(removeButton).getCssValue("background-color");
    }

    @Step("Проверяем текст кнопки Remove")
    public String getTextRemoveButton(String goodsName) {
        By removeButton = By.xpath(REMOVE_BUTTON.formatted(goodsName));
        return driver.findElement(removeButton).getText();
    }

    @Step("Проверяем наличие кнопки Remove на страние")
    public boolean removeButtonIsVisible(String goodsName) {
        By removeButton = By.xpath(REMOVE_BUTTON.formatted(goodsName));
        return driver.findElement(removeButton).isDisplayed();
    }

    @Step("Проверяем цвет заливки кнопки Checkout")
    public String getColorBackgroundCheckOutButton() {
        return driver.findElement(checkoutButtonLocator).getCssValue("background-color");
    }

    @Step("Проверяем текст кнопки Checkout")
    public String getTextCheckoutButton() {
        return driver.findElement(checkoutButtonLocator).getText();
    }

    @Step("Проверяем наличие кнопки Checkout на странице")
    public boolean checkoutButtonIsVisible() {
        return driver.findElement(checkoutButtonLocator).isDisplayed();
    }

    @Step("Проверяем цвет текста кнопки Checkout")
    public String getColorTextCheckOutButton() {
        return driver.findElement(checkoutButtonLocator).getCssValue("color");
    }
}

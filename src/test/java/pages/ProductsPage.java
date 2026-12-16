package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductsPage extends BasePage {
    private static final String ADD_TO_CART =
            "//*[text()='%s']//ancestor::div[@class='inventory_item']//child::button[text()='Add to cart']";
    private final By titleLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By cartCountLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-badge"));
    private final By cartLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-link"));

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверяем, что заголовок отображается на странице")
    public boolean titleIsVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(titleLocator));
        return driver.findElement(titleLocator).isDisplayed();
    }

    @Step("Проверяем текст заголовка")
    public String getTitleText() {
        return driver.findElement(titleLocator).getText();
    }

    @Step("Проверяем текущий URL")
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Добавляем продукты в корзину")
    public ProductsPage addProductToCart(String goodsName) {
        By addToCartButton = By.xpath(ADD_TO_CART.formatted(goodsName));
        driver.findElement(addToCartButton).click();
        return this;
    }

    @Step("Проверяем корректность работы счетчика добавленных товаров в коризну")
    public int getCartCounterValue() {
        return Integer.parseInt(driver.findElement(cartCountLocator).getText());
    }

    @Step("Проверяем, что счетчик товаров отображается на странице")
    public boolean cartCounterIsVisible() {
        return driver.findElement(cartCountLocator).isDisplayed();
    }

    @Step("Проверяем цвет счетчика товаров")
    public String getCounterColor() {
        return driver.findElement(cartCountLocator).getCssValue("background-color");
    }

    @Step("Открываем корзину")
    public CartPage openCart() {
        driver.findElement(cartLocator).click();
        return new CartPage(driver);
    }
}

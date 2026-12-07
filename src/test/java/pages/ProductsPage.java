package pages;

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

    public boolean titleIsVisible() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(titleLocator));
        return driver.findElement(titleLocator).isDisplayed();
    }

    public String getTitleText() {
        return driver.findElement(titleLocator).getText();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void addProductToCart(String goodsName) {
        By addToCartButton = By.xpath(ADD_TO_CART.formatted(goodsName));
        driver.findElement(addToCartButton).click();
    }

    public int getCartCounterValue() {
        return Integer.parseInt(driver.findElement(cartCountLocator).getText());
    }

    public boolean cartCounterIsVisible() {
        return driver.findElement(cartCountLocator).isDisplayed();
    }

    public String getCounterColor() {
        return driver.findElement(cartCountLocator).getCssValue("background-color");
    }

    public void openCart() {
        driver.findElement(cartLocator).click();
    }
}

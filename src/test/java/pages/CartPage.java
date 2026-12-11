package pages;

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

    public ArrayList<String> getProductsNames() {
        List<WebElement> allProducts = driver.findElements(namesProductsLocator);
        ArrayList<String> names = new ArrayList<>();
        for (WebElement product : allProducts) {
            String productName = product.getText();
            names.add(productName);
        }
        return names;
    }

    public boolean titleIsVisible() {
        return driver.findElement(titleLocator).isDisplayed();
    }

    public String getTextTitle() {
        return driver.findElement(titleLocator).getText();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getColorBorderRemoveButton(String goodsName) {
        By removeButton = By.xpath(REMOVE_BUTTON.formatted(goodsName));
        return driver.findElement(removeButton).getCssValue("border-top-color");
    }

    public String getColorBackgroundRemoveButton(String goodsName) {
        By removeButton = By.xpath(REMOVE_BUTTON.formatted(goodsName));
        return driver.findElement(removeButton).getCssValue("background-color");
    }

    public String getTextRemoveButton(String goodsName) {
        By removeButton = By.xpath(REMOVE_BUTTON.formatted(goodsName));
        return driver.findElement(removeButton).getText();
    }

    public boolean removeButtonIsVisible(String goodsName) {
        By removeButton = By.xpath(REMOVE_BUTTON.formatted(goodsName));
        return driver.findElement(removeButton).isDisplayed();
    }

    public String getColorBackgroundCheckOutButton() {
        return driver.findElement(checkoutButtonLocator).getCssValue("background-color");
    }

    public String getTextCheckoutButton() {
        return driver.findElement(checkoutButtonLocator).getText();
    }

    public boolean checkoutButtonIsVisible() {
        return driver.findElement(checkoutButtonLocator).isDisplayed();
    }

    public String getColorTextCheckOutButton() {
        return driver.findElement(checkoutButtonLocator).getCssValue("color");
    }
}

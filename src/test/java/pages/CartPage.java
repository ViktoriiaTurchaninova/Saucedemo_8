package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {
    private final By namesProductsLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("inventory-item-name"));
    private final By titleLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By removeButtonLocator = By.cssSelector("[data-test*='remove']");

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

    public String getColorBorderRemoveButton() {
        return driver.findElement(removeButtonLocator).getCssValue("border");
    }

    public String getColorBackgroundRemoveButton() {
        return driver.findElement(removeButtonLocator).getCssValue("background-color");
    }

    public String getTextRemoveButton() {
        return driver.findElement(removeButtonLocator).getText();
    }

    public boolean removeButtonIsVisible() {
        return driver.findElement(removeButtonLocator).isDisplayed();
    }
}

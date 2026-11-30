package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {
    private final By titleLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By productAddedCartLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("add-to-cart"));
    private final By cartCountLocator = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-badge"));

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean titleIsVisible() {
        return driver.findElement(titleLocator).isDisplayed();
    }

    public String getTitleText() {
        return driver.findElement(titleLocator).getText();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void productAddedCart(){
        driver.findElement(productAddedCartLocator).click();
    }

    public String getCartCountValue(){
        return driver.findElement(cartCountLocator).getText();
    }

    public boolean cartCountIsVisible(){
        return driver.findElement(cartCountLocator).isDisplayed();
    }
}

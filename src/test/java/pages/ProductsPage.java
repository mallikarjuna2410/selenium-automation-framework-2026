package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProductsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By productNames = By.className("inventory_item_name");
    private By productPrices = By.className("inventory_item_price");
    private By cartButton = By.className("shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public List<String> getProductNames() {

        List<String> names = new ArrayList<>();

        List<WebElement> products = driver.findElements(productNames);

        for (WebElement product : products) {
            names.add(product.getText());
        }

        return names;
    }

    public List<String> getProductPrices() {

        List<String> prices = new ArrayList<>();

        List<WebElement> elements = driver.findElements(productPrices);

        for (WebElement element : elements) {
            prices.add(element.getText());
        }

        return prices;
    }

    public void addProductToCart(String productName) {

        String productId = productName.toLowerCase()
                .replace(" ", "-");

        By addButton = By.id("add-to-cart-" + productId);

        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }

    public void removeProductFromCart(String productName) {

        String productId = productName.toLowerCase()
                .replace(" ", "-");

        By removeButton = By.id("remove-" + productId);

        wait.until(ExpectedConditions.elementToBeClickable(removeButton)).click();
    }

    public void openCart() {

        wait.until(ExpectedConditions.elementToBeClickable(cartButton)).click();
    }
}
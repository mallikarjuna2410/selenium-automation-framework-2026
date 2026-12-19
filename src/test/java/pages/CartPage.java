package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By cartItems = By.className("cart_item");
    private By cartItemNames = By.className("inventory_item_name");
    private By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public List<String> getCartProductNames() {

        List<String> names = new ArrayList<>();

        List<WebElement> products = driver.findElements(cartItemNames);

        for (WebElement product : products) {
            names.add(product.getText());
        }

        return names;
    }

    public boolean isProductInCart(String productName) {
        return getCartProductNames().contains(productName);
    }

    public void removeProduct(String productName) {

        String productId = productName.toLowerCase()
                .replace(" ", "-");

        By removeButton = By.id("remove-" + productId);

        wait.until(ExpectedConditions.elementToBeClickable(removeButton))
                .click();
    }

    public boolean isCartEmpty() {
        return driver.findElements(cartItems).isEmpty();
    }

    // Click checkout
    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton))
                .click();
    }
}
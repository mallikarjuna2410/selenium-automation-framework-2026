package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductCartTest extends BaseTest {

    private void loginToApplication() {

        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "secret_sauce");

        Assert.assertTrue(
                loginPage.isLoginSuccessful(),
                "Login failed!"
        );
    }

    @Test
    public void verifyProductsDisplayed() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(driver);

        Assert.assertFalse(
                productsPage.getProductNames().isEmpty(),
                "No products displayed!"
        );

        Assert.assertFalse(
                productsPage.getProductPrices().isEmpty(),
                "No product prices displayed!"
        );

        System.out.println("TEST PASSED: Products and prices displayed!");
    }

    @Test
    public void verifyAddProductToCart() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(driver);

        String productName = "Sauce Labs Backpack";

        productsPage.addProductToCart(productName);

        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);

        Assert.assertTrue(
                cartPage.isProductInCart(productName),
                "Product was not added to cart!"
        );

        System.out.println("TEST PASSED: Product added to cart!");
    }

    @Test
    public void verifyRemoveProductFromCart() {

        loginToApplication();

        ProductsPage productsPage = new ProductsPage(driver);

        String productName = "Sauce Labs Backpack";

        productsPage.addProductToCart(productName);

        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);

        cartPage.removeProduct(productName);

        Assert.assertTrue(
                cartPage.isCartEmpty(),
                "Cart is not empty after removing product!"
        );

        System.out.println("TEST PASSED: Product removed from cart!");
    }
}
package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;
import pages.CheckoutPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void verifySuccessfulCheckout() {

        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        Assert.assertTrue(
                loginPage.isLoginSuccessful(),
                "Login failed!"
        );

        ProductsPage productsPage = new ProductsPage(driver);

        String productName = "Sauce Labs Backpack";
        productsPage.addProductToCart(productName);
        productsPage.openCart();

        CartPage cartPage = new CartPage(driver);

        Assert.assertTrue(
                cartPage.isProductInCart(productName),
                "Product not found in cart!"
        );

        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterCustomerDetails(
                "Test",
                "User",
                "521001"
        );

        checkoutPage.clickContinue();
        System.out.println("CURRENT URL: " + driver.getCurrentUrl());
System.out.println("PAGE TITLE: " + driver.getTitle());

System.out.println("PAGE SOURCE CHECK: " +
        driver.getPageSource().contains("summary_total_label"));
        String total = checkoutPage.getOrderTotal();

        Assert.assertTrue(
                total.contains("Total: $"),
                "Order total was not displayed!"
        );

        checkoutPage.finishOrder();

        // Intentionally incorrect message to test screenshot capture
        Assert.assertEquals(
                checkoutPage.getConfirmationMessage(),
                "Thank you for your order!",
                "Screenshot capture test: intentional failure!"
        );

        System.out.println("TEST PASSED: Checkout completed successfully!");
    }
}
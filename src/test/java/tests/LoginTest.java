package tests;

import base.BaseTest;
import pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyValidLogin() {

        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "secret_sauce");

        Assert.assertTrue(
                loginPage.isLoginSuccessful(),
                "Login failed with valid credentials!"
        );

        System.out.println("TEST PASSED: Valid login successful!");
    }

    @Test
    public void verifyInvalidLogin() {

        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("wrong_user", "wrong_password");

        String error = loginPage.getErrorMessage();

        Assert.assertTrue(
                error.contains("Username and password do not match"),
                "Expected login error message was not displayed!"
        );

        System.out.println("TEST PASSED: Invalid login rejected!");
    }
}
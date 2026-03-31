package com.saucedemo.qa.tests;

import com.saucedemo.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Login test suite for Sauce Demo.
 * Covers valid login, locked user, invalid credentials, and logout.
 */
public class LoginTest extends BaseTest {

    @Test(groups = {"smoke", "regression"},
          description = "Valid user logs in and lands on the inventory page")
    public void testValidLoginNavigatesToInventory() {
        LoginPage loginPage = new LoginPage().navigate();
        loginPage.login(
            getTestData("validUser", "username"),
            getTestData("validUser", "password")
        );
        Assert.assertTrue(
            loginPage.getCurrentUrl().contains("inventory.html"),
            "Expected URL to contain 'inventory.html' after valid login"
        );
    }

    @Test(groups = {"regression"},
          description = "Locked out user sees appropriate error message")
    public void testLockedOutUserSeesError() {
        LoginPage loginPage = new LoginPage().navigate();
        loginPage.login(
            getTestData("lockedUser", "username"),
            getTestData("lockedUser", "password")
        );
        Assert.assertTrue(
            loginPage.isErrorDisplayed(),
            "Expected error message to be displayed for locked user"
        );
        Assert.assertTrue(
            loginPage.getErrorMessage().contains("locked out"),
            "Expected error message to mention 'locked out'"
        );
    }

    @Test(groups = {"regression"},
          description = "Invalid password shows credentials mismatch error")
    public void testInvalidPasswordShowsError() {
        LoginPage loginPage = new LoginPage().navigate();
        loginPage.login(
            getTestData("invalidUser", "username"),
            getTestData("invalidUser", "password")
        );
        Assert.assertTrue(
            loginPage.isErrorDisplayed(),
            "Expected error message for invalid credentials"
        );
        Assert.assertTrue(
            loginPage.getErrorMessage().contains("do not match"),
            "Expected 'do not match' in error message for invalid credentials"
        );
    }

    @Test(groups = {"regression"},
          description = "Empty username field triggers validation error")
    public void testEmptyUsernameShowsError() {
        LoginPage loginPage = new LoginPage().navigate();
        loginPage.login("", getTestData("validUser", "password"));
        Assert.assertTrue(
            loginPage.getErrorMessage().contains("Username is required"),
            "Expected 'Username is required' validation error"
        );
    }
}

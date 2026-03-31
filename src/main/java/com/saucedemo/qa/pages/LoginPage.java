package com.saucedemo.qa.pages;

import com.saucedemo.qa.driver.DriverManager;
import org.openqa.selenium.By;

/**
 * Page Object for the Sauce Demo login page.
 * All locators use data-test attributes for stability.
 */
public class LoginPage extends BasePage {

    // Locators - using data-test attributes as recommended by Sauce Labs
    private static final By USERNAME_FIELD    = By.cssSelector("[data-test='username']");
    private static final By PASSWORD_FIELD    = By.cssSelector("[data-test='password']");
    private static final By LOGIN_BUTTON      = By.cssSelector("[data-test='login-button']");
    private static final By ERROR_MESSAGE     = By.cssSelector("[data-test='error']");

    /**
     * Navigate to the Sauce Demo login page.
     */
    public LoginPage navigate() {
        navigateTo(DriverManager.getBaseUrl());
        return this;
    }

    /**
     * Perform a login with the given credentials.
     *
     * @param username Sauce Demo username
     * @param password Sauce Demo password
     */
    public void login(String username, String password) {
        typeText(USERNAME_FIELD, username);
        typeText(PASSWORD_FIELD, password);
        clickElement(LOGIN_BUTTON);
    }

    /**
     * Returns the error message text displayed after a failed login.
     */
    public String getErrorMessage() {
        return getElementText(ERROR_MESSAGE);
    }

    /**
     * Returns true if an error message is currently displayed.
     */
    public boolean isErrorDisplayed() {
        return isElementDisplayed(ERROR_MESSAGE);
    }
}

package com.saucedemo.qa.pages;

import org.openqa.selenium.By;

/**
 * Page Object for the Sauce Demo checkout flow (step one and step two).
 */
public class CheckoutPage extends BasePage {

    // Checkout step one - customer info
    private static final By FIRST_NAME_FIELD   = By.cssSelector("[data-test='firstName']");
    private static final By LAST_NAME_FIELD    = By.cssSelector("[data-test='lastName']");
    private static final By ZIP_CODE_FIELD     = By.cssSelector("[data-test='postalCode']");
    private static final By CONTINUE_BUTTON    = By.cssSelector("[data-test='continue']");
    private static final By ERROR_MESSAGE      = By.cssSelector("[data-test='error']");

    // Checkout step two - order review
    private static final By FINISH_BUTTON      = By.cssSelector("[data-test='finish']");

    // Checkout complete
    private static final By COMPLETE_HEADER    = By.cssSelector("[data-test='complete-header']");
    private static final By COMPLETE_TEXT      = By.cssSelector("[data-test='complete-text']");
    private static final By BACK_HOME_BUTTON   = By.cssSelector("[data-test='back-to-products']");

    /**
     * Fills in customer info on checkout step one.
     */
    public void fillCustomerInfo(String firstName, String lastName, String zipCode) {
        typeText(FIRST_NAME_FIELD, firstName);
        typeText(LAST_NAME_FIELD, lastName);
        typeText(ZIP_CODE_FIELD, zipCode);
    }

    /**
     * Clicks Continue to proceed from step one to step two.
     */
    public void continueCheckout() {
        clickElement(CONTINUE_BUTTON);
    }

    /**
     * Clicks Finish to complete the order on step two.
     */
    public void finishOrder() {
        clickElement(FINISH_BUTTON);
    }

    /**
     * Returns the order confirmation header text.
     */
    public String getConfirmationHeader() {
        return getElementText(COMPLETE_HEADER);
    }

    /**
     * Returns true if the order confirmation header is displayed.
     */
    public boolean isOrderConfirmed() {
        return isElementDisplayed(COMPLETE_HEADER);
    }

    /**
     * Returns the error message text on the checkout form.
     */
    public String getErrorMessage() {
        return getElementText(ERROR_MESSAGE);
    }

    /**
     * Returns true if a checkout error is displayed.
     */
    public boolean isErrorDisplayed() {
        return isElementDisplayed(ERROR_MESSAGE);
    }

    /**
     * Clicks Back Home from the confirmation page.
     */
    public void backToProducts() {
        clickElement(BACK_HOME_BUTTON);
    }
}

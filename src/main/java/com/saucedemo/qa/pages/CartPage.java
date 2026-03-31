package com.saucedemo.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for the Sauce Demo shopping cart page.
 */
public class CartPage extends BasePage {

    private static final By CART_ITEMS         = By.cssSelector("[data-test='cart-item']");
    private static final By CART_ITEM_NAMES    = By.cssSelector("[data-test='inventory-item-name']");
    private static final By CHECKOUT_BUTTON    = By.cssSelector("[data-test='checkout']");
    private static final By CONTINUE_SHOPPING  = By.cssSelector("[data-test='continue-shopping']");

    /**
     * Returns a list of product names currently in the cart.
     */
    public List<String> getCartItemNames() {
        return driver.findElements(CART_ITEM_NAMES)
            .stream()
            .map(WebElement::getText)
            .collect(Collectors.toList());
    }

    /**
     * Returns the number of items in the cart.
     */
    public int getCartItemCount() {
        return driver.findElements(CART_ITEMS).size();
    }

    /**
     * Removes the named item from the cart.
     */
    public void removeItem(String productName) {
        String dataTestId = "remove-" + productName.toLowerCase()
            .replace(" ", "-")
            .replace("(", "")
            .replace(")", "");
        clickElement(By.cssSelector("[data-test='" + dataTestId + "']"));
    }

    /**
     * Proceeds to the checkout step one page.
     */
    public void proceedToCheckout() {
        clickElement(CHECKOUT_BUTTON);
    }

    /**
     * Returns to the inventory page from the cart.
     */
    public void continueShopping() {
        clickElement(CONTINUE_SHOPPING);
    }
}

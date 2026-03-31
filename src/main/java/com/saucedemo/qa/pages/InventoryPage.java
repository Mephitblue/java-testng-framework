package com.saucedemo.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for the Sauce Demo inventory (product catalog) page.
 */
public class InventoryPage extends BasePage {

    private static final By INVENTORY_ITEMS    = By.cssSelector("[data-test='inventory-item']");
    private static final By PRODUCT_NAMES      = By.cssSelector("[data-test='inventory-item-name']");
    private static final By PRODUCT_PRICES     = By.cssSelector("[data-test='inventory-item-price']");
    private static final By SORT_DROPDOWN      = By.cssSelector("[data-test='product-sort-container']");
    private static final By CART_BADGE         = By.cssSelector("[data-test='shopping-cart-badge']");
    private static final By CART_ICON          = By.cssSelector("[data-test='shopping-cart-link']");
    private static final By PAGE_TITLE         = By.cssSelector("[data-test='title']");

    /**
     * Returns the number of products displayed on the inventory page.
     */
    public int getProductCount() {
        return driver.findElements(INVENTORY_ITEMS).size();
    }

    /**
     * Returns a list of all product names on the page.
     */
    public List<String> getProductNames() {
        return driver.findElements(PRODUCT_NAMES)
            .stream()
            .map(WebElement::getText)
            .collect(Collectors.toList());
    }

    /**
     * Returns a list of all product prices as doubles.
     */
    public List<Double> getProductPrices() {
        return driver.findElements(PRODUCT_PRICES)
            .stream()
            .map(e -> Double.parseDouble(e.getText().replace("$", "")))
            .collect(Collectors.toList());
    }

    /**
     * Selects a sort option from the dropdown.
     *
     * @param optionValue e.g. "lohi" (low to high), "hilo", "az", "za"
     */
    public void sortBy(String optionValue) {
        WebElement dropdown = waitForVisible(SORT_DROPDOWN);
        new org.openqa.selenium.support.ui.Select(dropdown).selectByValue(optionValue);
    }

    /**
     * Clicks the Add to Cart button for the named product.
     */
    public void addProductToCart(String productName) {
        String dataTestId = "add-to-cart-" + productName.toLowerCase()
            .replace(" ", "-")
            .replace("(", "")
            .replace(")", "");
        clickElement(By.cssSelector("[data-test='" + dataTestId + "']"));
    }

    /**
     * Returns the integer value of the cart badge, or 0 if the badge is not shown.
     */
    public int getCartCount() {
        if (!isElementDisplayed(CART_BADGE)) {
            return 0;
        }
        return Integer.parseInt(getElementText(CART_BADGE));
    }

    /**
     * Clicks the product name link to open the product detail page.
     */
    public void clickProduct(String productName) {
        WebElement link = driver.findElements(PRODUCT_NAMES)
            .stream()
            .filter(e -> e.getText().equals(productName))
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Product not found: " + productName));
        link.click();
    }

    /**
     * Navigates to the shopping cart.
     */
    public void goToCart() {
        clickElement(CART_ICON);
    }

    /**
     * Returns the inventory page title text.
     */
    public String getPageHeaderTitle() {
        return getElementText(PAGE_TITLE);
    }
}

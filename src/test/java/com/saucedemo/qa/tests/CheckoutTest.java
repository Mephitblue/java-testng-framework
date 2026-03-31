package com.saucedemo.qa.tests;

import com.saucedemo.qa.pages.CartPage;
import com.saucedemo.qa.pages.CheckoutPage;
import com.saucedemo.qa.pages.InventoryPage;
import com.saucedemo.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Checkout flow test suite for Sauce Demo.
 * Covers cart management and full end-to-end checkout path.
 */
public class CheckoutTest extends BaseTest {

    private InventoryPage inventoryPage;

    @BeforeMethod(alwaysRun = true)
    public void loginFirst() throws Exception {
        LoginPage loginPage = new LoginPage().navigate();
        loginPage.login(
            getTestData("validUser", "username"),
            getTestData("validUser", "password")
        );
        inventoryPage = new InventoryPage();
    }

    @Test(groups = {"smoke", "e2e"},
          description = "Added item appears in cart with correct name")
    public void testAddedItemAppearsInCart() {
        String productName = getTestData("products", "backpack");
        inventoryPage.addProductToCart(productName);
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage();
        Assert.assertTrue(
            cartPage.getCartItemNames().contains(productName),
            "Expected cart to contain: " + productName
        );
    }

    @Test(groups = {"regression"},
          description = "Removing an item from cart reduces cart count to zero")
    public void testRemoveItemFromCart() {
        String productName = getTestData("products", "backpack");
        inventoryPage.addProductToCart(productName);
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage();
        cartPage.removeItem(productName);
        Assert.assertEquals(
            cartPage.getCartItemCount(), 0,
            "Expected cart to be empty after removing item"
        );
    }

    @Test(groups = {"e2e", "regression"},
          description = "Complete checkout happy path ends with order confirmation")
    public void testCompleteCheckoutHappyPath() {
        inventoryPage.addProductToCart(getTestData("products", "backpack"));
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage();
        cartPage.proceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage();
        checkoutPage.fillCustomerInfo(
            getTestData("checkout", "firstName"),
            getTestData("checkout", "lastName"),
            getTestData("checkout", "zipCode")
        );
        checkoutPage.continueCheckout();
        checkoutPage.finishOrder();

        Assert.assertTrue(
            checkoutPage.isOrderConfirmed(),
            "Expected order confirmation to be displayed"
        );
        Assert.assertTrue(
            checkoutPage.getConfirmationHeader().contains("Thank you"),
            "Expected confirmation header to contain 'Thank you'"
        );
    }

    @Test(groups = {"regression"},
          description = "Checkout with missing first name shows validation error")
    public void testCheckoutRequiresFirstName() {
        inventoryPage.addProductToCart(getTestData("products", "backpack"));
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage();
        cartPage.proceedToCheckout();

        CheckoutPage checkoutPage = new CheckoutPage();
        checkoutPage.fillCustomerInfo(
            "",   // empty first name
            getTestData("checkout", "lastName"),
            getTestData("checkout", "zipCode")
        );
        checkoutPage.continueCheckout();

        Assert.assertTrue(
            checkoutPage.isErrorDisplayed(),
            "Expected validation error when first name is empty"
        );
        Assert.assertTrue(
            checkoutPage.getErrorMessage().contains("First Name is required"),
            "Expected 'First Name is required' validation error"
        );
    }
}

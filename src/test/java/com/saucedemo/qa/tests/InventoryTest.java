package com.saucedemo.qa.tests;

import com.saucedemo.qa.pages.InventoryPage;
import com.saucedemo.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Inventory / product catalog test suite for Sauce Demo.
 */
public class InventoryTest extends BaseTest {

    private InventoryPage inventoryPage;

    /**
     * Log in before each inventory test so tests start from the inventory page.
     */
    @BeforeMethod(alwaysRun = true)
    public void loginFirst() throws Exception {
        // BaseTest.setUp() runs first (initializes driver and test data)
        LoginPage loginPage = new LoginPage().navigate();
        loginPage.login(
            getTestData("validUser", "username"),
            getTestData("validUser", "password")
        );
        inventoryPage = new InventoryPage();
    }

    @Test(groups = {"smoke", "regression"},
          description = "Inventory page loads exactly 6 products")
    public void testInventoryPageLoadsSixProducts() {
        Assert.assertEquals(
            inventoryPage.getProductCount(), 6,
            "Expected exactly 6 products on the inventory page"
        );
    }

    @Test(groups = {"regression"},
          description = "Products sort correctly by price low to high")
    public void testSortByPriceLowToHigh() {
        inventoryPage.sortBy("lohi");
        List<Double> prices = inventoryPage.getProductPrices();
        for (int i = 0; i < prices.size() - 1; i++) {
            Assert.assertTrue(
                prices.get(i) <= prices.get(i + 1),
                "Prices are not sorted low to high at index " + i
            );
        }
    }

    @Test(groups = {"regression"},
          description = "Products sort correctly by name A to Z")
    public void testSortByNameAToZ() {
        inventoryPage.sortBy("az");
        List<String> names = inventoryPage.getProductNames();
        for (int i = 0; i < names.size() - 1; i++) {
            Assert.assertTrue(
                names.get(i).compareToIgnoreCase(names.get(i + 1)) <= 0,
                "Names are not sorted A-Z at index " + i
            );
        }
    }

    @Test(groups = {"smoke", "regression"},
          description = "Adding a product to cart updates the cart badge to 1")
    public void testAddToCartUpdatesBadge() {
        inventoryPage.addProductToCart(getTestData("products", "backpack"));
        Assert.assertEquals(
            inventoryPage.getCartCount(), 1,
            "Expected cart badge count of 1 after adding one product"
        );
    }
}

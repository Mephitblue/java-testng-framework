package com.saucedemo.qa.tests;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.saucedemo.qa.driver.DriverManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.InputStream;

/**
 * Base class for all test classes.
 * Manages WebDriver lifecycle (init before each test, quit after each test).
 * Provides shared test data loading from testdata.json.
 */
public abstract class BaseTest {

    protected JsonNode testData;

    // Browser and headless mode driven by Maven system properties
    private final String browser   = System.getProperty("browser", "chrome");
    private final boolean headless = Boolean.parseBoolean(
        System.getProperty("headless", "false"));

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws Exception {
        // Initialize WebDriver for this test thread
        DriverManager.initDriver(browser, headless);

        // Load test data from JSON
        ObjectMapper mapper = new ObjectMapper();
        InputStream is = getClass().getClassLoader()
            .getResourceAsStream("testdata.json");
        testData = mapper.readTree(is);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        // Always quit the driver regardless of test outcome
        DriverManager.quitDriver();
    }

    /**
     * Convenience helper to get a string value from test data.
     * e.g. getTestData("validUser", "username")
     */
    protected String getTestData(String... keys) {
        JsonNode node = testData;
        for (String key : keys) {
            node = node.get(key);
        }
        return node.asText();
    }
}

# SauceDemo Selenium/Java/TestNG POC

A minimal but production-structured test automation framework
using Java, Selenium WebDriver, and TestNG against the
Sauce Demo application (https://www.saucedemo.com).

---

## Project Structure

```
saucedemo-selenium-poc/
├── src/
│   ├── main/java/com/saucedemo/qa/
│   │   ├── driver/
│   │   │   └── DriverManager.java       # Thread-safe WebDriver factory
│   │   ├── listeners/
│   │   │   └── TestListener.java        # TestNG lifecycle listener
│   │   └── pages/
│   │       ├── BasePage.java            # Shared page utilities
│   │       ├── LoginPage.java
│   │       ├── InventoryPage.java
│   │       ├── CartPage.java
│   │       └── CheckoutPage.java
│   └── test/
│       ├── java/com/saucedemo/qa/tests/
│       │   ├── BaseTest.java            # Driver init/teardown + test data
│       │   ├── LoginTest.java           # 4 login tests
│       │   ├── InventoryTest.java       # 4 inventory tests
│       │   └── CheckoutTest.java        # 4 checkout tests
│       └── resources/
│           ├── testng.xml               # TestNG suite configuration
│           └── testdata.json            # Centralized test data
└── pom.xml
```

---

## Prerequisites

- Java 11+
- Maven 3.6+
- Chrome or Firefox installed

No manual WebDriver download needed. WebDriverManager handles this automatically.

---

## Running Tests

```bash
# Run all tests
mvn test

# Run only smoke tests
mvn test -Dgroups=smoke

# Run only regression tests
mvn test -Dgroups=regression

# Run headless (no browser window)
mvn test -Dheadless=true

# Run in Firefox
mvn test -Dbrowser=firefox

# Run headless in Firefox
mvn test -Dbrowser=firefox -Dheadless=true

# Run a specific test class
mvn test -Dtest=LoginTest

# Run a specific test method
mvn test -Dtest=LoginTest#testValidLoginNavigatesToInventory
```

---

## Test Groups

| Group      | Tests                                            |
|------------|--------------------------------------------------|
| smoke      | Valid login, product count, add to cart, cart add |
| regression | All tests including edge cases and validations   |
| e2e        | End-to-end checkout flow tests                  |

---

## Design Patterns

**Page Object Model** -- Each page has a dedicated class in `pages/`.
All locators and interactions are encapsulated there.
Tests only call page methods, never touch locators directly.

**ThreadLocal WebDriver** -- DriverManager stores drivers per thread,
enabling safe parallel execution via TestNG's parallel="methods".

**Data-driven test data** -- All credentials and test values live in
`testdata.json`. Tests reference data via `getTestData()` helper.

**data-test attributes** -- All locators use Sauce Demo's built-in
`data-test` attributes for maximum locator stability.

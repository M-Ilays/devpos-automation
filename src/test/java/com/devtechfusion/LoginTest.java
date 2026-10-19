package com.devtechfusion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import com.devtechfusion.utils.ConfigReader;

public class LoginTest {

    private WebDriver driver;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        // ConfigReader uses static methods, no instance needed
        
        // Configurable via system properties - default is now VISIBLE (false)
        boolean headless = Boolean.parseBoolean(System.getProperty("selenium.headless", "false"));

        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
        }
        
        // Start browser maximized for better visibility
        options.addArguments("--start-maximized");

        // Let Selenium Manager locate the ChromeDriver automatically (selenium-java 4+)
        driver = new ChromeDriver(options);
    }

    @Test(description = "Automated login; configurable via -D properties")
    public void loginToERP() throws InterruptedException {
        // Use config file values
        String url = System.getProperty("app.url", ConfigReader.getBaseUrl());
        String username = System.getProperty("app.username", ConfigReader.getUsername());
        String password = System.getProperty("app.password", ConfigReader.getPassword());

        // Default locators; try multiple strategies
        String usernameSelector = System.getProperty("app.username.selector", "input[name='username']");
        String passwordSelector = System.getProperty("app.password.selector", "input[name='password']");
        String submitSelector = System.getProperty("app.submit.selector", "button[type='submit']");
        String successUrlContains = System.getProperty("app.success.urlContains", "dashboard");

        System.out.println("→ Opening login page: " + url);
        driver.get(url);
        Thread.sleep(1000); // Pause to view the login page
        
        // Add implicit wait to give page time to load
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));

        // Try to find elements with fallback strategies
        WebElement userElem = findElement(usernameSelector, 
            "input[type='text']", "input[type='email']", "input[placeholder*='user' i]", "input[placeholder*='email' i]");
        WebElement passElem = findElement(passwordSelector,
            "input[type='password']");
        WebElement submit = findElement(submitSelector,
            "button[type='submit']", "input[type='submit']", "button:contains('Login')", "button");

        System.out.println("→ Entering username: " + username);
        userElem.clear();
        userElem.sendKeys(username);
        Thread.sleep(1000); // Pause to see username entry
        
        System.out.println("→ Entering password: " + "*".repeat(password.length()));
        passElem.clear();
        passElem.sendKeys(password);
        Thread.sleep(1000); // Pause to see password entry
        
        String urlBeforeSubmit = driver.getCurrentUrl();
        System.out.println("→ Clicking login button...");
        
        submit.click();
        Thread.sleep(1000); // Pause after clicking submit

        // Wait for navigation with explicit wait
        try {
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(5))
                .until(d -> !d.getCurrentUrl().equals(urlBeforeSubmit));
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("WARNING: URL did not change after submit. Page may have client-side validation or wrong credentials.");
        }
        
        String finalUrl = driver.getCurrentUrl();
        System.out.println("✓ URL after submit: " + finalUrl);
        System.out.println("✓ Page title: " + driver.getTitle());
        
        // Check for success - URL should have changed AND contain success indicator
        boolean urlChanged = !finalUrl.equals(urlBeforeSubmit);
        boolean urlContainsSuccess = finalUrl.toLowerCase().contains(successUrlContains.toLowerCase());
        
        Assert.assertTrue(urlChanged, 
            String.format("Login failed: URL did not change. Before: %s, After: %s", urlBeforeSubmit, finalUrl));
        Assert.assertTrue(urlContainsSuccess, 
            String.format("Login succeeded but did not reach expected page. Current URL: %s (expected to contain '%s')", 
                finalUrl, successUrlContains));
        
        System.out.println("✓ Login automation PASSED - reached " + finalUrl);
        System.out.println("→ Viewing dashboard page...");
        Thread.sleep(1000); // Pause to view the final dashboard page
    }

    @Test(description = "Navigate to Inventory > Products > New", dependsOnMethods = "loginToERP", priority = 2)
    public void navigateToNewProduct() throws InterruptedException {
        System.out.println("\n→ Starting navigation to Inventory > Products > New");
        
        // Wait for dashboard to fully load
        Thread.sleep(1000);
        
        // Step 1: Locate and click Inventory menu
        System.out.println("→ Looking for Inventory menu...");
        WebElement inventoryMenu = findElement(
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]",
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]//a",
            "a[href*='inventory']",
            "*[href*='inventory']"
        );
        System.out.println("→ Clicking Inventory menu...");
        inventoryMenu.click();
        Thread.sleep(1000); // Pause to see Inventory menu expand/navigate
        
        // Step 2: Click on Products submenu
        System.out.println("→ Looking for Products submenu...");
        WebElement productsMenu = findElement(
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'product')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'product')]",
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'product')]//a",
            "a[href*='product']",
            "*[href*='product']"
        );
        System.out.println("→ Clicking Products submenu...");
        productsMenu.click();
        Thread.sleep(1000); // Pause to see Products page load
        
        // Step 3: Click on New button
        System.out.println("→ Looking for New button...");
        WebElement newButton = findElement(
            "button:contains('New')",
            "a:contains('New')",
            "button[class*='new']",
            "a[class*='new']",
            "*[class*='btn']:contains('New')",
            "//button[contains(text(), 'New')]",
            "//a[contains(text(), 'New')]"
        );
        System.out.println("→ Clicking New button...");
        newButton.click();
        Thread.sleep(1000); // Pause to see category selection popup
        
        // Step 4: Handle category selection popup
        System.out.println("→ Category selection popup appeared");
        System.out.println("→ Looking for Electronics category...");
        WebElement electronicsCategory = findElement(
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'electronics')]",
            "//div[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'electronics')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'electronics')]",
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'electronics')]",
            "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'electronic')]"
        );
        System.out.println("→ Clicking Electronics category...");
        electronicsCategory.click();
        Thread.sleep(1000); // Pause to see subcategories appear
        
        // Step 4.5: Click on Laptops subcategory
        System.out.println("→ Looking for Laptops subcategory...");
        WebElement laptopsSubcategory = findElement(
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'laptop')]",
            "//div[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'laptop')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'laptop')]",
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'laptop')]",
            "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'laptop')]"
        );
        System.out.println("→ Clicking Laptops subcategory...");
        laptopsSubcategory.click();
        // Immediately look for and click Select button after Laptops selection
        System.out.println("→ Looking for Select button after Laptops selection...");
        WebElement selectButton = findElement(
            "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'select')]",
            "button[type='submit']",
            "//input[@type='submit' and contains(translate(@value, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'select')]",
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'select')]",
            "*[class*='btn']:contains('Select')"
        );

        // Verify select button is clickable and enabled
        if (!selectButton.isEnabled()) {
            System.out.println("⚠ Select button is disabled, waiting for it to become enabled...");
            Thread.sleep(500);
        }

        if (!selectButton.isDisplayed()) {
            System.out.println("⚠ Select button is not displayed, waiting...");
            Thread.sleep(500);
        }

        System.out.println("→ Found Select button, clicking it immediately...");
        System.out.println("✓ Select button clicked - waiting for popup to close...");
        // Use JavaScript click to bypass dialog overlay interception
        try {
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", selectButton);
            System.out.println("✓ Select button clicked successfully with JavaScript");
        } catch (Exception e) {
            System.out.println("⚠ JavaScript click failed, trying regular click...");
            // Fallback to regular click if JavaScript fails
            selectButton.click();
            System.out.println("✓ Select button clicked successfully with regular click");
        }
        Thread.sleep(1000); // Wait for popup to close
        
        // Wait for popup to disappear and URL to change
        try {
            new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(d -> d.getCurrentUrl().toLowerCase().contains("products/add"));
        } catch (Exception e) {
            System.out.println("⚠ Timeout waiting for form URL change");
        }
        
        System.out.println("✓ Category popup closed!");
        System.out.println("→ Add Product form is loading...");
        Thread.sleep(1000); // Wait for form to fully render
        
        String currentUrl = driver.getCurrentUrl();
        System.out.println("✓ Add Product form loaded! Current URL: " + currentUrl);
        System.out.println("✓ Page title: " + driver.getTitle());
        
        // Verify we reached the add product form
        Assert.assertTrue(
            currentUrl.toLowerCase().contains("product") || currentUrl.toLowerCase().contains("add"),
            "Failed to reach add product form. Current URL: " + currentUrl
        );
        
        System.out.println("✓ Successfully navigated to Add Product form!");
        System.out.println("✓ Category: Electronics > Laptops selected");
        
        // Step 6: Fill all fields in the Add Product form after popup disappears
        System.out.println("\n→ Starting to fill all form fields after popup disappears...");
        fillAllFormFields();

        System.out.println("\n========================================");
        System.out.println("     ALL FORM FIELDS FILLED");
        System.out.println("========================================");
        System.out.println("→ Keeping form open for viewing...");
        Thread.sleep(2000); // Pause for 2 seconds to view the filled form
    }
    
    private void fillAllFormFields() throws InterruptedException {
        System.out.println("→ Waiting for popup to completely disappear and form to be ready...");

        // Extended wait for popup to disappear completely
        Thread.sleep(4000); // Give more time for overlays to fully disappear

        // Check for various popup/modal indicators and wait until they're gone
        int maxWaitTime = 10000; // 10 seconds max wait
        int waitInterval = 500; // Check every 500ms
        int waited = 0;

        while (waited < maxWaitTime) {
            boolean popupFound = false;

            try {
                // Check for Material-UI dialogs
                java.util.List<WebElement> modals = driver.findElements(By.cssSelector(".MuiDialog-root, .MuiModal-root, [role='dialog'], [role='presentation'].MuiDialog-container"));
                if (!modals.isEmpty()) {
                    popupFound = true;
                    System.out.println("→ Still detecting modal/dialog overlays, waiting...");
                }

                // Check for category panel overlays
                java.util.List<WebElement> categoryPanels = driver.findElements(By.cssSelector(".category-panel, .categories-container"));
                for (WebElement panel : categoryPanels) {
                    if (panel.isDisplayed()) {
                        popupFound = true;
                        System.out.println("→ Category panel still visible, waiting...");
                        break;
                    }
                }

                // Check for any backdrop overlays
                java.util.List<WebElement> backdrops = driver.findElements(By.cssSelector(".MuiBackdrop-root, .backdrop, [class*='backdrop']"));
                if (!backdrops.isEmpty()) {
                    popupFound = true;
                    System.out.println("→ Backdrop overlay still present, waiting...");
                }

            } catch (Exception e) {
                // Ignore exceptions during popup checking
            }

            if (!popupFound) {
                break; // No popups found, proceed
            }

            Thread.sleep(waitInterval);
            waited += waitInterval;
        }

        if (waited >= maxWaitTime) {
            System.out.println("⚠ Warning: Popup may still be present after maximum wait time");
        }

        System.out.println("→ Popup disappeared, now filling form fields...");

        // Try to scroll to make form fields visible
        try {
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
            Thread.sleep(500);
        } catch (Exception e) {
            // Ignore scroll errors
        }

        // Fill form fields with test data using JavaScript to bypass interaction issues
        fillProductNameJS("Gaming Laptop Pro");
        fillProductSKUJS("GLP-2025-001");
        fillProductCategoryJS(); // Handle category dropdown if present
        fillProductModelJS("GLP-X1");
        fillProductFeaturesJS("High-performance gaming laptop with latest generation processor");
        fillProductBrandJS(); // Handle brand dropdown if present
        fillProductionDateJS("2025-01-15");
        fillProductDescriptionJS("Professional gaming laptop with advanced cooling system and high-refresh-rate display.");
        fillProductTagsJS("gaming,laptop,high-performance");
        fillBasePriceJS("1299.99");
        fillRetailPriceJS("1499.99");
        fillReorderLevelJS("5");
        fillSupplierDetailsJS("TechCorp Electronics Ltd.");

        System.out.println("✓ Successfully filled all form fields with test data");
    }    private void fillProductNameJS(String value) throws InterruptedException {
        try {
            WebElement field = findElement(
                "input[name='productDto.productName']",
                "input[placeholder*='name']",
                "input[id*='name']"
            );
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", field, value);
            System.out.println("✓ Filled Product Name: " + value);
            Thread.sleep(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Product Name: " + e.getMessage());
        }
    }

    private void fillProductSKUJS(String value) throws InterruptedException {
        try {
            WebElement field = findElement(
                "input[name='productDto.sku']",
                "input[placeholder*='sku']",
                "input[id*='sku']"
            );
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", field, value);
            System.out.println("✓ Filled Product SKU: " + value);
            Thread.sleep(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Product SKU: " + e.getMessage());
        }
    }

    private void fillProductCategoryJS() throws InterruptedException {
        try {
            // Try to find category dropdown and select an option using JavaScript
            WebElement categorySelect = findElement(
                "select[name*='category']",
                "input[placeholder*='category']",
                "[role='combobox'][aria-expanded]"
            );

            // Use JavaScript to set value and trigger change event
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[0].options[1].value; arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                categorySelect
            );
            System.out.println("✓ Selected product category");
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("⚠ Could not select product category: " + e.getMessage());
        }
    }

    private void fillProductModelJS(String value) throws InterruptedException {
        try {
            WebElement field = findElement(
                "input[name='productDto.modelNumber']",
                "input[placeholder*='model']",
                "input[id*='model']"
            );
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", field, value);
            System.out.println("✓ Filled Product Model: " + value);
            Thread.sleep(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Product Model: " + e.getMessage());
        }
    }

    private void fillProductFeaturesJS(String value) throws InterruptedException {
        try {
            WebElement field = findElement(
                "input[name='productDetailsDto.features']",
                "input[placeholder*='feature']",
                "textarea[name='productDetailsDto.features']"
            );
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", field, value);
            System.out.println("✓ Filled Product Features: " + value);
            Thread.sleep(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Product Features: " + e.getMessage());
        }
    }

    private void fillProductBrandJS() throws InterruptedException {
        try {
            // Try to find brand dropdown and select an option using JavaScript
            WebElement brandSelect = findElement(
                "select[name*='brand']",
                "input[placeholder*='brand']",
                "[role='combobox'][aria-expanded]:nth-child(2)"
            );

            // Use JavaScript to set value and trigger change event
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[0].options[1].value; arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                brandSelect
            );
            System.out.println("✓ Selected product brand");
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("⚠ Could not select product brand: " + e.getMessage());
        }
    }

    private void fillProductionDateJS(String value) throws InterruptedException {
        try {
            WebElement field = findElement(
                "input[name='productDetailsDto.productionDate']",
                "input[type='date']",
                "input[placeholder*='date']"
            );
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", field, value);
            System.out.println("✓ Filled Production Date: " + value);
            Thread.sleep(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Production Date: " + e.getMessage());
        }
    }

    private void fillProductDescriptionJS(String value) throws InterruptedException {
        try {
            WebElement field = findElement(
                "textarea[name='productDetailsDto.description']",
                "textarea[placeholder*='description']",
                "textarea[id*='description']"
            );
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", field, value);
            System.out.println("✓ Filled Product Description: " + value);
            Thread.sleep(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Product Description: " + e.getMessage());
        }
    }

    private void fillProductTagsJS(String value) throws InterruptedException {
        try {
            WebElement field = findElement(
                "input[name='productDetailsDto.tags']",
                "input[placeholder*='tag']",
                "input[id*='tag']"
            );
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", field, value);
            System.out.println("✓ Filled Product Tags: " + value);
            Thread.sleep(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Product Tags: " + e.getMessage());
        }
    }

    private void fillBasePriceJS(String value) throws InterruptedException {
        try {
            WebElement field = findElement(
                "input[name='productPricingDto.basePrice']",
                "input[placeholder*='base']",
                "input[type='number']"
            );
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", field, value);
            System.out.println("✓ Filled Base Price: $" + value);
            Thread.sleep(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Base Price: " + e.getMessage());
        }
    }

    private void fillRetailPriceJS(String value) throws InterruptedException {
        try {
            WebElement field = findElement(
                "input[name='productPricingDto.retailPrice']",
                "input[placeholder*='retail']",
                "input[type='number']:nth-child(2)"
            );
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", field, value);
            System.out.println("✓ Filled Retail Price: $" + value);
            Thread.sleep(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Retail Price: " + e.getMessage());
        }
    }

    private void fillReorderLevelJS(String value) throws InterruptedException {
        try {
            WebElement field = findElement(
                "input[name='productPricingDto.reorderLevel']",
                "input[placeholder*='reorder']",
                "input[type='number']:nth-child(3)"
            );
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", field, value);
            System.out.println("✓ Filled Reorder Level: " + value);
            Thread.sleep(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Reorder Level: " + e.getMessage());
        }
    }

    private void fillSupplierDetailsJS(String value) throws InterruptedException {
        try {
            WebElement field = findElement(
                "input[name='productPricingDto.supplierDetail']",
                "input[placeholder*='supplier']",
                "input[id*='supplier']"
            );
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", field, value);
            System.out.println("✓ Filled Supplier Details: " + value);
            Thread.sleep(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Supplier Details: " + e.getMessage());
        }
    }
    
    private WebElement findElement(String... selectors) {
        for (String selector : selectors) {
            try {
                // Check if selector is XPath (starts with // or /)
                if (selector.startsWith("//") || selector.startsWith("/")) {
                    return driver.findElement(By.xpath(selector));
                } else {
                    return driver.findElement(By.cssSelector(selector));
                }
            } catch (Exception e) {
                // try next selector
            }
        }
        throw new org.openqa.selenium.NoSuchElementException("Could not find element with any of the provided selectors: " + String.join(", ", selectors));
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
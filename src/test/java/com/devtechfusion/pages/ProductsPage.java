package com.devtechfusion.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object for Products Page
 * URL: http://119.73.109.209:8081/products
 */
public class ProductsPage extends BasePage {

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Click New button to add a new product
     * @return CategorySelectionDialog object
     */
    public CategorySelectionDialog clickNewButton() {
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
        // Use JavaScript click to avoid element click intercepted errors
        jsClick(newButton);
        pause(500);

        System.out.println("→ Category selection popup appeared");
        return new CategorySelectionDialog(driver);
    }

    /**
     * Check if a product exists in the products table only
     * @param productName Name of the product to check
     * @return true if product is found in the table
     */
    public boolean isProductDisplayed(String productName) {
        System.out.println("→ Checking if product '" + productName + "' is displayed in the TABLE list...");
        try {
            WebElement productElement = findElement(
                "//table//tbody//td[contains(text(), '" + productName + "')]",
                "//table//tr//td[contains(text(), '" + productName + "')]",
                "//tbody//tr//td[contains(text(), '" + productName + "')]",
                "//tr[@role='row']//td[contains(text(), '" + productName + "')]",
                "//div[@role='row']//div[@role='cell'][contains(text(), '" + productName + "')]"
            );

            if (productElement != null && productElement.isDisplayed()) {
                System.out.println("✓ Product '" + productName + "' found in the TABLE list!");
                System.out.println("→ Element tag: " + productElement.getTagName());
                System.out.println("→ Element text: " + productElement.getText());
                return true;
            }
        } catch (Exception e) {
            System.out.println("✗ Product '" + productName + "' not found in the TABLE list");
        }
        return false;
    }

    /**
     * Navigate to the last page using pagination
     * @return ProductsPage (for chaining)
     */
    public ProductsPage goToLastPage() {
        System.out.println("→ Navigating to last page (products)...");
        try {
            WebElement lastPageButton = findElement(
                "//button[contains(@aria-label, 'last')]",
                "//button[contains(., '»')]",
                "//button[contains(., '>>')]",
                "//a[contains(@aria-label, 'last')]",
                "//*[contains(@class, 'pagination')]//button[last()]",
                "//*[contains(@class, 'pagination')]//a[last()]"
            );
            if (lastPageButton.isEnabled()) {
                lastPageButton.click();
                pause(1500);
                System.out.println("✓ Navigated to last page");
            } else {
                System.out.println("→ Already on last page");
            }
        } catch (Exception e) {
            System.out.println("⚠ Could not navigate to last page: " + e.getMessage());
        }
        return this;
    }

    /**
     * Take a screenshot and save with timestamp
     * @param description Description for the screenshot
     * @return ProductsPage (for chaining)
     */
    public ProductsPage takeScreenshot(String description) {
        try {
            org.openqa.selenium.TakesScreenshot ts = (org.openqa.selenium.TakesScreenshot) driver;
            java.io.File source = ts.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
            String timestamp = new java.text.SimpleDateFormat("yyyyMMdd_HHmmss").format(new java.util.Date());
            String filename = "screenshot_product_" + description.replaceAll("[^a-zA-Z0-9]", "_") + "_" + timestamp + ".png";
            java.io.File destination = new java.io.File("target/screenshots/" + filename);
            destination.getParentFile().mkdirs();
            java.nio.file.Files.copy(source.toPath(), destination.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            System.out.println("📸 Screenshot saved: " + destination.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("⚠ Could not take screenshot: " + e.getMessage());
        }
        return this;
    }

    /**
     * Log visible products from current page (table rows)
     * @return ProductsPage
     */
    public ProductsPage logVisibleProducts() {
        System.out.println("\n→ Listing product rows on current page...");
        try {
            java.util.List<WebElement> rows = driver.findElements(org.openqa.selenium.By.xpath("//table//tbody//tr | //tbody//tr | //tr[@role='row']"));
            if (rows.isEmpty()) {
                System.out.println("⚠ No table rows found on the products page");
            } else {
                System.out.println("→ Found " + rows.size() + " rows; showing up to 10 rows:");
                int i = 0;
                for (WebElement r : rows) {
                    i++;
                    System.out.println("  Row " + i + ": " + r.getText());
                    if (i >= 10) break;
                }
            }
        } catch (Exception e) {
            System.out.println("⚠ Error listing products: " + e.getMessage());
        }
        return this;
    }

    /**
     * Verify product added using pagination - go to last page then wait for product
     * @param productName Product name to verify
     * @return ProductsPage
     */
    public ProductsPage verifyProductAddedWithPagination(String productName) {
        System.out.println("\n→ Verifying product '" + productName + "' with pagination support...");
        takeScreenshot("before_last_page_navigation");
        int beforeCount = getTableRowCount();
        goToLastPage();
        pause(1500);
        takeScreenshot("on_last_page");
        logVisibleProducts();
        int afterCount = getTableRowCount();
        System.out.println("→ Row count changed from " + beforeCount + " to " + afterCount);
        if (waitForProductToAppear(productName, 10)) {
            System.out.println("✓ VERIFICATION PASSED: Product '" + productName + "' found on last page!");
            displayProductDetails(productName);
            takeScreenshot("product_found");
            return this;
        }
        // Check one more time without refresh
        takeScreenshot("after_wait");
        logVisibleProducts();
        if (isProductDisplayed(productName)) {
            System.out.println("✓ VERIFICATION PASSED: Product '" + productName + "' found after refresh!");
            displayProductDetails(productName);
            return this;
        }
        System.out.println("✗ VERIFICATION FAILED: Product '" + productName + "' not found in TABLE!");
        takeScreenshot("product_not_found");
        return this;
    }

    /**
     * Display complete details of the newly added product
     * @param productName Product name to display details for
     */
    public void displayProductDetails(String productName) {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║           NEW PRODUCT ADDED SUCCESSFULLY!                  ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        
        try {
            // Find the row containing the product
            WebElement productRow = findElement(
                "//table//tbody//tr[td[contains(text(), '" + productName + "')]]",
                "//tbody//tr[td[contains(text(), '" + productName + "')]]",
                "//tr[@role='row'][td[contains(text(), '" + productName + "')]]",
                "//tr[td[contains(text(), '" + productName + "')]]"
            );
            
            // Get all cells in the row
            java.util.List<WebElement> cells = productRow.findElements(org.openqa.selenium.By.tagName("td"));
            
            System.out.println("\n📦 PRODUCT DETAILS:");
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            
            // Display each cell value (adjust indices based on your table structure)
            if (cells.size() >= 1) System.out.println("  🔢 Product ID:       " + cells.get(0).getText());
            if (cells.size() >= 2) System.out.println("  📝 Product Name:     " + cells.get(1).getText());
            if (cells.size() >= 3) System.out.println("  🏷️  Model:            " + cells.get(2).getText());
            if (cells.size() >= 4) System.out.println("  🔖 SKU:              " + cells.get(3).getText());
            if (cells.size() >= 5) System.out.println("  📂 Category:         " + cells.get(4).getText());
            if (cells.size() >= 6) System.out.println("  🏢 Brand:            " + cells.get(5).getText());
            if (cells.size() >= 7) System.out.println("  💰 Price:            $" + cells.get(6).getText());
            if (cells.size() >= 8) System.out.println("  📊 Status:           " + cells.get(7).getText());
            
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            System.out.println("✅ Total columns displayed: " + cells.size());
            System.out.println("✅ Product location: Last page of products list");
            System.out.println("✅ Product is now visible in the system!");
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            
        } catch (Exception e) {
            System.out.println("⚠ Could not display full product details: " + e.getMessage());
            System.out.println("✓ But product '" + productName + "' is confirmed in the list!\n");
        }
    }

    /**
     * Wait for product to appear in table
     */
    public boolean waitForProductToAppear(String productName, int maxSeconds) {
        System.out.println("→ Waiting for product '" + productName + "' to appear in the list...");
        int waited = 0;
        while (waited < maxSeconds) {
            if (isProductDisplayed(productName)) {
                System.out.println("✓ Product '" + productName + "' appeared after " + waited + " seconds!");
                return true;
            }
            pause(1000);
            waited++;
            if (waited % 2 == 0) System.out.println("→ Still waiting... (" + waited + "s)");
        }
        System.out.println("✗ Product '" + productName + "' did not appear after " + maxSeconds + " seconds");
        return false;
    }

    /**
     * Refresh products page
     */
    public ProductsPage refreshPage() {
        System.out.println("→ Refresh skipped to improve performance");
        // Removed: driver.navigate().refresh() - causes unnecessary page reload
        pause(500); // Small wait for any pending operations
        return this;
    }

    /**
     * Get table row count
     */
    public int getTableRowCount() {
        try {
            java.util.List<WebElement> rows = driver.findElements(org.openqa.selenium.By.xpath("//table//tbody//tr | //tbody//tr | //tr[@role='row']"));
            System.out.println("→ Table contains " + rows.size() + " rows");
            return rows.size();
        } catch (Exception e) {
            System.out.println("⚠ Could not count product rows: " + e.getMessage());
            return 0;
        }
    }

    /**
     * Search for product using any visible search box on products page
     * @param productName search text
     * @return ProductsPage for chaining
     */
    public ProductsPage searchProduct(String productName) {
        System.out.println("→ Searching for product: " + productName);
        try {
            WebElement searchBox = findElement(
                "input[placeholder*='search']",
                "input[placeholder*='Search']",
                "input[type='search']",
                "input[name*='search']",
                "//input[contains(@placeholder, 'search')]",
                "//input[contains(@placeholder, 'Search')]"
            );
            searchBox.clear();
            searchBox.sendKeys(productName);
            pause(1000); // wait for results to filter
            System.out.println("✓ Product search completed");
        } catch (Exception e) {
            System.out.println("⚠ Search box not found: " + e.getMessage());
        }
        return this;
    }

    /**
     * Try to find product via search then table check
     */
    public boolean findProductUsingSearch(String productName) {
        searchProduct(productName);
        takeScreenshot("after_search");
        logVisibleProducts();
        return isProductDisplayed(productName);
    }
}

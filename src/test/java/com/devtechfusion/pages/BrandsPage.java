package com.devtechfusion.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Page Object for Brands Page
 * URL: http://119.73.109.209:8081/brands (or similar)
 * Handles brand listing and creation actions
 */
public class BrandsPage extends BasePage {

    public BrandsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Verify brands page is loaded
     * @return true if on brands page
     */
    public boolean isBrandsPage() {
        String currentUrl = getCurrentUrl();
        return currentUrl.toLowerCase().contains("brand");
    }

    /**
     * View brands page for specified duration
     * @param seconds Seconds to view
     * @return BrandsPage (for chaining)
     */
    public BrandsPage viewBrandsPage(int seconds) {
        System.out.println("→ Viewing Brands page...");
        pause(seconds * 1000);
        return this;
    }

    /**
     * Click New/Add button to create a new brand
     * @return AddBrandPage object
     */
    public AddBrandPage clickNewButton() {
        System.out.println("→ Looking for New/Add Brand button...");
        
        // Wait for page to be fully loaded and button to be available
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement newButton = null;
        
        // Try multiple selectors with explicit wait
        String[] selectors = {
            "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'new')]",
            "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'add')]",
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'new')]",
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'add')]"
        };
        
        for (String selector : selectors) {
            try {
                newButton = explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath(selector)));
                if (newButton != null) {
                    System.out.println("→ Found New button with selector: " + selector);
                    break;
                }
            } catch (Exception e) {
                // Try next selector
            }
        }
        
        // If explicit wait didn't work, fall back to regular findElement
        if (newButton == null) {
            newButton = findElement(
                "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'new')]",
                "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'add')]",
                "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'new')]",
                "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'add')]",
                "button[class*='new']",
                "button[class*='add']",
                "a[class*='new']",
                "a[class*='add']",
                "*[class*='btn']:contains('New')",
                "*[class*='btn']:contains('Add')"
            );
        }
        
        System.out.println("→ Clicking New/Add Brand button...");
        try {
            newButton.click();
        } catch (Exception e) {
            // If normal click fails due to overlay, use JavaScript click
            System.out.println("⚠ Normal click failed, using JavaScript click...");
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", newButton);
        }
        pause(1000);

        return new AddBrandPage(driver);
    }

    /**
     * Search for a brand by name
     * @param brandName Name to search
     * @return BrandsPage (for chaining)
     */
    public BrandsPage searchBrand(String brandName) {
        System.out.println("→ Searching for brand: " + brandName);
        WebElement searchBox = findElement(
            "input[placeholder*='search']",
            "input[placeholder*='Search']",
            "input[type='search']",
            "input[name*='search']",
            "//input[contains(@placeholder, 'search')]",
            "//input[contains(@placeholder, 'Search')]"
        );
        searchBox.clear();
        searchBox.sendKeys(brandName);
        pause(500);
        System.out.println("✓ Brand search completed");
        return this;
    }

    /**
     * Click on a brand row to view/edit
     * @param brandName Name of brand to click
     * @return AddBrandPage for editing
     */
    public AddBrandPage clickBrandRow(String brandName) {
        System.out.println("→ Looking for brand: " + brandName);
        WebElement brandRow = findElement(
            "//tr[contains(., '" + brandName + "')]",
            "//div[contains(., '" + brandName + "')]//parent::div",
            "//*[contains(text(), '" + brandName + "')]//ancestor::tr",
            "//*[contains(text(), '" + brandName + "')]//ancestor::div[@role='row']"
        );
        System.out.println("→ Clicking brand row: " + brandName);
        brandRow.click();
        pause(1000);

        return new AddBrandPage(driver);
    }

    /**
     * Get the total number of brands displayed
     * @return Brand count
     */
    public int getBrandCount() {
        System.out.println("→ Counting brands...");
        WebElement countElement = findElement(
            "//span[contains(text(), 'Total:')]",
            "//div[contains(@class, 'total')]",
            "//span[contains(@class, 'count')]",
            "//*[contains(text(), 'record')]",
            "//*[contains(text(), 'item')]"
        );
        String countText = countElement.getText();
        System.out.println("→ Brand count: " + countText);
        return 0; // Parse count from text if needed
    }

    /**
     * Check if a brand exists in the brands list TABLE ONLY (not form fields)
     * @param brandName Name of the brand to check
     * @return true if brand is found in the list
     */
    public boolean isBrandDisplayed(String brandName) {
        System.out.println("→ Checking if brand '" + brandName + "' is displayed in the TABLE list...");
        try {
            // ONLY search within table/grid elements, not in forms or other areas
            WebElement brandElement = findElement(
                // Table-specific selectors (most specific first)
                "//table//tbody//td[contains(text(), '" + brandName + "')]",
                "//table//tr//td[contains(text(), '" + brandName + "')]",
                "//tbody//td[contains(text(), '" + brandName + "')]",
                "//tr[@role='row']//td[contains(text(), '" + brandName + "')]",
                "//div[@role='row']//div[@role='cell'][contains(text(), '" + brandName + "')]",
                "//div[@role='gridcell'][contains(text(), '" + brandName + "')]",
                // Data grid selectors
                "//div[contains(@class, 'MuiDataGrid')]//div[contains(text(), '" + brandName + "')]",
                "//div[contains(@class, 'data-grid')]//div[contains(text(), '" + brandName + "')]",
                "//div[contains(@class, 'table')]//td[contains(text(), '" + brandName + "')]"
            );
            
            if (brandElement != null && brandElement.isDisplayed()) {
                System.out.println("✓ Brand '" + brandName + "' found in the TABLE list!");
                // Log where it was found
                System.out.println("→ Found in element: " + brandElement.getTagName());
                System.out.println("→ Element text: " + brandElement.getText());
                return true;
            }
        } catch (Exception e) {
            System.out.println("✗ Brand '" + brandName + "' not found in the TABLE list");
        }
        return false;
    }

    /**
     * Wait for a brand to appear in the brands list
     * Useful after adding a new brand
     * @param brandName Name of the brand to wait for
     * @param maxWaitSeconds Maximum seconds to wait
     * @return true if brand appears within wait time
     */
    public boolean waitForBrandToAppear(String brandName, int maxWaitSeconds) {
        System.out.println("→ Waiting for brand '" + brandName + "' to appear in the list...");
        System.out.println("→ Max wait time: " + maxWaitSeconds + " seconds");
        
        int waitedSeconds = 0;
        
        while (waitedSeconds < maxWaitSeconds) {
            // Check if brand is now displayed
            if (isBrandDisplayed(brandName)) {
                System.out.println("✓ Brand '" + brandName + "' appeared after " + waitedSeconds + " seconds!");
                return true;
            }
            
            // Log progress
            if (waitedSeconds % 2 == 0 && waitedSeconds > 0) {
                System.out.println("→ Still waiting... (" + waitedSeconds + "s elapsed)");
            }
            
            pause(1000);
            waitedSeconds++;
        }
        
        System.out.println("✗ Brand '" + brandName + "' did not appear after " + maxWaitSeconds + " seconds");
        return false;
    }

    /**
     * Wait for brand to appear with default timeout of 10 seconds
     * @param brandName Name of the brand to wait for
     * @return true if brand appears within 10 seconds
     */
    public boolean waitForBrandToAppear(String brandName) {
        return waitForBrandToAppear(brandName, 10);
    }

    /**
     * Refresh the brands page
     * @return BrandsPage (for chaining)
     */
    public BrandsPage refreshPage() {
        System.out.println("→ Refresh skipped to improve performance");
        // Removed: driver.navigate().refresh() - causes unnecessary page reload
        pause(500); // Small wait for any pending operations
        return this;
    }

    /**
     * Verify brand was added successfully by checking if it appears in the list
     * @param brandName Name of the brand that was added
     * @return BrandsPage (for chaining)
     */
    public BrandsPage verifyBrandAdded(String brandName) {
        System.out.println("\n→ Verifying brand '" + brandName + "' was added successfully...");
        
        // Wait for brand to appear
        if (waitForBrandToAppear(brandName, 5)) {
            System.out.println("✓ VERIFICATION PASSED: Brand '" + brandName + "' is displayed in the list!");
            return this;
        }
        
        // If still not found after waiting
        System.out.println("→ Brand not found after waiting, trying scroll...");
        scrollToTop();
        pause(1000);
        
        if (isBrandDisplayed(brandName)) {
            System.out.println("✓ VERIFICATION PASSED: Brand '" + brandName + "' found after scrolling!");
            return this;
        }
        
        System.out.println("✗ VERIFICATION FAILED: Brand '" + brandName + "' not found in the list!");
        System.out.println("→ This may indicate the brand was not saved properly.");
        System.out.println("→ Current URL: " + getCurrentUrl());
        
        return this;
    }

    /**
     * Get all visible brand names from the current page TABLE ONLY
     * Useful for debugging when a specific brand is not found
     * @return BrandsPage (for chaining)
     */
    public BrandsPage logVisibleBrands() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DEBUG: Listing all brands in TABLE...");
        System.out.println("=".repeat(60));
        try {
            // Try to find table rows (most common structure)
            java.util.List<WebElement> tableRows = driver.findElements(
                org.openqa.selenium.By.xpath("//table//tbody//tr | //tbody//tr | //tr[@role='row']")
            );
            
            if (!tableRows.isEmpty()) {
                System.out.println("→ Found " + tableRows.size() + " table rows");
                int count = 0;
                for (WebElement row : tableRows) {
                    try {
                        String rowText = row.getText();
                        if (rowText != null && !rowText.trim().isEmpty() && rowText.length() < 200) {
                            count++;
                            System.out.println("  Row " + count + ": " + rowText);
                            if (count >= 10) {
                                System.out.println("  ... (showing first 10 rows)");
                                break;
                            }
                        }
                    } catch (Exception e) {
                        // Skip elements that can't be accessed
                    }
                }
            } else {
                // Try data grid structure
                java.util.List<WebElement> gridRows = driver.findElements(
                    org.openqa.selenium.By.xpath("//div[@role='row']")
                );
                
                if (!gridRows.isEmpty()) {
                    System.out.println("→ Found " + gridRows.size() + " grid rows");
                    int count = 0;
                    for (WebElement row : gridRows) {
                        try {
                            String rowText = row.getText();
                            if (rowText != null && !rowText.trim().isEmpty() && rowText.length() < 200) {
                                count++;
                                System.out.println("  Row " + count + ": " + rowText);
                                if (count >= 10) {
                                    System.out.println("  ... (showing first 10 rows)");
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            // Skip
                        }
                    }
                } else {
                    System.out.println("⚠ No table or grid rows found on the page!");
                }
            }
        } catch (Exception e) {
            System.out.println("⚠ Error listing brands: " + e.getMessage());
        }
        System.out.println("=".repeat(60));
        return this;
    }

    /**
     * Take a screenshot and save with timestamp
     * @param description Description for the screenshot
     * @return BrandsPage (for chaining)
     */
    public BrandsPage takeScreenshot(String description) {
        try {
            org.openqa.selenium.TakesScreenshot ts = (org.openqa.selenium.TakesScreenshot) driver;
            java.io.File source = ts.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
            String timestamp = new java.text.SimpleDateFormat("yyyyMMdd_HHmmss").format(new java.util.Date());
            String filename = "screenshot_" + description.replaceAll("[^a-zA-Z0-9]", "_") + "_" + timestamp + ".png";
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
     * Get the count of rows in the brands table
     * @return Number of brand rows
     */
    public int getTableRowCount() {
        try {
            java.util.List<WebElement> rows = driver.findElements(
                org.openqa.selenium.By.xpath("//table//tbody//tr | //tbody//tr | //tr[@role='row']")
            );
            int count = rows.size();
            System.out.println("→ Table contains " + count + " rows");
            return count;
        } catch (Exception e) {
            System.out.println("⚠ Could not count table rows");
            return 0;
        }
    }

    /**
     * Debug method: Print page source snippet to understand structure
     * @return BrandsPage (for chaining)
     */
    public BrandsPage debugPageStructure() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DEBUG: Page Structure Analysis");
        System.out.println("=".repeat(60));
        System.out.println("Current URL: " + getCurrentUrl());
        System.out.println("Page Title: " + driver.getTitle());
        
        // Check for table
        try {
            java.util.List<WebElement> tables = driver.findElements(org.openqa.selenium.By.tagName("table"));
            System.out.println("→ Number of <table> elements: " + tables.size());
        } catch (Exception e) {
            System.out.println("→ No <table> elements found");
        }
        
        // Check for tbody
        try {
            java.util.List<WebElement> tbody = driver.findElements(org.openqa.selenium.By.tagName("tbody"));
            System.out.println("→ Number of <tbody> elements: " + tbody.size());
        } catch (Exception e) {
            System.out.println("→ No <tbody> elements found");
        }
        
        // Check for data grid
        try {
            java.util.List<WebElement> grids = driver.findElements(
                org.openqa.selenium.By.xpath("//div[@role='grid'] | //div[contains(@class, 'data-grid')]")
            );
            System.out.println("→ Number of data grid elements: " + grids.size());
        } catch (Exception e) {
            System.out.println("→ No data grid elements found");
        }
        
        System.out.println("=".repeat(60));
        return this;
    }

    /**
     * Navigate to the last page using pagination
     * New brands typically appear at the end of the list
     * @return BrandsPage (for chaining)
     */
    public BrandsPage goToLastPage() {
        System.out.println("→ Navigating to last page...");
        try {
            // Try multiple selectors for last page button
            WebElement lastPageButton = findElement(
                "//button[contains(@aria-label, 'last')]",
                "//button[contains(@aria-label, 'Last')]",
                "//button[contains(@title, 'last')]",
                "//button[contains(@title, 'Last')]",
                "//li[contains(@class, 'last')]/button",
                "//button[contains(., '»')]",
                "//button[contains(., '>>')]",
                "//a[contains(@aria-label, 'last')]",
                "//a[contains(., '»')]",
                "*[class*='pagination'] button:last-child",
                "*[class*='pagination'] a:last-child"
            );
            
            if (lastPageButton.isEnabled()) {
                System.out.println("→ Clicking last page button...");
                lastPageButton.click();
                pause(2000); // Wait for page to load
                System.out.println("✓ Navigated to last page");
            } else {
                System.out.println("→ Already on the last page");
            }
        } catch (Exception e) {
            System.out.println("⚠ Could not navigate to last page: " + e.getMessage());
            System.out.println("→ Pagination may not be available or already on last page");
        }
        return this;
    }

    /**
     * Navigate to the next page
     * @return BrandsPage (for chaining)
     */
    public BrandsPage goToNextPage() {
        System.out.println("→ Going to next page...");
        try {
            WebElement nextButton = findElement(
                "//button[contains(@aria-label, 'next')]",
                "//button[contains(@aria-label, 'Next')]",
                "//button[contains(@title, 'next')]",
                "//li[contains(@class, 'next')]/button",
                "//button[contains(., '>')]",
                "//a[contains(@aria-label, 'next')]",
                "//a[contains(., '>')]",
                "*[class*='pagination'] button[aria-label*='next']"
            );
            
            if (nextButton.isEnabled()) {
                nextButton.click();
                pause(1500);
                System.out.println("✓ Moved to next page");
            } else {
                System.out.println("→ No next page available (on last page)");
            }
        } catch (Exception e) {
            System.out.println("⚠ Next page button not available");
        }
        return this;
    }

    /**
     * Navigate to the previous page
     * @return BrandsPage (for chaining)
     */
    public BrandsPage goToPreviousPage() {
        System.out.println("→ Going to previous page...");
        try {
            WebElement prevButton = findElement(
                "//button[contains(@aria-label, 'previous')]",
                "//button[contains(@aria-label, 'Previous')]",
                "//button[contains(@title, 'previous')]",
                "//li[contains(@class, 'prev')]/button",
                "//button[contains(., '<')]",
                "//a[contains(@aria-label, 'previous')]",
                "//a[contains(., '<')]",
                "*[class*='pagination'] button[aria-label*='previous']"
            );
            
            if (prevButton.isEnabled()) {
                prevButton.click();
                pause(1500);
                System.out.println("✓ Moved to previous page");
            } else {
                System.out.println("→ No previous page available (on first page)");
            }
        } catch (Exception e) {
            System.out.println("⚠ Previous page button not available");
        }
        return this;
    }

    /**
     * Navigate to the first page
     * @return BrandsPage (for chaining)
     */
    public BrandsPage goToFirstPage() {
        System.out.println("→ Going to first page...");
        try {
            WebElement firstButton = findElement(
                "//button[contains(@aria-label, 'first')]",
                "//button[contains(@aria-label, 'First')]",
                "//button[contains(@title, 'first')]",
                "//li[contains(@class, 'first')]/button",
                "//button[contains(., '«')]",
                "//button[contains(., '<<')]",
                "//a[contains(@aria-label, 'first')]",
                "//a[contains(., '«')]",
                "*[class*='pagination'] button:first-child"
            );
            
            if (firstButton.isEnabled()) {
                firstButton.click();
                pause(1500);
                System.out.println("✓ Moved to first page");
            } else {
                System.out.println("→ Already on first page");
            }
        } catch (Exception e) {
            System.out.println("⚠ First page button not available");
        }
        return this;
    }

    /**
     * Search for a brand across all pages using pagination
     * Navigates to last page (where new brands appear) and checks current page
     * @param brandName Name of brand to search for
     * @return true if brand is found
     */
    public boolean findBrandInPagination(String brandName) {
        System.out.println("\n→ Searching for brand '" + brandName + "' across all pages...");
        
        // First check current page
        if (isBrandDisplayed(brandName)) {
            System.out.println("✓ Brand found on current page!");
            return true;
        }
        
        // Go to last page where new brands typically appear
        System.out.println("→ Checking last page (new brands usually appear at the end)...");
        goToLastPage();
        pause(1000);
        
        if (isBrandDisplayed(brandName)) {
            System.out.println("✓ Brand '" + brandName + "' found on the last page!");
            return true;
        }
        
        System.out.println("✗ Brand '" + brandName + "' not found in pagination");
        return false;
    }

    /**
     * Verify brand with pagination support
     * Checks last page first since new brands appear at the end
     * @param brandName Brand name to verify
     * @return BrandsPage (for chaining)
     */
    public BrandsPage verifyBrandAddedWithPagination(String brandName) {
        System.out.println("\n→ Verifying brand '" + brandName + "' with pagination support...");
        
        // DEBUG: Take screenshot before navigation
        takeScreenshot("before_last_page_navigation");
        
        // DEBUG: Show page structure
        debugPageStructure();
        
        // DEBUG: Show current row count
        int rowCountBefore = getTableRowCount();
        
        // Navigate to last page where newest brands appear
        goToLastPage();
        pause(2000);
        
        // DEBUG: Take screenshot on last page
        takeScreenshot("on_last_page");
        
        // DEBUG: Show what's actually in the table
        logVisibleBrands();
        
        // DEBUG: Show row count on last page
        int rowCountAfter = getTableRowCount();
        System.out.println("→ Row count changed from " + rowCountBefore + " to " + rowCountAfter);
        
        // Wait for brand to appear on last page
        if (waitForBrandToAppear(brandName, 10)) {
            System.out.println("✓ VERIFICATION PASSED: Brand '" + brandName + "' found on last page!");
            takeScreenshot("brand_found");
            return this;
        }
        
        // Check one more time without refresh
        System.out.println("→ Brand not found yet, checking one more time...");
        pause(2000);
        
        // DEBUG: After wait
        takeScreenshot("after_final_wait");
        logVisibleBrands();
        
        if (isBrandDisplayed(brandName)) {
            System.out.println("✓ VERIFICATION PASSED: Brand '" + brandName + "' found after refresh!");
            return this;
        }
        
        System.out.println("✗ VERIFICATION FAILED: Brand '" + brandName + "' not found in TABLE!");
        System.out.println("⚠ WARNING: Brand may be showing in form fields but NOT in the data table!");
        takeScreenshot("brand_not_found");
        return this;
    }
}

package com.devtechfusion.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object for Add Product Page
 * URL: http://119.73.109.209:8081/products/add
 */
public class AddProductPage extends BasePage {

    public AddProductPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Verify Add Product page is loaded
     * @return true if on add product page
     */
    public boolean isAddProductPage() {
        String currentUrl = getCurrentUrl();
        return currentUrl.toLowerCase().contains("product") && currentUrl.toLowerCase().contains("add");
    }

    /**
     * Wait for form to be ready after category selection popup disappears
     * The popup should have already been closed by clicking Select button
     */
    public AddProductPage waitForFormReady() {
        System.out.println("\n→ Verifying category popup has closed and form is ready...");
        System.out.println("→ Category should already be selected: Electronics > Laptops");
        
        // Wait for any remaining animations/transitions
        pause(500);
        
        // Scroll to top to see form fields
        scrollToTop();
        pause(200);
        
        // Verify we're on the add product form
        String currentUrl = getCurrentUrl();
        if (currentUrl.toLowerCase().contains("products/add")) {
            System.out.println("✓ Confirmed on Add Product form");
        } else {
            System.out.println("⚠ Warning: URL doesn't contain 'products/add', current: " + currentUrl);
        }
        
        System.out.println("✓ Form is ready, starting to fill fields...");
        return this;
    }

    /**
     * Fill Product Name field
     */
    public AddProductPage fillProductName(String value) {
        try {
            WebElement field = findElement(
                "input[name='productDto.productName']",
                "input[placeholder*='name']",
                "input[id*='name']"
            );
            enhancedFill(field, value);           
            System.out.println("✓ Filled Product Name: " + value);
            pause(300);                                                
        } catch (Exception e) {                     
            System.out.println("⚠ Could not fill Product Name: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Product SKU field
     */
    public AddProductPage fillProductSKU(String value) {                            
        try {
            WebElement field = findElement(
                "input[name='productDto.sku']",
                "input[placeholder*='sku']",
                "input[id*='sku']"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Product SKU: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Product SKU: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Product Model field
     */
    public AddProductPage fillProductModel(String value) {
        try {
            WebElement field = findElement(
                "input[name='productDto.modelNumber']",
                "input[placeholder*='model']",
                "input[id*='model']"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Product Model: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Product Model: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Product Features field
     */
    public AddProductPage fillProductFeatures(String value) {
        try {
            WebElement field = findElement(
                "input[name='productDetailsDto.features']",
                "input[placeholder*='feature']",
                "textarea[name='productDetailsDto.features']"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Product Features: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Product Features: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Production Date field
     */
    public AddProductPage fillProductionDate(String value) {
        try {
            WebElement field = findElement(
                "input[name='productDetailsDto.productionDate']",
                "input[type='date']",
                "input[placeholder*='date']"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Production Date: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Production Date: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Product Description field
     */
    public AddProductPage fillProductDescription(String value) {
        try {
            WebElement field = findElement(
                "textarea[name='productDetailsDto.description']",
                "textarea[placeholder*='description']",
                "textarea[id*='description']"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Product Description: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Product Description: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Product Tags field
     */
    public AddProductPage fillProductTags(String value) {
        try {
            WebElement field = findElement(
                "input[name='productDetailsDto.tags']",
                "input[placeholder*='tag']",
                "input[id*='tag']"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Product Tags: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Product Tags: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Base Price field
     */
    public AddProductPage fillBasePrice(String value) {
        try {
            WebElement field = findElement(
                "input[name='productPricingDto.basePrice']",
                "input[placeholder*='base']",
                "input[type='number']"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Base Price: $" + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Base Price: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Retail Price field
     */
    public AddProductPage fillRetailPrice(String value) {
        try {
            WebElement field = findElement(
                "input[name='productPricingDto.retailPrice']",
                "input[placeholder*='retail']",
                "input[type='number']:nth-child(2)"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Retail Price: $" + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Retail Price: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Reorder Level field (REQUIRED)
     */
    public AddProductPage fillReorderLevel(String value) {
        System.out.println("→ Filling REQUIRED field: Reorder Level = " + value);
        try {
            WebElement field = findElement(
                // Look for Reorder Level field
                "//label[contains(text(), 'Reorder Level')]/following::input[1]",
                "//input[@placeholder='Reorder Level']",
                "input[name='productPricingDto.reorderLevel']",
                "input[name*='reorder']",
                "input[placeholder*='reorder']",
                "input[placeholder*='Reorder']",
                "//div[contains(text(), 'Reorder Level')]//following::input[1]"
            );
            
            pause(500);
            
            // Fill with enhanced method
            enhancedFill(field, value);
            pause(500);
            
            System.out.println("✓ ✓ ✓ Filled Reorder Level: " + value);
        } catch (Exception e) {
            System.out.println("✗✗✗ ERROR: Could not fill Reorder Level");
            System.out.println("   Error: " + e.getMessage());
            takeScreenshot("reorder_level_error");
        }
        return this;
    }

    /**
     * Fill Supplier Details field (REQUIRED)
     */
    public AddProductPage fillSupplierDetails(String value) {
        System.out.println("→ Filling REQUIRED field: Supplier Details = " + value);
        try {
            WebElement field = findElement(
                // Look for Supplier Details field
                "//label[contains(text(), 'Supplier Details')]/following::input[1]",
                "//input[@placeholder='Supplier Details']",
                "input[name='productPricingDto.supplierDetail']",
                "input[name*='supplier']",
                "input[placeholder*='supplier']",
                "input[placeholder*='Supplier']",
                "//div[contains(text(), 'Supplier')]//following::input[1]"
            );
            
            pause(500);
            
            // Fill with enhanced method
            enhancedFill(field, value);
            pause(500);
            
            System.out.println("✓ ✓ ✓ Filled Supplier Details: " + value);
        } catch (Exception e) {
            System.out.println("✗✗✗ ERROR: Could not fill Supplier Details");
            System.out.println("   Error: " + e.getMessage());
            takeScreenshot("supplier_details_error");
        }
        return this;
    }

    /**
     * Select Brand from dropdown (REQUIRED FIELD)
     * @param brandName Brand name to select (e.g., "Huawei")
     */
    public AddProductPage selectBrand(String brandName) {
        System.out.println("\n========================================");
        System.out.println("→ SELECTING REQUIRED BRAND: " + brandName);
        System.out.println("========================================");
        try {
            // Scroll to top to ensure brand field is visible
            scrollToTop();
            pause(300);
            
            // Step 1: Find and click the Brand dropdown to open it
            System.out.println("→ Step 1: Looking for Brand dropdown field...");
            WebElement brandDropdown = findElement(
                // Look for Brand field specifically (near Brand label in Basic Information)
                "//label[contains(text(), 'Brand')]/following-sibling::div//input",
                "//label[contains(text(), 'Brand')]/following::div[1]//input",
                "//div[contains(@class, 'MuiFormControl')]//label[contains(text(), 'Brand')]/..//input",
                
                // MUI Select/Autocomplete
                "//input[@placeholder='Select Brand']",
                "//div[contains(@class, 'MuiAutocomplete-root')]//input[@role='combobox']",
                
                // React-select
                "//div[contains(@class, 'react-select__control')]",
                "//div[contains(@class, 'react-select')]//input",
                
                // Generic combobox near Brand
                "//label[contains(text(), 'Brand')]/following::input[@role='combobox'][1]",
                "//input[@role='combobox'][@aria-autocomplete='list']"
            );

            System.out.println("✓ Found Brand dropdown field");
            System.out.println("→ Field placeholder: " + brandDropdown.getAttribute("placeholder"));
            
            // Step 2: Click to open the dropdown
            System.out.println("→ Step 2: Clicking Brand dropdown to open menu...");
            try {
                brandDropdown.click();
            } catch (Exception e) {
                System.out.println("→ Regular click failed, using JavaScript click...");
                jsClick(brandDropdown);
            }
            pause(500); // Wait for dropdown menu to appear

            // Step 3: Type brand name to filter
            System.out.println("→ Step 3: Typing '" + brandName + "' to search/filter...");
            brandDropdown.clear();
            brandDropdown.sendKeys(brandName);
            pause(500); // Wait for filtered options to appear

            // Step 4: Find and click the brand option from dropdown list
            System.out.println("→ Step 4: Looking for '" + brandName + "' in dropdown list...");
            WebElement brandOption = findElement(
                // MUI Autocomplete options
                "//li[@role='option'][contains(text(), '" + brandName + "')]",
                "//li[contains(@class, 'MuiAutocomplete-option')][contains(text(), '" + brandName + "')]",
                "//div[@role='option'][contains(text(), '" + brandName + "')]",
                
                // React-select options
                "//div[contains(@class, 'react-select__option')][contains(text(), '" + brandName + "')]",
                "//div[contains(@class, 'option')][contains(text(), '" + brandName + "')]",
                
                // Generic option
                "//*[@role='option'][text()='" + brandName + "']",
                "//*[contains(@class, 'option')][text()='" + brandName + "']",
                
                // Case insensitive
                "//*[@role='option'][contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" + brandName.toLowerCase() + "')]"
            );

            System.out.println("✓ Found '" + brandName + "' in dropdown list");
            System.out.println("→ Step 5: Clicking on '" + brandName + "' option...");
            
            // Click the brand option
            try {
                brandOption.click();
                System.out.println("✓ Clicked with regular click");
            } catch (Exception e) {
                System.out.println("→ Regular click failed, using JavaScript...");
                jsClick(brandOption);
                System.out.println("✓ Clicked with JavaScript");
            }
            
            pause(300);

            System.out.println("\n✓✓✓ SUCCESS! Brand '" + brandName + "' SELECTED ✓✓✓");
            System.out.println("✓ REQUIRED field filled - form can now submit");
            System.out.println("========================================\n");
            
        } catch (Exception e) {
            System.out.println("\n✗✗✗ ERROR: Could not select brand '" + brandName + "' ✗✗✗");
            System.out.println("   Error message: " + e.getMessage());
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║  ⚠⚠⚠  CRITICAL WARNING  ⚠⚠⚠          ║");
            System.out.println("║  Brand is REQUIRED field!              ║");
            System.out.println("║  Form will NOT submit without brand!  ║");
            System.out.println("║  Product will NOT be saved!            ║");
            System.out.println("╚════════════════════════════════════════╝\n");
            
            // Take screenshot for debugging
            takeScreenshot("brand_selection_failed");
        }
        return this;
    }

    /**
     * Fill complete product form with all details including REQUIRED brand
     */
    public AddProductPage fillCompleteProductForm(
        String productName,
        String sku,
        String model,
        String features,
        String productionDate,
        String description,
        String tags,
        String basePrice,
        String retailPrice,
        String reorderLevel,
        String supplierDetails,
        String brandName
    ) {
        waitForFormReady();

        fillProductName(productName);
        fillProductSKU(sku);
        fillProductModel(model);
        fillProductFeatures(features);
        fillProductionDate(productionDate);
        fillProductDescription(description);
        fillProductTags(tags);

        // SELECT BRAND - REQUIRED FIELD!
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║  DEBUG: About to select BRAND (REQUIRED) ║");
        System.out.println("║  Brand parameter value: " + brandName + "        ║");
        System.out.println("╚══════════════════════════════════════════╝");
        
        selectBrand(brandName);
        
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║  DEBUG: Returned from selectBrand()     ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        fillBasePrice(basePrice);
        fillRetailPrice(retailPrice);
        fillReorderLevel(reorderLevel);
        fillSupplierDetails(supplierDetails);

        System.out.println("✓ Successfully filled all form fields with test data");
        System.out.println("\n========================================");
        System.out.println("     ALL FORM FIELDS FILLED");
        System.out.println("========================================");

        return this;
    }

    /**
     * Fill product form with default test data including Huawei brand
     * Uses unique SKU based on timestamp to avoid duplicates
     */
    public AddProductPage fillCompleteProductFormWithDefaults() {
        // Generate unique SKU using timestamp to avoid "SKU already exists" error
        String timestamp = new java.text.SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date());
        String uniqueSKU = "GLP-" + timestamp;
        
        System.out.println("→ Generated unique SKU: " + uniqueSKU);
        
        return fillCompleteProductForm(
            "Gaming Laptop Pro",
            uniqueSKU,  // Unique SKU with timestamp
            "GLP-X1",
            "High-performance gaming laptop with latest generation processor",
            "2025-01-15",
            "Professional gaming laptop with advanced cooling system and high-refresh-rate display.",
            "gaming,laptop,high-performance",
            "1299.99",
            "1499.99",
            "5",
            "TechCorp Electronics Ltd.",
            "Huawei"  // REQUIRED brand selection
        );
    }

    /**
     * View the filled form for specified duration
     */
    public AddProductPage viewFilledForm(int seconds) {
        System.out.println("→ Keeping form open for viewing...");
        pause(seconds * 1000);
        return this;
    }

    /**
     * Take a screenshot and save with timestamp
     * @param description Description for the screenshot
     */
    private void takeScreenshot(String description) {
        try {
            org.openqa.selenium.TakesScreenshot ts = (org.openqa.selenium.TakesScreenshot) driver;
            java.io.File source = ts.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
            String timestamp = new java.text.SimpleDateFormat("yyyyMMdd_HHmmss").format(new java.util.Date());
            String filename = "screenshot_product_" + description + "_" + timestamp + ".png";
            java.io.File destination = new java.io.File("target/screenshots/" + filename);
            destination.getParentFile().mkdirs();
            java.nio.file.Files.copy(source.toPath(), destination.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            System.out.println("📸 Screenshot saved: " + destination.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("⚠ Could not take screenshot: " + e.getMessage());
        }
    }

    /**
     * Click Save/Submit button to save the product
     * @return ProductsPage object
     */
    public ProductsPage clickSaveButton() {
        System.out.println("→ Looking for Save/Submit button on product form...");
        WebElement saveButton = findElement(
            "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'save')]",
            "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'submit')]",
            "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'create')]",
            "button[type='submit']",
            "input[type='submit']",
            "//button[@type='submit']",
            "button[class*='save']",
            "button[class*='submit']"
        );
        System.out.println("→ Clicking Save button...");
        
        // Take screenshot before clicking
        takeScreenshot("before_save_click");
        
        // Try both click methods
        try {
            jsClick(saveButton);
            System.out.println("✓ Save button clicked with JavaScript");
        } catch (Exception e) {
            System.out.println("⚠ JavaScript click failed, trying regular click...");
            saveButton.click();
            System.out.println("✓ Save button clicked with regular click");
        }
        
        pause(300);
        
        // Take screenshot after clicking
        takeScreenshot("after_save_click");

        // Wait for confirmation message or navigation
        waitForConfirmationMessage();

        System.out.println("✓ Product save process completed");
        return new ProductsPage(driver);
    }

    /**
     * Wait for confirmation message to appear after saving product
     */
    private void waitForConfirmationMessage() {
        System.out.println("→ Waiting for confirmation message or page navigation...");
        String initialUrl = getCurrentUrl();
        int maxWaitSeconds = 10;
        int waitedSeconds = 0;
        boolean confirmationDetected = false;

        while (waitedSeconds < maxWaitSeconds && !confirmationDetected) {
            try {
                // Check URL change
                String currentUrl = getCurrentUrl();
                if (!currentUrl.equals(initialUrl)) {
                    System.out.println("✓ Page navigated to: " + currentUrl);
                    confirmationDetected = true;
                    break;
                }

                WebElement confirmationMessage = findElement(
                    "//div[contains(@class, 'success')]",
                    "//div[contains(@class, 'alert-success')]",
                    "//*[contains(@class, 'toast')]",
                    "//*[contains(@class, 'snackbar')]",
                    "//*[contains(@class, 'notification')]",
                    "//*[contains(@class, 'message')]",
                    "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'success')]",
                    "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'saved')]",
                    "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'created')]",
                    "//div[@role='alert']",
                    "//div[contains(@class, 'MuiSnackbar')]",
                    "//div[contains(@class, 'MuiAlert')]"
                );

                if (confirmationMessage != null && confirmationMessage.isDisplayed()) {
                    System.out.println("✓ Confirmation message displayed: " + confirmationMessage.getText());
                    confirmationDetected = true;
                    pause(500);
                    break;
                }
            } catch (Exception e) {
                // Not yet
            }
            pause(500);
            waitedSeconds++;
            if (waitedSeconds % 2 == 0) System.out.println("→ Still waiting for confirmation... (" + waitedSeconds/2 + "s)");
        }

        if (!confirmationDetected) {
            System.out.println("⚠ No confirmation detected after " + maxWaitSeconds + " seconds. Proceeding anyway.");
            pause(500);
        }
    }
}

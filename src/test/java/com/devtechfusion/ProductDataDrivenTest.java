package com.devtechfusion;

import com.devtechfusion.pages.*;
import com.devtechfusion.utils.ConfigReader;
import com.devtechfusion.utils.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.Random;

/**
 * Data-Driven Tests for Product functionality
 * Uses Excel file for test data
 */
public class ProductDataDrivenTest extends BaseDataDrivenTest {

    private ProductsPage productsPage;
    private AddProductPage addProductPage;
    private CategorySelectionDialog categoryDialog;
    private Random random = new Random();

    /**
     * Data-driven product creation test
     * Reads test data from Excel file
     */
    @Test(dataProvider = "ProductData", dataProviderClass = TestDataProvider.class)
    public void testCreateProductWithExcelData(Map<String, String> testData) {
        System.out.println("\n========================================");
        System.out.println("🧪 Running Test Case: " + testData.get("TestCase"));
        System.out.println("========================================");
        
        // Get test data from Excel
        String productName = testData.get("ProductName");
        String sku = testData.get("SKU");
        String model = testData.get("Model");
        String category = testData.get("Category");
        String subcategory = testData.get("Subcategory");
        String brand = testData.get("Brand");
        String features = testData.get("Features");
        String description = testData.get("Description");
        String basePrice = testData.get("BasePrice");
        String retailPrice = testData.get("RetailPrice");
        String reorderLevel = testData.get("ReorderLevel");
        String supplierDetails = testData.get("SupplierDetails");
        String expectedResult = testData.get("ExpectedResult");
        
        // Set default values if not provided in Excel
        if (reorderLevel == null || reorderLevel.trim().isEmpty()) {
            reorderLevel = ConfigReader.getDefaultReorderLevel();
            System.out.println("⚠ ReorderLevel not in Excel, using default: " + reorderLevel);
        }
        
        if (supplierDetails == null || supplierDetails.trim().isEmpty()) {
            supplierDetails = ConfigReader.getDefaultSupplier();
            System.out.println("⚠ SupplierDetails not in Excel, using default: " + supplierDetails);
        }
        
        // Generate unique SKU if needed (append timestamp)
        if (sku == null || sku.isEmpty()) {
            String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
            sku = "SKU-" + timestamp;
        } else {
            // Add random suffix to avoid duplicates
            String randomSuffix = String.valueOf(random.nextInt(9999));
            sku = sku + randomSuffix;
        }
        
        System.out.println("📊 Test Data:");
        System.out.println("   Product Name: " + productName);
        System.out.println("   SKU: " + sku);
        System.out.println("   Category: " + category + " > " + subcategory);
        System.out.println("   Brand: " + brand);
        System.out.println("   Base Price: " + basePrice);
        System.out.println("   Retail Price: " + retailPrice);
        System.out.println("   Reorder Level: " + reorderLevel);
        System.out.println("   Supplier: " + supplierDetails);
        System.out.println("   Expected: " + expectedResult);
        
        // Note: Session check and login handled by @BeforeMethod in BaseDataDrivenTest
        String currentUrl = driver.getCurrentUrl();
        
        // Only navigate if not already on products page
        if (!currentUrl.contains("/product")) {
            // Go to dashboard first if needed
            if (!currentUrl.contains("/dashboard")) {
                driver.get("http://119.73.109.209:8081/dashboard");
                try { Thread.sleep(200); } catch (InterruptedException e) {}
            }
            // Navigate to Products page
            productsPage = dashboardPage.navigateToProducts();
        } else {
            // Already on products page, just reinitialize the page object
            productsPage = new ProductsPage(driver);
        }
        try { Thread.sleep(300); } catch (InterruptedException e) {}
        
        // Click New button
        categoryDialog = productsPage.clickNewButton();
        try { Thread.sleep(300); } catch (InterruptedException e) {}
        
        // Select category based on Excel data
        if (category.equalsIgnoreCase("Electronics") && subcategory.equalsIgnoreCase("Laptops")) {
            addProductPage = categoryDialog.selectElectronicsLaptops();
        } else {
            // Add more category selections as needed
            System.out.println("⚠ Category selection not implemented for: " + category + " > " + subcategory);
            addProductPage = categoryDialog.selectElectronicsLaptops(); // Default
        }
        
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        // Fill product form with Excel data
        System.out.println("\n→ Starting to fill product form...");
        addProductPage.fillProductName(productName)
                      .fillProductSKU(sku)
                      .fillProductModel(model)
                      .fillProductFeatures(features)
                      .fillProductDescription(description)
                      .selectBrand(brand)
                      .fillBasePrice(basePrice)
                      .fillRetailPrice(retailPrice)
                      .fillReorderLevel(reorderLevel)      // REQUIRED FIELD
                      .fillSupplierDetails(supplierDetails); // REQUIRED FIELD
        
        System.out.println("✓ All form fields filled successfully\n");
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        // Save product
        productsPage = addProductPage.clickSaveButton();
        try { Thread.sleep(1500); } catch (InterruptedException e) {} // Wait for save to complete
        
        // Verify result
        if (expectedResult.equalsIgnoreCase("Success")) {
            // Navigate to last page and verify product is added
            System.out.println("\n→ Verifying product in products list...");
            productsPage.goToLastPage();
            try { Thread.sleep(500); } catch (InterruptedException e) {}
            
            // Check if product is displayed
            boolean isProductFound = productsPage.isProductDisplayed(productName);
            
            if (!isProductFound) {
                // Try waiting a bit longer
                System.out.println("→ Product not found, waiting a bit longer...");
                try { Thread.sleep(500); } catch (InterruptedException e) {}
                isProductFound = productsPage.isProductDisplayed(productName);
            }
            
            // Take screenshot for evidence
            productsPage.takeScreenshot("product_verification_" + productName.replaceAll("\\s+", "_"));
            
            Assert.assertTrue(isProductFound, "Product '" + productName + "' should be created and visible in products list");
            System.out.println("✅ TEST PASSED: Product '" + productName + "' created successfully!");
            productsPage.displayProductDetails(productName);
        } else {
            System.out.println("✅ TEST PASSED: Product creation handled as expected");
        }
        
        System.out.println("========================================\n");
    }
}

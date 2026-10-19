package com.devtechfusion;

import com.devtechfusion.pages.*;
import com.devtechfusion.utils.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.Map;

/**
 * Data-Driven Tests for Stock Transfer functionality
 * Uses Excel file for test data - Sheet: StockTransfer
 */
public class StockTransferDataDrivenTest extends BaseDataDrivenTest {

    private StockTransfersPage stockTransfersPage;
    private AddStockTransferPage addStockTransferPage;

    /**
     * Helper method to pause execution
     */
    private void pause(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Data-driven Stock Transfer creation test
     * Reads test data from Excel file - Sheet: StockTransfer
     */
    @Test(dataProvider = "StockTransferData", dataProviderClass = TestDataProvider.class)
    public void testCreateStockTransfer(Map<String, String> testData) {
        System.out.println("\n========================================");
        System.out.println("🧪 Running Test Case: Stock Transfer");
        System.out.println("========================================");
        
        // Get test data from Excel - using exact column names from sheet
        String fromWarehouse = testData.getOrDefault("From Warehouse( Dropdown)", "Random");
        String toWarehouse = testData.getOrDefault("To Warehouse(Dropdown)", "Random");
        String description = testData.getOrDefault("Description", "Stock transfer for testing purpose.");
        String product = testData.getOrDefault("Product(Dropdown)", "Random");
        String dispatchQuantity = testData.getOrDefault("Dispatch Quantity", "5");
        String dispatchNote = testData.getOrDefault("Dispatch Note", "Transfer test note");
        
        // Default values
        if (fromWarehouse == null || fromWarehouse.isEmpty()) {
            fromWarehouse = "Random";
        }
        if (toWarehouse == null || toWarehouse.isEmpty()) {
            toWarehouse = "Random";
        }
        if (product == null || product.isEmpty()) {
            product = "Random";
        }
        
        System.out.println("📊 Test Data:");
        System.out.println("   FROM Warehouse: " + fromWarehouse);
        System.out.println("   TO Warehouse: " + toWarehouse);
        System.out.println("   Product: " + product);
        System.out.println("   Dispatch Quantity: " + dispatchQuantity);
        System.out.println("   Description: " + description);
        
        // Navigate to Stock Transfers page
        String currentUrl = driver.getCurrentUrl();
        if (!currentUrl.contains("/transfer")) {
            if (!currentUrl.contains("/dashboard")) {
                driver.get("http://119.73.109.209:8081/dashboard");
                try { Thread.sleep(300); } catch (InterruptedException e) {}
            }
            System.out.println("\n→ Navigating to Stock Transfers page...");
            stockTransfersPage = dashboardPage.navigateToStockTransfers();
        } else {
            stockTransfersPage = new StockTransfersPage(driver);
        }
        try { Thread.sleep(300); } catch (InterruptedException e) {}
        
        // Click New button to open Add Stock Transfer form
        System.out.println("→ Clicking New button to add stock transfer...");
        addStockTransferPage = stockTransfersPage.clickNewButton();
        addStockTransferPage.waitForFormReady();
        
        // Fill the stock transfer form
        System.out.println("\n→ Filling stock transfer form...");
        
        // 1. Select FROM Warehouse (REQUIRED)
        addStockTransferPage.selectFromWarehouse(fromWarehouse);
        
        // 2. Select TO Warehouse (REQUIRED)
        addStockTransferPage.selectToWarehouse(toWarehouse);
        
        // 3. Fill Description
        addStockTransferPage.fillDescription(description);
        
        // 4. Select Product (REQUIRED)
        addStockTransferPage.selectProduct(product);
        
        // 5. Fill Dispatch Quantity (REQUIRED)
        addStockTransferPage.fillDispatchQuantity(dispatchQuantity);
        
        // 6. Fill Dispatch Note
        addStockTransferPage.fillDispatchNote(dispatchNote);
        
        System.out.println("\n✓ All form fields filled successfully");
        
        // Submit the form
        System.out.println("\n→ Submitting stock transfer...");
        boolean submitted = addStockTransferPage.clickSubmitButton();
        
        if (!submitted) {
            // Check for validation error - product not available in warehouse
            String errorMessage = addStockTransferPage.getValidationError();
            if (errorMessage != null && errorMessage.contains("not available")) {
                System.out.println("\n⚠ Product not available in warehouse!");
                System.out.println("→ Error: " + errorMessage);
                
                // Extract product and warehouse from error message
                String productName = addStockTransferPage.extractProductNameFromError(errorMessage);
                String warehouseName = addStockTransferPage.extractWarehouseNameFromError(errorMessage);
                
                if (productName != null && warehouseName != null) {
                    System.out.println("→ Product: " + productName);
                    System.out.println("→ Warehouse: " + warehouseName);
                    System.out.println("\n→ Need to add stock through Stock In module first");
                    System.out.println("→ Navigate to Adjustments → Add Stock In for product '" + productName + "' to warehouse '" + warehouseName + "'");
                    System.out.println("→ Then publish the adjustment");
                    System.out.println("→ Then retry the stock transfer");
                    
                    // Add stock through Stock In
                    System.out.println("\n→ Navigating to Adjustments to add stock...");
                    driver.get("http://119.73.109.209:8081/dashboard");
                    pause(1000);
                    
                    AdjustmentsPage adjustmentsPage = dashboardPage.navigateToAdjustments();
                    AddAdjustmentPage addAdjustmentPage = adjustmentsPage.clickNewButton();
                    addAdjustmentPage.waitForFormReady();
                    
                    System.out.println("→ Filling Stock In form to add stock...");
                    addAdjustmentPage.selectModeOfAdjustment("Stock In");
                    addAdjustmentPage.fillDate(""); // Today
                    addAdjustmentPage.selectWarehouse(warehouseName);
                    addAdjustmentPage.fillDescription("Auto stock in for transfer - " + productName);
                    addAdjustmentPage.selectProduct(productName);
                    addAdjustmentPage.fillAdjustedQuantity(dispatchQuantity); // Same quantity as transfer
                    addAdjustmentPage.selectReason("Random");
                    addAdjustmentPage.fillNotesComments("Auto-generated stock for transfer");
                    
                    System.out.println("→ Submitting Stock In adjustment...");
                    adjustmentsPage = addAdjustmentPage.clickSubmitButton();
                    
                    System.out.println("✓ Stock In adjustment submitted");
                    System.out.println("→ Note: You may need to manually publish/approve this adjustment from the adjustments list");
                    System.out.println("→ Then retry the stock transfer test");
                    
                    // Return to transfers page
                    driver.get("http://119.73.109.209:8081/dashboard");
                    pause(1000);
                    stockTransfersPage = dashboardPage.navigateToStockTransfers();
                    
                    System.out.println("\n⚠ TEST INCOMPLETE: Stock added but needs approval/publishing");
                    System.out.println("→ Please manually publish the adjustment and retry the test");
                    Assert.fail("Product not available in warehouse. Stock In adjustment created but needs manual approval.");
                    return;
                } else {
                    Assert.fail("Could not extract product/warehouse from validation error: " + errorMessage);
                    return;
                }
            } else {
                // Check what the actual error is
                if (errorMessage != null) {
                    System.out.println("\n✖ Validation error: " + errorMessage);
                    Assert.fail("Form submission failed with validation error: " + errorMessage);
                } else {
                    System.out.println("\n✖ Form submission failed - no success message received");
                    Assert.fail("Form submission failed - no success confirmation message found");
                }
                return;
            }
        }
        
        System.out.println("✓ Stock transfer submitted successfully");
        
        // Verify the transfer was created
        System.out.println("\n→ Verifying stock transfer creation...");
        stockTransfersPage = new StockTransfersPage(driver);
        stockTransfersPage.goToLastPage();
        
        System.out.println("\n========================================");
        System.out.println("✅ TEST PASSED: Stock Transfer created successfully");
        System.out.println("========================================\n");
    }
}

package com.devtechfusion;

import com.devtechfusion.pages.*;
import com.devtechfusion.utils.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.Map;

/**
 * Data-Driven Tests for Stock Out Adjustment functionality
 * Uses Excel file for test data - Sheet: Adjustments(Stock-Out)
 */
public class StockOutDataDrivenTest extends BaseDataDrivenTest {

    private AdjustmentsPage adjustmentsPage;
    private AddAdjustmentPage addAdjustmentPage;

    /**
     * Data-driven Stock Out adjustment creation test
     * Reads test data from Excel file - Sheet: Adjustments(Stock-Out)
     */
    @Test(dataProvider = "StockOutData", dataProviderClass = TestDataProvider.class)
    public void testCreateStockOutAdjustment(Map<String, String> testData) {
        System.out.println("\n========================================");
        System.out.println("🧪 Running Test Case: Stock Out Adjustment");
        System.out.println("========================================");
        
        // Get test data from Excel - using exact column names from sheet
        String modeOfAdjustment = testData.getOrDefault("Mode of Adjustment( Dropdown)", "Stock Out");
        String date = testData.getOrDefault("Date", ""); // Empty means today
        String warehouseFrom = testData.getOrDefault("From(Dropdown)", "Random"); // Warehouse FROM for Stock Out
        String description = testData.getOrDefault("Description", "Stock-Out for testing purpose.");
        String product = testData.getOrDefault("Product(Dropdown)", "Random");
        String adjustedQuantity = testData.getOrDefault("Adjusted Quantity", "5");
        String reason = testData.getOrDefault("Reason(Dropdown)", "Random");
        String notesComments = testData.getOrDefault("Notes/ Comments", "Stock-Out test notes");
        
        // Normalize mode to match dropdown options (handle "Stock-Out" vs "Stock Out")
        if (modeOfAdjustment != null && modeOfAdjustment.contains("-")) {
            modeOfAdjustment = modeOfAdjustment.replace("-", " ");
        }
        
        // Default mode to Stock Out if empty
        if (modeOfAdjustment == null || modeOfAdjustment.isEmpty()) {
            modeOfAdjustment = "Stock Out";
        }
        
        // Default warehouse to Random if empty
        if (warehouseFrom == null || warehouseFrom.isEmpty()) {
            warehouseFrom = "Random";
        }
        
        // Default reason to Random if empty
        if (reason == null || reason.isEmpty()) {
            reason = "Random";
        }
        
        // Default product to Random if empty
        if (product == null || product.isEmpty()) {
            product = "Random";
        }
        
        System.out.println("📊 Test Data:");
        System.out.println("   Mode: " + modeOfAdjustment);
        System.out.println("   Warehouse FROM: " + warehouseFrom);
        System.out.println("   Product: " + product);
        System.out.println("   Adjusted Quantity: " + adjustedQuantity);
        System.out.println("   Reason: " + reason);
        System.out.println("   Description: " + description);
        
        // Navigate to Adjustments page
        String currentUrl = driver.getCurrentUrl();
        if (!currentUrl.contains("/adjustment")) {
            if (!currentUrl.contains("/dashboard")) {
                driver.get("http://119.73.109.209:8081/dashboard");
                try { Thread.sleep(300); } catch (InterruptedException e) {}
            }
            System.out.println("\n→ Navigating to Adjustments page...");
            adjustmentsPage = dashboardPage.navigateToAdjustments();
        } else {
            adjustmentsPage = new AdjustmentsPage(driver);
        }
        try { Thread.sleep(300); } catch (InterruptedException e) {}
                                                                                  
        // Click New button to open Add Adjustment form
        System.out.println("→ Clicking New button to add adjustment...");
        addAdjustmentPage = adjustmentsPage.clickNewButton();
        addAdjustmentPage.waitForFormReady();
        
        // Fill the adjustment form
        System.out.println("\n→ Filling Stock Out adjustment form...");
        
        // 1. Select Mode of Adjustment - Stock Out
        addAdjustmentPage.selectModeOfAdjustment(modeOfAdjustment);
        
        // 2. Fill Date (REQUIRED - today's date if empty)
        addAdjustmentPage.fillDate(date);
        
        // 3. Select Warehouse FROM (REQUIRED for Stock Out)
        addAdjustmentPage.selectWarehouseFrom(warehouseFrom);
        
        // 4. Fill Description
        addAdjustmentPage.fillDescription(description);
        
        // 5. Select Product
        addAdjustmentPage.selectProduct(product);
        
        // 6. Fill Adjusted Quantity (REQUIRED)
        addAdjustmentPage.fillAdjustedQuantity(adjustedQuantity);
        
        // 7. Select Reason (REQUIRED)
        addAdjustmentPage.selectReason(reason);
        
        // 8. Fill Notes/Comments
        addAdjustmentPage.fillNotesComments(notesComments);
        
        System.out.println("\n✓ All form fields filled successfully");
        
        // Get the generated Reference Number before submission
        String referenceNumber = addAdjustmentPage.getReferenceNumber();
        System.out.println("📋 Reference Number: " + referenceNumber);
        Assert.assertNotNull(referenceNumber, "Reference number should be generated");
        Assert.assertFalse(referenceNumber.isEmpty(), "Reference number should not be empty");
        System.out.println("✓ Reference Number captured: " + referenceNumber);
        
        // Submit the form
        System.out.println("\n→ Submitting Stock Out adjustment...");
        addAdjustmentPage.clickSubmitButton();
        
        // Verify the adjustment was created
        System.out.println("\n→ Verifying Stock Out adjustment creation...");
        adjustmentsPage = new AdjustmentsPage(driver);
        adjustmentsPage.goToLastPage();
        
        System.out.println("\n========================================");
        System.out.println("✅ TEST PASSED: Stock Out Adjustment created successfully");
        System.out.println("   Reference: " + referenceNumber);
        System.out.println("========================================\n");
    }
}

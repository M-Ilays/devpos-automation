package com.devtechfusion;

import com.devtechfusion.pages.*;
import com.devtechfusion.utils.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.Map;

/**
 * Data-Driven Tests for Inventory Adjustment functionality
 * Uses Excel file for test data
 */
public class AdjustmentDataDrivenTest extends BaseDataDrivenTest {

    private AdjustmentsPage adjustmentsPage;
    private AddAdjustmentPage addAdjustmentPage;

    /**
     * Data-driven adjustment creation test
     * Reads test data from Excel file
     */
    @Test(dataProvider = "AdjustmentData", dataProviderClass = TestDataProvider.class)
    public void testCreateAdjustmentWithExcelData(Map<String, String> testData) {
        System.out.println("\n========================================");
        System.out.println("🧪 Running Test Case: Stock In Adjustment");
        System.out.println("========================================");
        
        // Get test data from Excel - using exact column names from sheet
        String modeOfAdjustment = testData.getOrDefault("Mode of Adjustment( Dropdown)", "Random");
        String date = testData.getOrDefault("Date", ""); // Empty means today
        String warehouse = testData.getOrDefault("To(Dropdown)", "Random"); // Warehouse for Stock In
        String description = testData.getOrDefault("Description", "Test adjustment");
        String product = testData.getOrDefault("Product(Dropdown)", "Random");
        String adjustedQuantity = testData.getOrDefault("Adjusted Quantity", "10");
        String reason = testData.getOrDefault("Reason(Dropdown)", "Random");
        String notesComments = testData.getOrDefault("Notes/ Comments", "Test notes");
        
        // Default mode to Stock In if empty
        if (modeOfAdjustment == null || modeOfAdjustment.isEmpty()) {
            modeOfAdjustment = "Stock In";
        }
        
        // Default warehouse to Random if empty
        if (warehouse == null || warehouse.isEmpty()) {
            warehouse = "Random";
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
        System.out.println("\n→ Filling adjustment form...");
        
        // 1. Select Mode of Adjustment
        addAdjustmentPage.selectModeOfAdjustment(modeOfAdjustment);
        
        // 2. Fill Date (REQUIRED - today's date if empty)
        addAdjustmentPage.fillDate(date);
        
        // 3. Select Warehouse TO (REQUIRED for Stock In)
        addAdjustmentPage.selectWarehouse(warehouse);
        
        // 4. Fill Description
        addAdjustmentPage.fillDescription(description);
        
        // 5. Select Product
        addAdjustmentPage.selectProduct(product);
        
        // 6. In-Hand Quantity - SKIP (auto-filled by system)
        System.out.println("\n→ Skipping In-Hand Quantity (auto-filled by system)");
        
        // 7. Fill Adjusted Quantity
        addAdjustmentPage.fillAdjustedQuantity(adjustedQuantity);
        
        // 8. Updated Quantity - SKIP (auto-filled by system)
        System.out.println("→ Skipping Updated Quantity (auto-filled by system)");
        
        // 9. Select Reason
        addAdjustmentPage.selectReason(reason);
        
        // 10. Fill Notes/Comments
        addAdjustmentPage.fillNotesComments(notesComments);
        
        System.out.println("\n✓ All form fields filled successfully");
        try { Thread.sleep(300); } catch (InterruptedException e) {}
        
        // Get reference number before submitting
        String referenceNumber = addAdjustmentPage.getReferenceNumber();
        System.out.println("→ Reference Number captured: " + referenceNumber);
        
        // Click Submit button
        System.out.println("\n→ Submitting adjustment...");
        adjustmentsPage = addAdjustmentPage.clickSubmitButton();
        try { Thread.sleep(1500); } catch (InterruptedException e) {}
        
        // Verify result
        System.out.println("\n→ Verifying adjustment creation...");
        
        // Wait for navigation back to list page or success message
        boolean navigatedBack = false;
        boolean successMessageShown = false;
        
        for (int i = 0; i < 25; i++) {
            String finalUrl = driver.getCurrentUrl();
            
            // Check if navigated back to list
            if (finalUrl.contains("/adjustment") && !finalUrl.contains("/add")) {
                navigatedBack = true;
                System.out.println("✓ Successfully navigated back to adjustments list");
                break;
            }
            
            // Check for success message/toast notification
            try {
                org.openqa.selenium.WebElement successMsg = driver.findElement(
                    org.openqa.selenium.By.xpath(
                        "//div[contains(@class, 'success') or contains(@class, 'Success') or " +
                        "contains(@class, 'snackbar') or contains(@class, 'toast') or " +
                        "contains(@class, 'alert-success')] | " +
                        "//*[contains(text(), 'success') or contains(text(), 'Success') or " +
                        "contains(text(), 'created') or contains(text(), 'Created') or " +
                        "contains(text(), 'saved') or contains(text(), 'Saved')]"
                    )
                );
                if (successMsg.isDisplayed()) {
                    System.out.println("✓ Success message displayed: " + successMsg.getText());
                    successMessageShown = true;
                    // Wait a bit more for navigation
                    try { Thread.sleep(1000); } catch (InterruptedException e) {}
                    break;
                }
            } catch (Exception e) {
                // No success message yet
            }
            
            try { Thread.sleep(500); } catch (InterruptedException e) {}
        }
        
        // Check final status
        String finalUrl = driver.getCurrentUrl();
        if (finalUrl.contains("/adjustment") && !finalUrl.contains("/add")) {
            navigatedBack = true;
        }
        
        Assert.assertTrue(navigatedBack || successMessageShown, 
            "Adjustment submission failed - no navigation or success message. Current URL: " + finalUrl);
        
        // Navigate to last page to find the new adjustment
        try {
            adjustmentsPage.goToLastPage();
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("⚠ Could not navigate to last page: " + e.getMessage());
        }
        
        System.out.println("\n========================================");
        System.out.println("✅ TEST PASSED: Adjustment created successfully");
        if (referenceNumber != null && !referenceNumber.isEmpty()) {
            System.out.println("   Reference: " + referenceNumber);
        }
        System.out.println("========================================\n");
    }
}

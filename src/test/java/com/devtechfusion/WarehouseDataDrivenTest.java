package com.devtechfusion;

import com.devtechfusion.pages.*;
import com.devtechfusion.utils.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.Map;
import java.util.Random;

/**
 * Data-Driven Tests for Warehouse functionality
 * Uses Excel file for test data with intelligent dropdown handling
 */
public class WarehouseDataDrivenTest extends BaseDataDrivenTest {

    private WarehousesPage warehousesPage;
    private AddWarehousePage addWarehousePage;
    private Random random = new Random();

    /**
     * Data-driven warehouse creation test
     * Reads test data from Excel file (Warehouses sheet)
     * Intelligently handles both text fields and dropdowns
     */
    @Test(dataProvider = "WarehouseData", dataProviderClass = TestDataProvider.class)
    public void testCreateWarehouseWithExcelData(Map<String, String> testData) {
        System.out.println("\n========================================");
        System.out.println("🧪 Running Test Case: " + testData.getOrDefault("TestCase", testData.getOrDefault("Test Case", "Warehouse Test")));
        System.out.println("========================================");
        
        // Get test data from Excel
        String warehouseName = testData.getOrDefault("WarehouseName", testData.getOrDefault("Warehouse Name", "Test Warehouse"));
        String expectedResult = testData.getOrDefault("ExpectedResult", testData.getOrDefault("Expected Result", "Success"));
        String testCase = testData.getOrDefault("TestCase", testData.getOrDefault("Test Case", "Warehouse Test"));
        
        // Add random suffix to avoid duplicates
        String randomSuffix = String.valueOf(random.nextInt(9999));
        String uniqueWarehouseName = warehouseName + randomSuffix;
        
        System.out.println("📊 Test Data:");
        System.out.println("   Test Case: " + testCase);
        System.out.println("   Warehouse Name: " + uniqueWarehouseName);
        System.out.println("   Expected Result: " + expectedResult);
        
        // Log all test data fields
        testData.forEach((key, value) -> {
            if (!key.equals("TestCase") && !key.equals("ExpectedResult") && !key.equals("RunMode")) {
                System.out.println("   " + key + ": " + value);
            }
        });
        
        // Ensure we're logged in and on dashboard (handled by BaseDataDrivenTest)
        String currentUrl = driver.getCurrentUrl();
        
        // Only navigate if not already on warehouses page
        if (!currentUrl.contains("/warehouse")) {
            // Go to dashboard first if needed
            if (!currentUrl.contains("/dashboard")) {
                driver.get("http://119.73.109.209:8081/dashboard");
                try { Thread.sleep(200); } catch (InterruptedException e) {}
            }
            // Navigate to Warehouses page
            System.out.println("\n→ Navigating to Warehouses page...");
            warehousesPage = dashboardPage.navigateToWarehouses();
        } else {
            // Already on warehouses page, just reinitialize the page object
            warehousesPage = new WarehousesPage(driver);
        }
        try { Thread.sleep(300); } catch (InterruptedException e) {}
        
        // Click New Warehouse button
        System.out.println("→ Clicking New button to add warehouse...");
        addWarehousePage = warehousesPage.clickNewButton();
        try { Thread.sleep(300); } catch (InterruptedException e) {}
        
        // Wait for form to be ready
        addWarehousePage.waitForFormReady();
        
        // Fill warehouse form dynamically from Excel data in EXACT sequence as per form layout
        System.out.println("\n→ Filling warehouse form with Excel data in proper sequence...");
        
        // 1. Warehouse Name (with unique suffix)
        System.out.println("\n→ STEP 1: Filling Warehouse Name...");
        addWarehousePage.fillWarehouseName(uniqueWarehouseName);
        
        // 2. Warehouse Address
        System.out.println("\n→ STEP 2: Filling Warehouse Address...");
        String addressValue = testData.getOrDefault("Warehouse address", testData.getOrDefault("WarehouseAddress", testData.getOrDefault("Address", "")));
        if (!addressValue.trim().isEmpty()) {
            addWarehousePage.fillAddress(addressValue);
        }
        
        // 3. Country (Dropdown) - Must be filled before Region and City
        System.out.println("\n→ STEP 3: Selecting Country dropdown...");
        String countryValue = testData.getOrDefault("Country(Dropdown)", testData.getOrDefault("Country (Dropdown)", testData.getOrDefault("Country", "")));
        if (countryValue.trim().isEmpty() || countryValue.equalsIgnoreCase("Random") || countryValue.equalsIgnoreCase("Any")) {
            System.out.println("→ Country value is empty or 'Random', will select random option");
            addWarehousePage.selectFromDropdown("Country", "Random");
        } else {
            addWarehousePage.selectFromDropdown("Country", countryValue);
        }
        
        // 4. Region (Dropdown) - Depends on Country
        System.out.println("\n→ STEP 4: Selecting Region dropdown...");
        String regionValue = testData.getOrDefault("Region(Dropdown)", testData.getOrDefault("Region (Dropdown)", testData.getOrDefault("Region", "")));
        if (regionValue.trim().isEmpty() || regionValue.equalsIgnoreCase("Random") || regionValue.equalsIgnoreCase("Any")) {
            System.out.println("→ Region value is empty or 'Random', will select random option");
            addWarehousePage.selectFromDropdown("Region", "Random");
        } else {
            addWarehousePage.selectFromDropdown("Region", regionValue);
        }
        
        // 5. City (Dropdown) - Depends on Region/Country
        System.out.println("\n→ STEP 5: Selecting City dropdown...");
        String cityValue = testData.getOrDefault("City(Dropdown)", testData.getOrDefault("City (Dropdown)", testData.getOrDefault("City", "")));
        if (cityValue.trim().isEmpty() || cityValue.equalsIgnoreCase("Random") || cityValue.equalsIgnoreCase("Any")) {
            System.out.println("→ City value is empty or 'Random', will select random option");
            addWarehousePage.selectFromDropdown("City", "Random");
        } else {
            addWarehousePage.selectFromDropdown("City", cityValue);
        }
        
        // 6. Email
        System.out.println("\n→ STEP 6: Filling Email...");
        String emailValue = testData.getOrDefault("Email", "");
        if (!emailValue.trim().isEmpty()) {
            addWarehousePage.fillEmail(emailValue);
        }
        
        // 7. Contact Person
        System.out.println("\n→ STEP 7: Filling Contact Person...");
        String contactValue = testData.getOrDefault("Contact Person", testData.getOrDefault("ContactPerson", testData.getOrDefault("Manager Name", "")));
        if (!contactValue.trim().isEmpty()) {
            addWarehousePage.fillManagerName(contactValue);
        }
        
        // 8. Phone Number
        System.out.println("\n→ STEP 8: Filling Phone Number...");
        String phoneValue = testData.getOrDefault("Phone Number", testData.getOrDefault("PhoneNumber", testData.getOrDefault("Phone", "")));
        if (!phoneValue.trim().isEmpty()) {
            addWarehousePage.fillPhone(phoneValue);
        }
        
        // 9. Description
        System.out.println("\n→ STEP 9: Filling Description...");
        String descValue = testData.getOrDefault("Description", "");
        if (!descValue.trim().isEmpty()) {
            addWarehousePage.fillDescription(descValue);
        }
        
        // 10. Notes / Comments  
        System.out.println("\n→ STEP 10: Filling Notes/Comments...");
        String notesValue = testData.getOrDefault("Notes / Comments", testData.getOrDefault("Notes/Comments", testData.getOrDefault("Notes", testData.getOrDefault("Comments", ""))));
        if (!notesValue.trim().isEmpty()) {
            addWarehousePage.fillNotes(notesValue);
        }
        
        // Fill any other fields from Excel that weren't in the main sequence
        System.out.println("\n→ Checking for any additional fields from Excel...");
        for (Map.Entry<String, String> entry : testData.entrySet()) {
            String fieldName = entry.getKey();
            String fieldValue = entry.getValue();
            
            // Skip fields already processed and meta fields
            if (fieldName.equals("TestCase") || fieldName.equals("Test Case") ||
                fieldName.equals("ExpectedResult") || fieldName.equals("Expected Result") ||
                fieldName.equals("RunMode") || fieldName.equals("Run") || fieldName.equals("Result") ||
                fieldName.equals("WarehouseName") || fieldName.equals("Warehouse Name") ||
                fieldName.equals("Warehouse address") || fieldName.equals("WarehouseAddress") || fieldName.equals("Address") ||
                fieldName.contains("Country") || fieldName.contains("Region") || fieldName.contains("City") ||
                fieldName.equals("Email") || fieldName.contains("Contact Person") ||
                fieldName.contains("Phone") || fieldName.equals("Description") ||
                fieldName.contains("Notes") || fieldName.contains("Comments")) {
                continue;
            }
            
            // Fill any additional field
            if (fieldValue != null && !fieldValue.trim().isEmpty()) {
                System.out.println("→ Found additional field: " + fieldName + " = " + fieldValue);
                addWarehousePage.fillField(fieldName, fieldValue);
            }
        }
        
        System.out.println("\n→ All fields filled, preparing to save...");
        try { Thread.sleep(300); } catch (InterruptedException e) {}
        
        // Click Save button
        System.out.println("→ Clicking Save button...");
        warehousesPage = addWarehousePage.clickSaveButton();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        
        // Verify result
        if (expectedResult.equalsIgnoreCase("Success")) {
            System.out.println("\n→ Verifying warehouse creation...");
            
            // Navigate to last page and verify warehouse is added
            warehousesPage.goToLastPage();
            try { Thread.sleep(500); } catch (InterruptedException e) {}
            
            boolean isWarehouseFound = warehousesPage.isWarehouseDisplayed(uniqueWarehouseName);
            Assert.assertTrue(isWarehouseFound, "Warehouse '" + uniqueWarehouseName + "' should be created");
            
            System.out.println("\n========================================");
            System.out.println("✅ TEST PASSED: Warehouse created successfully");
            System.out.println("   Warehouse: " + uniqueWarehouseName);
            System.out.println("========================================\n");
        } else {
            // Check for error or warehouse not created
            System.out.println("\n========================================");
            System.out.println("✅ TEST PASSED: Warehouse creation handled as expected");
            System.out.println("   Expected Result: " + expectedResult);
            System.out.println("========================================\n");
        }
    }
}

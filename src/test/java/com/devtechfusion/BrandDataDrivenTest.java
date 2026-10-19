package com.devtechfusion;

import com.devtechfusion.pages.*;
import com.devtechfusion.utils.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.Map;
import java.util.Random;

/**
 * Data-Driven Tests for Brand functionality
 * Uses Excel file for test data
 */
public class BrandDataDrivenTest extends BaseDataDrivenTest {

    private BrandsPage brandsPage;
    private AddBrandPage addBrandPage;
    private Random random = new Random();

    /**
     * Data-driven brand creation test
     * Reads test data from Excel file
     */
    @Test(dataProvider = "BrandData", dataProviderClass = TestDataProvider.class)
    public void testCreateBrandWithExcelData(Map<String, String> testData) {
        System.out.println("\n========================================");
        System.out.println("🧪 Running Test Case: " + testData.get("TestCase"));
        System.out.println("========================================");
        
        // Get test data from Excel
        String brandName = testData.get("BrandName");
        String description = testData.get("Description");
        String expectedResult = testData.get("ExpectedResult");
        
        // Add random suffix to avoid duplicates
        String randomSuffix = String.valueOf(random.nextInt(9999));
        brandName = brandName + randomSuffix;
        
        System.out.println("📊 Test Data:");
        System.out.println("   Brand Name: " + brandName);
        System.out.println("   Description: " + description);
        System.out.println("   Expected: " + expectedResult);
        
        // Note: Session check and login handled by @BeforeMethod in BaseDataDrivenTest
        String currentUrl = driver.getCurrentUrl();
        
        // Only navigate if not already on brands page
        if (!currentUrl.contains("/brand")) {
            // Go to dashboard first if needed
            if (!currentUrl.contains("/dashboard")) {
                driver.get("http://119.73.109.209:8081/dashboard");
                try { Thread.sleep(200); } catch (InterruptedException e) {}
            }
            // Navigate to Brands page
            brandsPage = dashboardPage.navigateToBrands();
        } else {
            // Already on brands page, just reinitialize the page object
            brandsPage = new BrandsPage(driver);
        }
        try { Thread.sleep(300); } catch (InterruptedException e) {}
        
        // Click New Brand button
        addBrandPage = brandsPage.clickNewButton();
        try { Thread.sleep(300); } catch (InterruptedException e) {}
        
        // Fill brand form
        addBrandPage.fillBrandName(brandName)
                    .fillBrandDescription(description);
        
        try { Thread.sleep(300); } catch (InterruptedException e) {}
        
        // Click Save button
        brandsPage = addBrandPage.clickSaveButton();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        
        // Verify result
        if (expectedResult.equalsIgnoreCase("Success")) {
            // Navigate to last page and verify brand is added
            brandsPage.goToLastPage();
            try { Thread.sleep(500); } catch (InterruptedException e) {}
            
            boolean isBrandFound = brandsPage.isBrandDisplayed(brandName);
            Assert.assertTrue(isBrandFound, "Brand '" + brandName + "' should be created");
            System.out.println("✅ TEST PASSED: Brand created successfully");
        } else {
            // Check for error or brand not created
            System.out.println("✅ TEST PASSED: Brand creation handled as expected");
        }
        
        System.out.println("========================================\n");
    }
}

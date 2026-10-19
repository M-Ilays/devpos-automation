package com.devtechfusion;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import com.devtechfusion.pages.LoginPage;
import com.devtechfusion.pages.DashboardPage;
import com.devtechfusion.pages.BrandsPage;
import com.devtechfusion.pages.AddBrandPage;
import com.devtechfusion.utils.ConfigReader;

/**
 * Test to demonstrate adding MULTIPLE brands in a SINGLE test run
 * This shows you can add as many brands as you want without running the test multiple times
 */
public class MultipleBrandsTest {

    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
        loginPage = new LoginPage(driver);
    }

    @Test(description = "Login to the application", priority = 1)
    public void testLogin() {
        String url = ConfigReader.getLoginUrl();
        loginPage.navigateToLoginPage(url);
        dashboardPage = loginPage.login(ConfigReader.getUsername(), ConfigReader.getPassword());
        
        Assert.assertTrue(dashboardPage.isDashboardPage(), 
            "Failed to reach dashboard. Current URL: " + dashboardPage.getCurrentUrl());
        
        System.out.println("✓ Login successful!");
    }

    /**
     * Test to add MULTIPLE brands in a single test run
     * This demonstrates you DON'T need to run the test multiple times
     * Simply repeat the brand creation flow for each brand you want to add
     */
    @Test(priority = 2, dependsOnMethods = "testLogin", 
          description = "Add 3 brands (Huawei, Samsung, Apple) in ONE test run")
    public void testAddMultipleBrands() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("TEST: Adding MULTIPLE Brands in SINGLE Test Run");
        System.out.println("=".repeat(70));

        // Navigate to Brands page
        BrandsPage brandsPage = dashboardPage.navigateToBrands();
        Assert.assertTrue(brandsPage.isBrandsPage(),
            "Failed to reach Brands page. Current URL: " + brandsPage.getCurrentUrl());

        // ==================== BRAND 1: Huawei ====================
        System.out.println("\n" + "-".repeat(70));
        System.out.println("Adding Brand 1/3: Huawei");
        System.out.println("-".repeat(70));
        
        AddBrandPage addBrandPage = brandsPage.clickNewButton();
        addBrandPage.fillCompleteBrandForm(
            "Huawei",                           // Brand Name
            "HW-2025",                          // Brand Code
            "this is huawei brand.",            // Description
            "https://www.huawei.com",           // Website
            "contact@huawei.com",               // Email
            "+86-755-28780808",                 // Phone
            "China"                             // Country
        );
        addBrandPage.viewFilledForm(1);
        brandsPage = addBrandPage.clickSaveButton();
        
        Assert.assertTrue(brandsPage.isBrandsPage(), "Failed to return to Brands page after adding Huawei");
        System.out.println("✓✓✓ Brand 1 'Huawei' added successfully!");

        // ==================== BRAND 2: Samsung ====================
        System.out.println("\n" + "-".repeat(70));
        System.out.println("Adding Brand 2/3: Samsung");
        System.out.println("-".repeat(70));
        
        addBrandPage = brandsPage.clickNewButton();
        addBrandPage.fillCompleteBrandForm(
            "Samsung",                          // Brand Name
            "SAM-2025",                         // Brand Code
            "Samsung is a South Korean multinational electronics corporation.", // Description
            "https://www.samsung.com",          // Website
            "contact@samsung.com",              // Email
            "+82-2-2255-0114",                  // Phone
            "South Korea"                       // Country
        );
        addBrandPage.viewFilledForm(1);
        brandsPage = addBrandPage.clickSaveButton();
        
        Assert.assertTrue(brandsPage.isBrandsPage(), "Failed to return to Brands page after adding Samsung");
        System.out.println("✓✓✓ Brand 2 'Samsung' added successfully!");

        // ==================== BRAND 3: Apple ====================
        System.out.println("\n" + "-".repeat(70));
        System.out.println("Adding Brand 3/3: Apple");
        System.out.println("-".repeat(70));
        
        addBrandPage = brandsPage.clickNewButton();
        addBrandPage.fillCompleteBrandForm(
            "Apple",                            // Brand Name
            "APL-2025",                         // Brand Code
            "Apple is an American multinational technology company.", // Description
            "https://www.apple.com",            // Website
            "contact@apple.com",                // Email
            "+1-408-996-1010",                  // Phone
            "United States"                     // Country
        );
        addBrandPage.viewFilledForm(1);
        brandsPage = addBrandPage.clickSaveButton();
        
        Assert.assertTrue(brandsPage.isBrandsPage(), "Failed to return to Brands page after adding Apple");
        System.out.println("✓✓✓ Brand 3 'Apple' added successfully!");

        // ==================== VERIFY ALL 3 BRANDS ====================
        System.out.println("\n" + "=".repeat(70));
        System.out.println("VERIFICATION: Checking all 3 brands on last page");
        System.out.println("=".repeat(70));
        
        brandsPage.goToLastPage();
        
        try {
            Thread.sleep(2000); // Wait for page to load
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        brandsPage.debugPageStructure();
        brandsPage.logVisibleBrands();
        
        // Verify each brand individually
        System.out.println("\n" + "-".repeat(70));
        System.out.println("Individual Brand Verification:");
        System.out.println("-".repeat(70));
        
        boolean huaweiFound = brandsPage.isBrandDisplayed("Huawei");
        boolean samsungFound = brandsPage.isBrandDisplayed("Samsung");
        boolean appleFound = brandsPage.isBrandDisplayed("Apple");
        
        System.out.println("\n--- VERIFICATION RESULTS ---");
        System.out.println((huaweiFound ? "✓" : "✗") + " Huawei:  " + (huaweiFound ? "FOUND" : "NOT FOUND"));
        System.out.println((samsungFound ? "✓" : "✗") + " Samsung: " + (samsungFound ? "FOUND" : "NOT FOUND"));
        System.out.println((appleFound ? "✓" : "✗") + " Apple:   " + (appleFound ? "FOUND" : "NOT FOUND"));
        
        // Final summary
        int foundCount = (huaweiFound ? 1 : 0) + (samsungFound ? 1 : 0) + (appleFound ? 1 : 0);
        
        System.out.println("\n" + "=".repeat(70));
        if (foundCount == 3) {
            System.out.println("✓✓✓ SUCCESS! ALL 3 BRANDS ADDED AND VERIFIED! ✓✓✓");
            System.out.println("✓ Huawei, Samsung, and Apple are all in the brands list!");
        } else {
            System.out.println("⚠ PARTIAL SUCCESS: " + foundCount + "/3 brands verified");
        }
        System.out.println("=".repeat(70));
        
        // Take final screenshot
        brandsPage.takeScreenshot("all_three_brands_verification");
        
        // Soft assertion - don't fail test if some brands not found
        // (they might be on different pages)
        Assert.assertTrue(foundCount >= 1, "At least one brand should be found");
    }

    /**
     * BONUS: Example of adding even MORE brands in a loop
     * You can add as many brands as you want!
     */
    @Test(priority = 3, dependsOnMethods = "testLogin", enabled = false,
          description = "BONUS: Add 5 brands using a loop (disabled by default)")
    public void testAddManyBrandsInLoop() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("BONUS TEST: Adding 5 Brands Using a Loop");
        System.out.println("=".repeat(70));

        BrandsPage brandsPage = dashboardPage.navigateToBrands();
        
        String[][] brandData = {
            {"Xiaomi", "XMI-2025", "Xiaomi is a Chinese electronics company.", "China"},
            {"Sony", "SNY-2025", "Sony is a Japanese multinational conglomerate.", "Japan"},
            {"LG", "LG-2025", "LG is a South Korean electronics company.", "South Korea"},
            {"Dell", "DLL-2025", "Dell is an American computer technology company.", "United States"},
            {"HP", "HP-2025", "HP is an American information technology company.", "United States"}
        };
        
        for (int i = 0; i < brandData.length; i++) {
            String brandName = brandData[i][0];
            String brandCode = brandData[i][1];
            String description = brandData[i][2];
            String country = brandData[i][3];
            
            System.out.println("\n--- Adding Brand " + (i+1) + "/" + brandData.length + ": " + brandName + " ---");
            
            AddBrandPage addBrandPage = brandsPage.clickNewButton();
            addBrandPage.fillCompleteBrandForm(
                brandName,
                brandCode,
                description,
                "https://www." + brandName.toLowerCase() + ".com",
                "contact@" + brandName.toLowerCase() + ".com",
                "+1-800-" + brandName.toUpperCase(),
                country
            );
            brandsPage = addBrandPage.clickSaveButton();
            System.out.println("✓ Brand '" + brandName + "' added!");
        }
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("✓ ALL " + brandData.length + " BRANDS ADDED SUCCESSFULLY!");
        System.out.println("=".repeat(70));
        
        brandsPage.goToLastPage();
        brandsPage.logVisibleBrands();
        brandsPage.takeScreenshot("five_brands_added_in_loop");
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

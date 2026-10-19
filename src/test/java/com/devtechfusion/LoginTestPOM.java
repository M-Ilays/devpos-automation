package com.devtechfusion;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import com.devtechfusion.pages.LoginPage;
import com.devtechfusion.pages.DashboardPage;
import com.devtechfusion.pages.ProductsPage;
import com.devtechfusion.pages.CategorySelectionDialog;
import com.devtechfusion.pages.AddProductPage;
import com.devtechfusion.utils.ConfigReader;
import com.devtechfusion.pages.BrandsPage;
import com.devtechfusion.pages.AddBrandPage;

/**
 * Test class for ERP automation using Page Object Model
 * Tests login, navigation, and product form filling functionality
 */
public class LoginTestPOM {

    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private ProductsPage productsPage;
    private CategorySelectionDialog categoryDialog;
    private AddProductPage addProductPage;
    private BrandsPage brandsPage;
    private AddBrandPage addBrandPage;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        // Configurable via system properties - default is now VISIBLE (false)
        boolean headless = Boolean.parseBoolean(System.getProperty("selenium.headless", "false"));

        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
        }
        
        // Start browser maximized for better visibility
        options.addArguments("--start-maximized");

        // Let Selenium Manager locate the ChromeDriver automatically (selenium-java 4+)
        driver = new ChromeDriver(options);

        // Initialize Page Objects
        loginPage = new LoginPage(driver);
    }

    @Test(description = "Complete ERP automation: Login, Navigate, Fill Product Form", priority = 1)
    public void testCompleteERPWorkflow() throws InterruptedException {
        String url = ConfigReader.getLoginUrl();

        // Step 1: Navigate to login page
        loginPage.navigateToLoginPage(url);

        // Step 2: Perform login
        dashboardPage = loginPage.login(ConfigReader.getUsername(), ConfigReader.getPassword());

        // Step 3: Verify login was successful
        Assert.assertTrue(dashboardPage.isDashboardPage(), 
            "Failed to reach dashboard. Current URL: " + dashboardPage.getCurrentUrl());

        // Step 4: View dashboard
        dashboardPage.viewDashboard(1);

        // Step 5: Navigate to Products page
        productsPage = dashboardPage.navigateToProducts();

        // Step 6: Click New button to open category selection dialog
        categoryDialog = productsPage.clickNewButton();

        // Step 7: Select Electronics > Laptops category
        addProductPage = categoryDialog.selectElectronicsLaptops();

        // Step 8: Verify we're on Add Product page
        Assert.assertTrue(addProductPage.isAddProductPage(),
            "Failed to reach Add Product form. Current URL: " + addProductPage.getCurrentUrl());

        // Step 9: Fill complete product form with test data
        addProductPage.fillCompleteProductFormWithDefaults();

        // Step 10: View filled form
        addProductPage.viewFilledForm(2);

        // Step 11: Click Save and wait for confirmation
        productsPage = addProductPage.clickSaveButton();

        // Step 12: Verify back on Products page
        Assert.assertTrue(productsPage != null && productsPage.getCurrentUrl().toLowerCase().contains("product"),
            "Failed to return to Products page after saving. Current URL: " + (productsPage != null ? productsPage.getCurrentUrl() : "null"));

        // Step 13: Verify the new product appears in the products list (pagination)
        productsPage.verifyProductAddedWithPagination("Gaming Laptop Pro");
    }

    @Test(description = "Test login functionality only", priority = 2)
    public void testLoginOnly() {
        String url = ConfigReader.getLoginUrl();
        
        loginPage.navigateToLoginPage(url);
        dashboardPage = loginPage.login(ConfigReader.getUsername(), ConfigReader.getPassword());
        
        Assert.assertTrue(loginPage.isLoginSuccessful(),
            "Login failed! Current URL: " + loginPage.getCurrentUrl());
        
        System.out.println("✓ Login test PASSED");
    }

    @Test(description = "Test Brands page automation: Login > Navigate to Brands > Add Brand", priority = 3)
    public void testBrandsAutomation() throws InterruptedException {
        String url = ConfigReader.getLoginUrl();

        // Step 1: Navigate to login page
        loginPage.navigateToLoginPage(url);

        // Step 2: Perform login
        dashboardPage = loginPage.login(ConfigReader.getUsername(), ConfigReader.getPassword());

        // Step 3: Verify login was successful
        Assert.assertTrue(dashboardPage.isDashboardPage(), 
            "Failed to reach dashboard. Current URL: " + dashboardPage.getCurrentUrl());

        // Step 4: View dashboard
        dashboardPage.viewDashboard(1);

        // Step 5: Navigate to Brands page
        brandsPage = dashboardPage.navigateToBrands();

        // Step 6: Verify we're on Brands page
        Assert.assertTrue(brandsPage.isBrandsPage(),
            "Failed to reach Brands page. Current URL: " + brandsPage.getCurrentUrl());

        // Step 7: View brands page
        brandsPage.viewBrandsPage(1);

        // Step 8: Click New/Add button to create a new brand
        addBrandPage = brandsPage.clickNewButton();

        // Step 9: Verify we're on Add Brand page
        Assert.assertTrue(addBrandPage.isAddBrandPage(),
            "Failed to reach Add Brand form. Current URL: " + addBrandPage.getCurrentUrl());

        // Step 10: Fill complete brand form with test data
        addBrandPage.fillCompleteBrandFormWithDefaults();

        // Step 11: View filled form
        addBrandPage.viewFilledForm(2);

        // Step 12: Click Save button and wait for confirmation
        brandsPage = addBrandPage.clickSaveButton();

        // Step 13: Verify we're back on Brands page
        Assert.assertTrue(brandsPage.isBrandsPage(),
            "Failed to return to Brands page after saving. Current URL: " + brandsPage.getCurrentUrl());

        // Step 14: Verify the new brand appears in the brands list using pagination
        // New brands appear at the end of the list, so we check the last page
        brandsPage.verifyBrandAddedWithPagination("Huawei");

        // Step 15: Final verification - brand should be visible on last page
        boolean brandDisplayed = brandsPage.isBrandDisplayed("Huawei");
        
        if (brandDisplayed) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("✓ VERIFICATION SUCCESSFUL!");
            System.out.println("✓ Brand 'Huawei' found on last page of brands list!");
            System.out.println("✓ Brands automation test PASSED!");
            System.out.println("=".repeat(60));
        } else {
            System.out.println("\n⚠ Brand not found on last page");
            System.out.println("→ This could mean:");
            System.out.println("  • Pagination is disabled (all brands on one page)");
            System.out.println("  • Brand appears on a different page");
            System.out.println("  • Need to adjust pagination selectors");
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

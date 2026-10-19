package com.devtechfusion;

import com.devtechfusion.pages.DashboardPage;
import com.devtechfusion.pages.LoginPage;
import com.devtechfusion.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

/**
 * Base class for all Data-Driven Tests
 * Provides common setup, teardown, and session management
 * Uses shared WebDriver across all test classes to avoid multiple logins
 */
public class BaseDataDrivenTest {

    protected static WebDriver driver;
    protected DashboardPage dashboardPage;
    protected LoginPage loginPage;

    /**
     * Setup WebDriver once before all test classes (Suite level)
     * Initializes Chrome browser with configurable headless mode
     */
    @BeforeSuite(alwaysRun = true)
    public void setUpSuite() {
        // Only initialize if not already initialized
        if (driver != null) {
            System.out.println("→ WebDriver already initialized, skipping setup");
            return;
        }
        
        System.out.println("\n========================================");
        System.out.println("🚀 Setting up WebDriver for Test Suite");
        System.out.println("========================================");

        // Configurable via system properties - default is VISIBLE (false)
        boolean headless = Boolean.parseBoolean(System.getProperty("selenium.headless", "false"));

        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
            System.out.println("→ Running in HEADLESS mode");
        } else {
            System.out.println("→ Running in VISIBLE mode");
        }

        // Start browser maximized for better visibility
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");

        // Let Selenium Manager locate the ChromeDriver automatically (selenium-java 4+)
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(3));

        System.out.println("✅ WebDriver initialized successfully");

        // Perform initial login only once for the entire suite
        performInitialLogin();
    }
    
    /**
     * Before each test class, reinitialize page objects
     */
    @BeforeClass(alwaysRun = true)
    public void setUpClass() {
        // Reinitialize page objects for each test class
        dashboardPage = new DashboardPage(driver);
        loginPage = new LoginPage(driver);
    }

    /**
     * Perform initial login to establish session
     */
    private void performInitialLogin() {
        System.out.println("\n→ Performing initial login...");
        
        String loginUrl = ConfigReader.getLoginUrl();
        String username = ConfigReader.getUsername();
        String password = ConfigReader.getPassword();

        loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage(loginUrl);
        
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();

        // Wait for login to complete - increased timeout
        try { Thread.sleep(2000); } catch (InterruptedException e) {}

        // Initialize dashboard page
        dashboardPage = new DashboardPage(driver);

        // Verify login was successful with retry
        String currentUrl = driver.getCurrentUrl();
        int retries = 3;
        while (!currentUrl.contains("dashboard") && retries > 0) {
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            currentUrl = driver.getCurrentUrl();
            retries--;
        }
        
        if (currentUrl.contains("dashboard")) {
            System.out.println("✅ Initial login successful - on dashboard");
        } else {
            System.out.println("⚠️ Login may have failed - current URL: " + currentUrl);
        }
    }

    /**
     * Before each test method, ensure we're logged in
     * Handles session expiration and re-login if needed
     */
    @BeforeMethod(alwaysRun = true)
    public void ensureLoggedIn() {
        String currentUrl = driver.getCurrentUrl();
        
        // If we're on login page or session expired, re-login
        if (currentUrl.contains("login") || !currentUrl.contains(ConfigReader.getBaseUrl())) {
            System.out.println("→ Session expired or not logged in, performing re-login...");
            performInitialLogin();
        }
        
        // Reinitialize dashboard page object
        dashboardPage = new DashboardPage(driver);
    }

    /**
     * Cleanup after all test classes in suite
     * Closes the browser
     */
    @AfterSuite(alwaysRun = true)
    public void tearDownSuite() {
        System.out.println("\n========================================");
        System.out.println("🧹 Cleaning up WebDriver");
        System.out.println("========================================");

        if (driver != null) {
            try {
                driver.quit();
                System.out.println("✅ WebDriver closed successfully");
            } catch (Exception e) {
                System.out.println("⚠️ Error closing WebDriver: " + e.getMessage());
            }
        }
    }

    /**
     * Helper method to check if currently logged in
     * @return true if on a page that indicates logged in state
     */
    protected boolean isLoggedIn() {
        String currentUrl = driver.getCurrentUrl();
        return currentUrl.contains("dashboard") || 
               (currentUrl.contains(ConfigReader.getBaseUrl()) && !currentUrl.contains("login"));
    }

    /**
     * Helper method to navigate to dashboard
     */
    protected void navigateToDashboard() {
        driver.get(ConfigReader.getDashboardUrl());
        try { Thread.sleep(200); } catch (InterruptedException e) {}
        dashboardPage = new DashboardPage(driver);
    }
}

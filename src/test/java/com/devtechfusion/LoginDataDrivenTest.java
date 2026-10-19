package com.devtechfusion;

import com.devtechfusion.pages.*;
import com.devtechfusion.utils.ConfigReader;
import com.devtechfusion.utils.TestDataProvider;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.Map;

/**
 * Data-Driven Tests for Login functionality
 * Uses Excel file for test data
 */
public class LoginDataDrivenTest extends BaseDataDrivenTest {

    private LoginPage tempLoginPage;

    /**
     * Data-driven login test
     * Reads test data from Excel file
     */
    @Test(dataProvider = "LoginData", dataProviderClass = TestDataProvider.class)
    public void testLoginWithExcelData(Map<String, String> testData) {
        System.out.println("\n========================================");
        System.out.println("🧪 Running Test Case: " + testData.get("TestCase"));
        System.out.println("========================================");
        
        // Get test data from Excel
        String username = testData.get("Username");
        String password = testData.get("Password");
        String expectedResult = testData.get("ExpectedResult");
        
        System.out.println("📊 Test Data:");
        System.out.println("   Username: " + username);
        System.out.println("   Password: " + password);
        System.out.println("   Expected: " + expectedResult);
        
        // Check current state
        String currentUrl = driver.getCurrentUrl();
        
        // If on dashboard or any non-login page, need to logout first
        if (currentUrl.contains("dashboard") || (currentUrl.contains(ConfigReader.getBaseUrl()) && !currentUrl.contains("login"))) {
            System.out.println("→ Currently logged in, logging out first...");
            try {
                dashboardPage.logout();
                System.out.println("✓ Logged out successfully");
            } catch (Exception e) {
                System.out.println("⚠ Logout failed, clearing session");
                driver.manage().deleteAllCookies();
            }
            // Navigate directly to login page after logout
            driver.get(ConfigReader.getLoginUrl());
            try { Thread.sleep(3000); } catch (InterruptedException e) {}
            
            // Wait explicitly for login fields to appear
            WebDriverWait tempWait = new WebDriverWait(driver, Duration.ofSeconds(20));
            try {
                tempWait.until(ExpectedConditions.or(
                    ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[name='username']")),
                    ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[type='email']")),
                    ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[placeholder*='username']")),
                    ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[placeholder*='email']"))
                ));
                System.out.println("\u2713 Login form loaded");
            } catch (Exception e) {
                // If still not found, try refreshing
                System.out.println("\u26a0 Login form not found, refreshing page...");
                driver.navigate().refresh();
                try { Thread.sleep(2000); } catch (InterruptedException ie) {}
            }
        }
        
        // Navigate to login page and perform login
        tempLoginPage = new LoginPage(driver);
        // Already navigated above, just wait for page to be ready
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        tempLoginPage.enterUsername(username);
        tempLoginPage.enterPassword(password);
        tempLoginPage.clickLoginButton();
        
        // Wait for page to load
        try { Thread.sleep(500); } catch (InterruptedException e) {}

        // Verify result based on expected outcome
        currentUrl = driver.getCurrentUrl();
        
        if (expectedResult.equalsIgnoreCase("Success")) {
            // Should be on dashboard
            Assert.assertTrue(currentUrl.contains("dashboard"), 
                "Login should be successful but URL is: " + currentUrl);
            System.out.println("✅ TEST PASSED: Login successful as expected");
        } else {
            // Should still be on login page or see error
            Assert.assertTrue(currentUrl.contains("login"), 
                "Login should fail but URL is: " + currentUrl);
            System.out.println("✅ TEST PASSED: Login failed as expected");
        }
        
        System.out.println("========================================\n");
    }
}

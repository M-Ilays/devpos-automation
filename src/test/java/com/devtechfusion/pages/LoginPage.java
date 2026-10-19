package com.devtechfusion.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Page Object for Login Page
 */
public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Navigate to login page and wait for it to be fully loaded
     * @param url Login page URL
     */
    public void navigateToLoginPage(String url) {
        System.out.println("→ Opening login page: " + url);
        driver.get(url);
        
        // Wait for page to fully load with longer timeout
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.or(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[name='username']")),
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[type='email']")),
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[type='text']")),
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[type='password']"))
            ));
            System.out.println("✓ Login page loaded");
        } catch (Exception e) {
            System.out.println("→ Page loaded, proceeding...");
        }
        pause(500); // Additional stabilization wait
    }

    /**
     * Enter username into username field
     * @param username Username to enter
     */
    public void enterUsername(String username) {
        System.out.println("→ Entering username: " + username);
        pause(500); // Wait for page to stabilize
        WebElement usernameField = findElement(
            "input[name='username']",
            "input[type='email']",
            "input[placeholder*='mail']",
            "input[id*='username']"
        );
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    /**
     * Enter password into password field
     * @param password Password to enter
     */
    public void enterPassword(String password) {
        System.out.println("→ Entering password: ******");
        WebElement passwordField = findElement(
            "input[name='password']",
            "input[type='password']",
            "input[placeholder*='password']",
            "input[id*='password']"
        );
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    /**
     * Click login/submit button
     */
    public void clickLoginButton() {
        System.out.println("→ Clicking login button...");
        WebElement loginButton = findElement(
            "button[type='submit']",
            "input[type='submit']",
            "button:contains('Login')",
            "//button[contains(text(), 'Login')]",
            "//button[contains(text(), 'Sign')]"
        );
        loginButton.click();
    }

    /**
     * Perform complete login with credentials
     * @param username Username
     * @param password Password
     * @return DashboardPage object
     */
    public DashboardPage login(String username, String password) {
        enterUsername(username);
        pause(500);
        enterPassword(password);
        pause(500);
        
        // Check if there are any validation errors before clicking
        try {
            java.util.List<WebElement> errors = driver.findElements(By.xpath("//*[contains(@class, 'error') or contains(@class, 'alert') or contains(@class, 'invalid')]"));
            if (!errors.isEmpty()) {
                System.out.println("⚠ Warning: Found " + errors.size() + " potential error elements before login");
                for (WebElement error : errors) {
                    String text = error.getText();
                    if (text != null && !text.trim().isEmpty()) {
                        System.out.println("   Error text: " + text);
                    }
                }
            }
        } catch (Exception e) {
            // Ignore if we can't find errors
        }
        
        clickLoginButton();

        // Wait for navigation to complete - give more time for redirect
        System.out.println("→ Waiting for redirect to dashboard...");
        pause(2000); // Give some initial time for the form to process
        
        // Wait up to 15 seconds for URL to change from login page OR contain "dashboard"
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("dashboard"),
                ExpectedConditions.not(ExpectedConditions.urlContains("login"))
            ));
        } catch (Exception e) {
            // Log current state if wait times out
            String currentUrl = getCurrentUrl();
            System.out.println("→ URL after wait: " + currentUrl);
            System.out.println("→ Page title: " + getPageTitle());
            
            // Check for error messages on the page
            try {
                java.util.List<WebElement> errorElements = driver.findElements(By.xpath(
                    "//*[contains(@class, 'error') or contains(@class, 'alert') or " +
                    "contains(@class, 'invalid') or contains(@class, 'danger') or " +
                    "contains(text(), 'Invalid') or contains(text(), 'incorrect') or " +
                    "contains(text(), 'failed')]"
                ));
                
                if (!errorElements.isEmpty()) {
                    System.out.println("→ Found " + errorElements.size() + " error/alert elements on page:");
                    for (WebElement elem : errorElements) {
                        String text = elem.getText();
                        if (text != null && !text.trim().isEmpty()) {
                            System.out.println("   ✗ " + text);
                        }
                    }
                }
                
                // Also check for any visible text that might indicate an error
                String bodyText = driver.findElement(By.tagName("body")).getText();
                if (bodyText.toLowerCase().contains("invalid") || 
                    bodyText.toLowerCase().contains("incorrect") ||
                    bodyText.toLowerCase().contains("failed")) {
                    System.out.println("→ Page body contains error keywords");
                    System.out.println("→ First 500 chars of body: " + bodyText.substring(0, Math.min(500, bodyText.length())));
                }
                
            } catch (Exception ex) {
                System.out.println("→ Could not check for error messages: " + ex.getMessage());
            }
            
            throw new RuntimeException("Login failed! Expected to reach dashboard but at: " + currentUrl);
        }

        String currentUrl = getCurrentUrl();
        System.out.println("→ URL after submit: " + currentUrl);
        System.out.println("→ Page title: " + getPageTitle());

        if (currentUrl.toLowerCase().contains("dashboard") || !currentUrl.toLowerCase().contains("login")) {
            System.out.println("✓ Login automation PASSED - reached " + currentUrl);
            return new DashboardPage(driver);
        } else {
            throw new RuntimeException("Login failed! Expected to reach dashboard but at: " + currentUrl);
        }
    }

    /**
     * Verify if login was successful
     * @return true if on dashboard, false otherwise
     */
    public boolean isLoginSuccessful() {
        String currentUrl = getCurrentUrl();
        return currentUrl.toLowerCase().contains("dashboard");
    }
}

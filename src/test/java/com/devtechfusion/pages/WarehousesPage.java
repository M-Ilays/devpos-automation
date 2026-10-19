  package com.devtechfusion.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Page Object for Warehouses Listing Page
 * Handles warehouse list operations
 */
public class WarehousesPage extends BasePage {

    public WarehousesPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Verify warehouses page is loaded
     * @return true if on warehouses page
     */
    public boolean isWarehousesPage() {
        String currentUrl = getCurrentUrl();
        return currentUrl.toLowerCase().contains("warehouse");
    }

    /**
     * Click New Warehouse button with explicit wait
     * @return AddWarehousePage object
     */
    public AddWarehousePage clickNewButton() {
        System.out.println("\n→ Looking for New button on Warehouses page...");
        
        try {
            // Use explicit wait for better reliability
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            
            // Try multiple selectors for the New button
            String[] selectors = {
                "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'new')]",
                "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'add')]",
                "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'new')]",
                "//button[contains(@class, 'add')]",
                "button[class*='add']"
            };
            
            WebElement newButton = null;
            for (String selector : selectors) {
                try {
                    if (selector.startsWith("//")) {
                        newButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(selector)));
                    } else {
                        newButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(selector)));
                    }
                    System.out.println("✓ Found New button with selector: " + selector);
                    break;
                } catch (Exception e) {
                    // Try next selector
                }
            }
            
            if (newButton == null) {
                // Fallback to findElement if explicit wait didn't work
                newButton = findElement(
                    "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'new')]",
                    "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'add')]",
                    "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'new')]",
                    "button[class*='add']"
                );
            }
            
            System.out.println("→ Clicking New button...");
            newButton.click();
            pause(2000);
            System.out.println("✓ New button clicked successfully");
            
        } catch (Exception e) {
            System.out.println("⚠ Error clicking New button: " + e.getMessage());
            throw e;
        }
        
        return new AddWarehousePage(driver);
    }

    /**
     * Navigate to last page of warehouse list
     */
    public WarehousesPage goToLastPage() {
        System.out.println("→ Navigating to last page of warehouses...");
        try {
            WebElement lastButton = findElement(
                "//button[contains(@class, 'last')]",
                "//button[@aria-label='Go to last page']",
                "//li[contains(@class, 'last')]//button",
                "button[aria-label*='last']"
            );
            lastButton.click();
            pause(2000);
            System.out.println("✓ Navigated to last page");
        } catch (Exception e) {
            System.out.println("⚠ Could not navigate to last page (might already be on last page)");
        }
        return this;
    }

    /**
     * Check if warehouse is displayed in the list
     * @param warehouseName Name of warehouse to find
     * @return true if warehouse found
     */
    public boolean isWarehouseDisplayed(String warehouseName) {
        System.out.println("→ Searching for warehouse: " + warehouseName);
        try {
            findElement(
                "//td[contains(text(), '" + warehouseName + "')]",
                "//tr[contains(., '" + warehouseName + "')]"
            );
            System.out.println("✓ Warehouse found: " + warehouseName);
            return true;
        } catch (Exception e) {
            System.out.println("✗ Warehouse not found: " + warehouseName);
            return false;
        }
    }
}

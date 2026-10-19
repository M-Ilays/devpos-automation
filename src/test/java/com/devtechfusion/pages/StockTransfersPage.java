package com.devtechfusion.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;

/**
 * Page Object for Stock Transfers list page
 */
public class StockTransfersPage extends BasePage {

    public StockTransfersPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Click New button to add a new stock transfer
     * @return AddStockTransferPage
     */
    public AddStockTransferPage clickNewButton() {
        System.out.println("\n→ Looking for New button on Stock Transfers page...");
        try {
            pause(2000); // Wait longer for page to load
            
            String[] buttonSelectors = {
                "//button[contains(text(), 'New')]",
                "//button[contains(text(), 'ADD')]",
                "//button[contains(text(), 'Add')]",
                "//a[contains(text(), 'New')]",
                "//a[contains(text(), 'Add')]",
                "//button[contains(@class, 'add') or contains(@class, 'new')]",
                "//button[@type='button' and contains(., 'New')]",
                "//button[@type='button' and contains(., 'Add')]",
                "//*[contains(@class, 'btn')][contains(text(), 'New')]",
                "//*[contains(@class, 'btn')][contains(text(), 'Add')]"
            };
            
            WebElement newButton = null;
            for (String selector : buttonSelectors) {
                try {
                    newButton = driver.findElement(org.openqa.selenium.By.xpath(selector));
                    if (newButton != null && newButton.isDisplayed() && newButton.isEnabled()) {
                        System.out.println("✓ Found New button using: " + selector);
                        break;
                    }
                } catch (Exception e) {
                    // Try next
                }
            }
            
            if (newButton == null) {
                System.out.println("⚠ Could not find New/Add button with standard selectors");
                System.out.println("→ Trying to find any clickable button on the page...");
                try {
                    java.util.List<WebElement> allButtons = driver.findElements(org.openqa.selenium.By.xpath("//button[@type='button']"));
                    System.out.println("→ Found " + allButtons.size() + " buttons on the page");
                    for (WebElement btn : allButtons) {
                        String text = btn.getText();
                        System.out.println("   Button text: '" + text + "'");
                    }
                } catch (Exception ex) {
                    // Ignore
                }
                throw new RuntimeException("Could not find New button");
            }
            
            System.out.println("→ Clicking New button...");
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", newButton);
            pause(500);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", newButton);
            pause(2000);
            System.out.println("✓ New button clicked successfully");
            
            return new AddStockTransferPage(driver);
            
        } catch (Exception e) {
            System.out.println("✖ Error clicking New button: " + e.getMessage());
            throw new RuntimeException("Failed to click New button", e);
        }
    }

    /**
     * Navigate to last page of transfers
     */
    public void goToLastPage() {
        System.out.println("→ Navigating to last page of transfers...");
        try {
            pause(1000);
            WebElement lastPageButton = driver.findElement(org.openqa.selenium.By.xpath(
                "//button[contains(@aria-label, 'last')] | " +
                "//button[contains(@class, 'last')] | " +
                "//li[contains(@class, 'last')]//button"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", lastPageButton);
            pause(1500);
            System.out.println("✓ Navigated to last page");
        } catch (Exception e) {
            System.out.println("⚠ Could not navigate to last page: " + e.getMessage());
        }
    }
}

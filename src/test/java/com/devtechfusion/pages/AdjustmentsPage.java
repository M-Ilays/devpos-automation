package com.devtechfusion.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object for Adjustments List Page
 * URL: http://119.73.109.209:8081/adjustments
 */
public class AdjustmentsPage extends BasePage {

    public AdjustmentsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Verify adjustments page is loaded
     * @return true if on adjustments page
     */
    public boolean isAdjustmentsPage() {
        String currentUrl = getCurrentUrl();
        return currentUrl.toLowerCase().contains("adjustment");
    }

    /**
     * Click New button to add a new adjustment
     * @return AddAdjustmentPage object
     */
    public AddAdjustmentPage clickNewButton() {
        System.out.println("\n→ Looking for New button on Adjustments page...");
        WebElement newButton = findElement(
            "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'new')]",
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'new')]",
            "//button[contains(text(), 'New')]",
            "//a[contains(text(), 'New')]",
            "button:contains('New')",
            "a:contains('New')"
        );
        System.out.println("✓ Found New button");
        System.out.println("→ Clicking New button...");
        jsClick(newButton);
        pause(500);
        System.out.println("✓ New button clicked successfully");
        return new AddAdjustmentPage(driver);
    }

    /**
     * Navigate to last page of adjustments list
     */
    public void goToLastPage() {
        System.out.println("→ Navigating to last page of adjustments...");
        try {
            WebElement lastPageButton = findElement(
                "//button[@aria-label='Go to last page']",
                "//button[contains(@class, 'last')]",
                "//li[contains(@class, 'last')]//button",
                "//a[contains(@aria-label, 'last')]",
                "//button[contains(text(), '>>')]",
                "//a[contains(text(), '>>')]"
            );
            jsClick(lastPageButton);
            pause(500);
            System.out.println("✓ Navigated to last page");
        } catch (Exception e) {
            System.out.println("→ Already on last page or pagination not available");
        }
    }

    /**
     * Check if adjustment exists in the table
     * @param referenceNumber Reference number to search for
     * @return true if adjustment found
     */
    public boolean isAdjustmentDisplayed(String referenceNumber) {
        System.out.println("→ Searching for adjustment: " + referenceNumber);
        try {
            WebElement adjustment = findElement(
                "//table//tbody//td[contains(text(), '" + referenceNumber + "')]",
                "//table//tr//td[contains(text(), '" + referenceNumber + "')]",
                "//tbody//tr//td[contains(text(), '" + referenceNumber + "')]",
                "//*[contains(text(), '" + referenceNumber + "')]"
            );
            if (adjustment != null && adjustment.isDisplayed()) {
                System.out.println("✓ Adjustment found: " + referenceNumber);
                return true;
            }
        } catch (Exception e) {
            System.out.println("✗ Adjustment not found: " + referenceNumber);
        }
        return false;
    }

    /**
     * Get the most recent adjustment reference from table
     * @return Reference number of first row
     */
    public String getFirstAdjustmentReference() {
        try {
            WebElement firstRow = findElement(
                "//table//tbody//tr[1]//td[1]",
                "//tbody//tr[1]//td[1]"
            );
            return firstRow.getText().trim();
        } catch (Exception e) {
            return null;
        }
    }
}

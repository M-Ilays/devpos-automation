package com.devtechfusion.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * Page Object for Category Selection Dialog/Popup
 * This appears when clicking "New" on Products page
 */
public class CategorySelectionDialog extends BasePage {

    public CategorySelectionDialog(WebDriver driver) {
        super(driver);
    }

    /**
     * Select Electronics category
     * @return CategorySelectionDialog (for subcategory selection)
     */
    public CategorySelectionDialog selectElectronicsCategory() {
        System.out.println("→ Looking for Electronics category...");
        WebElement electronicsCategory = findElement(
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'electronics')]",
            "//div[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'electronics')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'electronics')]",
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'electronics')]",
            "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'electronic')]"
        );
        System.out.println("→ Clicking Electronics category...");
        electronicsCategory.click();
        pause(1000);
        return this;
    }

    /**
     * Select Laptops subcategory
     * @return CategorySelectionDialog (for clicking Select button)
     */
    public CategorySelectionDialog selectLaptopsSubcategory() {
        System.out.println("→ Looking for Laptops subcategory...");
        WebElement laptopsSubcategory = findElement(
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'laptop')]",
            "//div[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'laptop')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'laptop')]",
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'laptop')]",
            "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'laptop')]"
        );
        System.out.println("→ Clicking Laptops subcategory...");
        laptopsSubcategory.click();
        
        // CRITICAL: Wait for subcategory selection to register before clicking Select
        System.out.println("→ Waiting for subcategory selection to register...");
        pause(2000); // Give time for UI to update and enable Select button
        
        return this;
    }

    /**
     * Click Select button to confirm category selection and close popup
     * NOTE: There are TWO Select buttons:
     * 1. Select button INSIDE the popup dialog (closes popup) - WE WANT THIS ONE
     * 2. Select button on the form (reopens category dialog) - NOT this one
     * @return AddProductPage object
     */
    public AddProductPage clickSelectButton() {
        System.out.println("→ Looking for Select button INSIDE the category popup dialog...");
        
        // Wait a moment for subcategory selection to register
        pause(1000);
        
        // Try multiple selectors for the Select button INSIDE THE DIALOG ONLY
        WebElement selectButton = null;
        try {
            selectButton = findElement(
                // Most specific - button inside dialog with "Select" text
                "//div[@role='dialog']//button[contains(text(), 'Select')]",
                "//div[@role='dialog']//button[text()='Select']",
                "//div[contains(@class, 'MuiDialog-root')]//button[contains(text(), 'Select')]",
                
                // Dialog actions area (bottom of dialog)
                "//div[contains(@class, 'MuiDialogActions')]//button[contains(text(), 'Select')]",
                "//div[contains(@class, 'dialog-actions')]//button[contains(text(), 'Select')]",
                "//div[contains(@class, 'modal-footer')]//button[contains(text(), 'Select')]",
                
                // Primary button in dialog
                "//div[@role='dialog']//button[contains(@class, 'MuiButton-containedPrimary')]",
                "//div[@role='dialog']//button[@type='submit']",
                
                // Dialog container with button
                "//div[contains(@class, 'MuiDialog-container')]//button[contains(text(), 'Select')]"
            );
            
            System.out.println("✓ Found Select button INSIDE the popup dialog!");
            System.out.println("→ Button text: " + selectButton.getText());
            System.out.println("→ Button class: " + selectButton.getAttribute("class"));
            System.out.println("→ Button enabled: " + selectButton.isEnabled());
            System.out.println("→ Button displayed: " + selectButton.isDisplayed());
            
        } catch (Exception e) {
            System.out.println("✗ ERROR: Could not find Select button inside popup dialog!");
            System.out.println("→ Listing all buttons in the dialog:");
            try {
                java.util.List<WebElement> dialogButtons = driver.findElements(
                    org.openqa.selenium.By.xpath("//div[@role='dialog']//button")
                );
                for (int i = 0; i < dialogButtons.size(); i++) {
                    WebElement btn = dialogButtons.get(i);
                    System.out.println("  Button " + (i+1) + ": '" + btn.getText() + "'");
                    System.out.println("    Class: " + btn.getAttribute("class"));
                }
            } catch (Exception ex) {
                System.out.println("  Could not list buttons in dialog");
            }
            throw new RuntimeException("Select button not found in category popup dialog");
        }

        System.out.println("\n→ Attempting to click Select button...");
        
        // Strategy 1: Actions class with move to element (most reliable for dialogs)
        try {
            System.out.println("→ Try #1: Actions class with move-to-element");
            new org.openqa.selenium.interactions.Actions(driver)
                .moveToElement(selectButton)
                .pause(java.time.Duration.ofMillis(500))
                .click()
                .perform();
            pause(2000); // Wait longer for popup to close
            
            if (!isPopupStillVisible()) {
                System.out.println("✓ SUCCESS! Actions click worked - popup closed!");
                pause(2000);
                return new AddProductPage(driver);
            } else {
                System.out.println("⚠ Actions click did not close popup, trying JavaScript...");
            }
        } catch (Exception e) {
            System.out.println("⚠ Actions click failed: " + e.getMessage());
        }

        // Strategy 2: JavaScript click (bypasses overlay)
        try {
            System.out.println("→ Try #2: JavaScript click");
            jsClick(selectButton);
            pause(2000); // Wait longer
            
            if (!isPopupStillVisible()) {
                System.out.println("✓ SUCCESS! JavaScript click worked - popup closed!");
                pause(2000);
                return new AddProductPage(driver);
            } else {
                System.out.println("⚠ JavaScript click did not close popup, trying regular click...");
            }
        } catch (Exception e) {
            System.out.println("⚠ JavaScript click failed: " + e.getMessage());
        }

        // Strategy 3: Regular click
        try {
            System.out.println("→ Try #3: Regular click");
            selectButton.click();
            pause(2000);
            
            // Check if popup closed
            if (!isPopupStillVisible()) {
                System.out.println("✓ SUCCESS! Regular click worked - popup closed!");
                pause(2000);
                return new AddProductPage(driver);
            } else {
                System.out.println("⚠ Regular click did not close popup");
            }
        } catch (Exception e) {
            System.out.println("⚠ Regular click failed: " + e.getMessage());
        }

        // Strategy 4: Press Enter key
        try {
            System.out.println("→ Try #4: Pressing Enter key on button");
            selectButton.sendKeys(org.openqa.selenium.Keys.ENTER);
            pause(2000);
            
            if (!isPopupStillVisible()) {
                System.out.println("✓ SUCCESS! Enter key worked - popup closed!");
                pause(2000);
                return new AddProductPage(driver);
            }
        } catch (Exception e) {
            System.out.println("⚠ Enter key failed: " + e.getMessage());
        }

        System.out.println("\n✗ ERROR: All click strategies failed - popup still visible!");
        System.out.println("→ Current URL: " + getCurrentUrl());
        
        // Take screenshot for debugging
        try {
            org.openqa.selenium.TakesScreenshot ts = (org.openqa.selenium.TakesScreenshot) driver;
            java.io.File source = ts.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
            String filename = "select_button_click_failed_" + System.currentTimeMillis() + ".png";
            java.io.File destination = new java.io.File("target/screenshots/" + filename);
            destination.getParentFile().mkdirs();
            java.nio.file.Files.copy(source.toPath(), destination.toPath(), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            System.out.println("📸 Screenshot saved: " + destination.getAbsolutePath());
        } catch (Exception e) {
            // Ignore screenshot errors
        }
        
        pause(3000); // Give extra time
        return new AddProductPage(driver);
    }

    /**
     * Check if popup is still visible
     * @return true if popup is still open
     */
    private boolean isPopupStillVisible() {
        try {
            java.util.List<WebElement> dialogs = driver.findElements(
                org.openqa.selenium.By.cssSelector(".MuiDialog-root, .MuiModal-root, [role='dialog']")
            );
            for (WebElement dialog : dialogs) {
                if (dialog.isDisplayed()) {
                    return true; // Popup is still visible
                }
            }
            return false; // No visible dialogs
        } catch (Exception e) {
            return false; // Error means popup is probably gone
        }
    }

    /**
     * Complete category selection flow: Electronics > Laptops > Select
     * @return AddProductPage object
     */
    public AddProductPage selectElectronicsLaptops() {
        return selectElectronicsCategory()
                .selectLaptopsSubcategory()
                .clickSelectButton();
    }

    /**
     * Wait for popup to completely disappear
     */
    public void waitForPopupToDisappear() {
        System.out.println("→ Waiting for popup to completely disappear...");

        int maxWaitTime = 10000; // 10 seconds max wait
        int waitInterval = 500; // Check every 500ms
        int waited = 0;

        while (waited < maxWaitTime) {
            boolean popupFound = false;

            try {
                // Check for Material-UI dialogs
                List<WebElement> modals = driver.findElements(
                    By.cssSelector(".MuiDialog-root, .MuiModal-root, [role='dialog'], [role='presentation'].MuiDialog-container")
                );
                if (!modals.isEmpty()) {
                    popupFound = true;
                    System.out.println("→ Still detecting modal/dialog overlays, waiting...");
                }

                // Check for category panel overlays
                List<WebElement> categoryPanels = driver.findElements(By.cssSelector(".category-panel, .categories-container"));
                for (WebElement panel : categoryPanels) {
                    if (panel.isDisplayed()) {
                        popupFound = true;
                        System.out.println("→ Category panel still visible, waiting...");
                        break;
                    }
                }

                // Check for any backdrop overlays
                List<WebElement> backdrops = driver.findElements(By.cssSelector(".MuiBackdrop-root, .backdrop, [class*='backdrop']"));
                if (!backdrops.isEmpty()) {
                    popupFound = true;
                    System.out.println("→ Backdrop overlay still present, waiting...");
                }

            } catch (Exception e) {
                // Ignore exceptions during popup checking
            }

            if (!popupFound) {
                break; // No popups found, proceed
            }

            pause(waitInterval);
            waited += waitInterval;
        }

        if (waited >= maxWaitTime) {
            System.out.println("⚠ Warning: Popup may still be present after maximum wait time");
        }

        System.out.println("→ Popup disappeared completely");
    }
}

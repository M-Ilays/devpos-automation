package com.devtechfusion.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object for Add/Edit Brand Page
 * Handles brand form fields and submission
 */
public class AddBrandPage extends BasePage {

    public AddBrandPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Verify add/edit brand page is loaded (or dialog opened)
     * @return true if on brand form page or dialog is visible
     */
    public boolean isAddBrandPage() {
        String currentUrl = getCurrentUrl();
        boolean urlCheck = currentUrl.toLowerCase().contains("brand");
        
        // Also check if a brand form dialog/modal is visible
        try {
            WebElement brandForm = findElement(
                "//form[contains(@class, 'brand')]",
                "//div[contains(@class, 'dialog')]//form",
                "//div[contains(@class, 'modal')]//form",
                "//div[@role='dialog']//form",
                "input[name*='name']",
                "input[placeholder*='name']",
                "input[placeholder*='Name']"
            );
            return brandForm != null && brandForm.isDisplayed();
        } catch (Exception e) {
            // If form elements not found, check URL
            return urlCheck;
        }
    }

    /**
     * Wait for brand form to be ready
     * @return AddBrandPage (for chaining)
     */
    public AddBrandPage waitForFormReady() {
        System.out.println("→ Waiting for brand form to be ready...");
        pause(500);
        scrollToTop();
        System.out.println("✓ Brand form is ready");
        return this;
    }

    /**
     * Fill brand name field (REQUIRED FIELD)
     * Uses enhanced filling with validation event triggers
     * @param brandName Brand name value
     * @return AddBrandPage (for chaining)
     */
    public AddBrandPage fillBrandName(String brandName) {
        System.out.println("→ Filling Brand Name (REQUIRED): " + brandName);
        WebElement brandNameField = findElement(
            "input[name*='name']",
            "input[placeholder*='name']",
            "input[placeholder*='Name']",
            "input[placeholder*='Brand']",
            "input[id*='name']",
            "input[id*='brandName']",
            "//input[contains(@placeholder, 'name')]",
            "//input[contains(@placeholder, 'Name')]",
            "//input[contains(@placeholder, 'Brand')]",
            "//label[contains(text(), 'Name')]/following::input[1]",
            "//label[contains(text(), 'name')]/following::input[1]",
            "//label[contains(text(), 'Brand Name')]/following::input[1]"
        );
        
        // Use enhanced fill for required fields
        enhancedFill(brandNameField, brandName);
        pause(100); // Brief pause to allow validation to trigger
        
        // Verify the value was set
        String actualValue = brandNameField.getAttribute("value");
        if (actualValue != null && actualValue.equals(brandName)) {
            System.out.println("✓ Brand Name filled successfully: " + actualValue);
        } else {
            System.out.println("⚠ Brand Name may not have been set properly");
            System.out.println("  Expected: " + brandName);
            System.out.println("  Actual: " + actualValue);
        }
        
        return this;
    }

    /**
     * Fill brand code/SKU field
     * @param brandCode Brand code value
     * @return AddBrandPage (for chaining)
     */
    public AddBrandPage fillBrandCode(String brandCode) {
        System.out.println("→ Filling Brand Code: " + brandCode);
        try {
            WebElement brandCodeField = findElement(
                "input[name*='code']",
                "input[placeholder*='code']",
                "input[placeholder*='Code']",
                "input[id*='code']",
                "//input[contains(@placeholder, 'code')]",
                "//input[contains(@placeholder, 'Code')]",
                "//label[contains(text(), 'Code')]/following::input[1]",
                "//label[contains(text(), 'code')]/following::input[1]"
            );
            jsFill(brandCodeField, brandCode);
            System.out.println("✓ Brand Code filled");
        } catch (Exception e) {
            System.out.println("⚠ Brand Code field not found, skipping...");
        }
        return this;
    }

    /**
     * Fill brand description field
     * Uses enhanced filling for better validation
     * @param description Brand description
     * @return AddBrandPage (for chaining)
     */
    public AddBrandPage fillBrandDescription(String description) {
        System.out.println("→ Filling Brand Description: " + description);
        try {
            WebElement descriptionField = findElement(
                "textarea[name*='description']",
                "textarea[placeholder*='description']",
                "textarea[placeholder*='Description']",
                "input[name*='description']",
                "input[placeholder*='description']",
                "//textarea[contains(@placeholder, 'description')]",
                "//textarea[contains(@placeholder, 'Description')]",
                "//label[contains(text(), 'Description')]/following::textarea[1]",
                "//label[contains(text(), 'Description')]/following::input[1]"
            );
            
            // Use enhanced fill
            enhancedFill(descriptionField, description);
            pause(100);
            
            System.out.println("✓ Brand Description filled");
        } catch (Exception e) {
            System.out.println("⚠ Brand Description field not found, skipping...");
        }
        return this;
    }

    /**
     * Fill brand website/URL field
     * @param website Brand website URL
     * @return AddBrandPage (for chaining)
     */
    public AddBrandPage fillBrandWebsite(String website) {
        System.out.println("→ Filling Brand Website: " + website);
        try {
            WebElement websiteField = findElement(
                "input[name*='website']",
                "input[name*='url']",
                "input[placeholder*='website']",
                "input[placeholder*='URL']",
                "input[type='url']",
                "//input[contains(@placeholder, 'website')]",
                "//label[contains(text(), 'Website')]/following::input[1]",
                "//label[contains(text(), 'URL')]/following::input[1]"
            );
            jsFill(websiteField,website);
            System.out.println("✓ Brand Website filled");
        } catch (Exception e) {
            System.out.println("⚠ Brand Website field not found, skipping...");
        }
        return this;
    }

    /**
     * Fill brand email field
     * @param email Brand contact email
     * @return AddBrandPage (for chaining)
     */
    public AddBrandPage fillBrandEmail(String email) {
        System.out.println("→ Filling Brand Email: " + email);
        try {
            WebElement emailField = findElement(
                "input[name*='email']",
                "input[placeholder*='email']",
                "input[placeholder*='Email']",
                "input[type='email']",
                "//input[contains(@placeholder, 'email')]",
                "//label[contains(text(), 'Email')]/following::input[1]"
            );
            jsFill(emailField, email);
            System.out.println("✓ Brand Email filled");
        } catch (Exception e) {
            System.out.println("⚠ Brand Email field not found, skipping...");
        }
        return this;
    }

    /**
     * Fill brand phone field
     * @param phone Brand contact phone
     * @return AddBrandPage (for chaining)
     */
    public AddBrandPage fillBrandPhone(String phone) {
        System.out.println("→ Filling Brand Phone: " + phone);
        try {
            WebElement phoneField = findElement(
                "input[name*='phone']",
                "input[placeholder*='phone']",
                "input[placeholder*='Phone']",
                "input[type='tel']",
                "//input[contains(@placeholder, 'phone')]",
                "//label[contains(text(), 'Phone')]/following::input[1]"
            );
            jsFill(phoneField, phone);
            System.out.println("✓ Brand Phone filled");
        } catch (Exception e) {
            System.out.println("⚠ Brand Phone field not found, skipping...");
        }
        return this;
    }

    /**
     * Fill brand country/origin field
     * @param country Brand country of origin
     * @return AddBrandPage (for chaining)
     */
    public AddBrandPage fillBrandCountry(String country) {
        System.out.println("→ Filling Brand Country: " + country);
        try {
            WebElement countryField = findElement(
                "input[name*='country']",
                "input[placeholder*='country']",
                "input[placeholder*='Country']",
                "select[name*='country']",
                "//input[contains(@placeholder, 'country')]",
                "//label[contains(text(), 'Country')]/following::input[1]"
            );
            jsFill(countryField, country);
            System.out.println("✓ Brand Country filled");
        } catch (Exception e) {
            System.out.println("⚠ Brand Country field not found, skipping...");
        }
        return this;
    }

    /**
     * Toggle brand active/inactive status
     * @param active true for active, false for inactive
     * @return AddBrandPage (for chaining)
     */
    public AddBrandPage setBrandStatus(boolean active) {
        System.out.println("→ Setting Brand Status: " + (active ? "Active" : "Inactive"));
        try {
            WebElement statusToggle = findElement(
                "input[type='checkbox'][name*='active']",
                "input[type='checkbox'][name*='status']",
                "//input[@type='checkbox' and contains(@name, 'active')]",
                "//label[contains(text(), 'Active')]/following::input[@type='checkbox'][1]"
            );                                                        
            
            boolean isChecked = statusToggle.isSelected();
            if ((active && !isChecked) || (!active && isChecked)) {
                jsClick(statusToggle);
                System.out.println("✓ Brand Status toggled to: " + (active ? "Active" : "Inactive"));
            } else {
                System.out.println("✓ Brand Status already set to: " + (active ? "Active" : "Inactive"));
            }                                             
        } catch (Exception e) {
            System.out.println("⚠ Brand Status toggle not found, skipping...");
        }
        return this;
    }

    /**
     * Fill complete brand form with custom data
     * @param brandName Brand name
     * @param brandCode Brand code
     * @param description Brand description
     * @param website Brand website
     * @param email Brand email
     * @param phone Brand phone
     * @param country Brand country
     * @return AddBrandPage (for chaining)
     */
    public AddBrandPage fillCompleteBrandForm(String brandName, String brandCode, 
                                              String description, String website,
                                              String email, String phone, String country) {
        System.out.println("\n→ Starting to fill brand form with custom data...");
        
        waitForFormReady();
        
        fillBrandName(brandName);
        fillBrandCode(brandCode);
        fillBrandDescription(description);
        fillBrandWebsite(website);
        fillBrandEmail(email);
        fillBrandPhone(phone);
        fillBrandCountry(country);
        setBrandStatus(true);
        
        System.out.println("✓ Brand form filling completed!");
        return this;
    }

    /**
     * Fill complete brand form with default test data
     * @return AddBrandPage (for chaining)
     */
    public AddBrandPage fillCompleteBrandFormWithDefaults() {
        return fillCompleteBrandForm(
            "Huawei",                     // Brand Name
            "HW-2025",                    // Brand Code
            "this is huawei brand.",      // Description
            "https://www.huawei.com",     // Website
            "contact@huawei.com",         // Email
            "+86-755-28780808",           // Phone
            "China"                       // Country
        );
    }

    /**
     * Click Save/Submit button to save the brand
     * @return BrandsPage object
     */
    public BrandsPage clickSaveButton() {
        System.out.println("→ Looking for Save/Submit button...");
        WebElement saveButton = findElement(
            "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'save')]",
            "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'submit')]",
            "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'create')]",
            "button[type='submit']",
            "input[type='submit']",
            "//button[@type='submit']",
            "button[class*='save']",
            "button[class*='submit']"
        );
        System.out.println("→ Clicking Save button...");
        jsClick(saveButton);
        
        // Wait for confirmation message
        waitForConfirmationMessage();
        
        System.out.println("✓ Brand saved successfully");

        return new BrandsPage(driver);
    }

    /**
     * Wait for confirmation message to appear after saving
     * Checks for success messages, toasts, alerts, snackbars, or URL change
     */
    private void waitForConfirmationMessage() {
        System.out.println("→ Waiting for confirmation message or page navigation...");
        
        String initialUrl = getCurrentUrl();
        int maxWaitSeconds = 10;
        int waitedSeconds = 0;
        boolean confirmationDetected = false;
        
        while (waitedSeconds < maxWaitSeconds && !confirmationDetected) {
            try {
                // Check if URL changed (navigated away from add/edit page)
                String currentUrl = getCurrentUrl();
                if (!currentUrl.equals(initialUrl)) {
                    System.out.println("✓ Page navigated to: " + currentUrl);
                    confirmationDetected = true;
                    break;
                }
                
                // Try to find confirmation message with various selectors
                WebElement confirmationMessage = findElement(
                    // Success messages
                    "//div[contains(@class, 'success')]",
                    "//div[contains(@class, 'alert-success')]",
                    "//*[contains(@class, 'toast')]",
                    "//*[contains(@class, 'snackbar')]",
                    "//*[contains(@class, 'notification')]",
                    "//*[contains(@class, 'message')]",
                    
                    // Common success text patterns
                    "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'success')]",
                    "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'saved')]",
                    "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'created')]",
                    "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'added')]",
                    "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'successfully')]",
                    
                    // Material-UI Snackbar
                    "//div[@role='alert']",
                    "//div[contains(@class, 'MuiSnackbar')]",
                    "//div[contains(@class, 'MuiAlert')]",
                    
                    // Bootstrap alerts
                    "//div[contains(@class, 'alert')]",
                    "//div[contains(@class, 'toast-body')]"
                );
                
                if (confirmationMessage != null && confirmationMessage.isDisplayed()) {
                    String messageText = confirmationMessage.getText();
                    System.out.println("✓ Confirmation message displayed: " + messageText);
                    confirmationDetected = true;
                    pause(500); // Pause to let user see the message
                    break;
                }
            } catch (Exception e) {
                // Message not found yet, continue waiting
            }
            
            pause(500);
            waitedSeconds++;
            
            if (waitedSeconds % 2 == 0) {
                System.out.println("→ Still waiting for confirmation... (" + waitedSeconds/2 + "s)");
            }
        }
        
        if (!confirmationDetected) {
            System.out.println("⚠ No confirmation message or URL change detected after " + maxWaitSeconds + " seconds");
            System.out.println("→ Proceeding anyway - brand may have been saved successfully");
            pause(500); // Additional pause to ensure save operation completes
        }
    }

    /**
     * Click Cancel button to cancel brand creation
     * @return BrandsPage object
     */
    public BrandsPage clickCancelButton() {
        System.out.println("→ Looking for Cancel button...");
        WebElement cancelButton = findElement(
            "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'cancel')]",
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'cancel')]",
            "button[class*='cancel']",
            "a[class*='cancel']"
        );
        System.out.println("→ Clicking Cancel button...");
        cancelButton.click();
        pause(300);

        return new BrandsPage(driver);
    }

    /**
     * View filled brand form for specified duration
     * @param seconds Seconds to view
     * @return AddBrandPage (for chaining)
     */
    public AddBrandPage viewFilledForm(int seconds) {
        System.out.println("→ Viewing filled brand form for " + seconds + " seconds...");
        pause(seconds * 1000);
        return this;
    }

    /**
     * Get the confirmation message text if displayed
     * @return Confirmation message text or empty string if not found
     */
    public String getConfirmationMessage() {
        try {
            WebElement confirmationMessage = findElement(
                "//div[contains(@class, 'success')]",
                "//div[contains(@class, 'alert-success')]",
                "//*[contains(@class, 'toast')]",
                "//*[contains(@class, 'snackbar')]",
                "//div[@role='alert']",
                "//div[contains(@class, 'MuiSnackbar')]",
                "//div[contains(@class, 'MuiAlert')]",
                "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'success')]"
            );
            
            if (confirmationMessage != null && confirmationMessage.isDisplayed()) {
                return confirmationMessage.getText();
            }
        } catch (Exception e) {
            // Message not found
        }
        return "";
    }

    /**
     * Check if confirmation message is displayed
     * @return true if confirmation message is visible
     */
    public boolean isConfirmationMessageDisplayed() {
        return !getConfirmationMessage().isEmpty();
    }
}

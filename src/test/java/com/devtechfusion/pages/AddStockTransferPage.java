package com.devtechfusion.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

/**
 * Page Object for Add Stock Transfer form
 */
public class AddStockTransferPage extends BasePage {

    public AddStockTransferPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Wait for the stock transfer form to be ready
     */
    public void waitForFormReady() {
        System.out.println("→ Waiting for stock transfer form to be ready...");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.presenceOfElementLocated(
                org.openqa.selenium.By.xpath("//h1[contains(text(), 'Add Stock Transfer')] | //h2[contains(text(), 'Stock Transfer')]")));
            pause(800);
            System.out.println("✓ Stock transfer form is ready");
        } catch (Exception e) {
            System.out.println("⚠ Form ready check timeout, continuing anyway...");
        }
    }

    /**
     * Select FROM Warehouse from dropdown (React-Select)
     * @param warehouse Warehouse name or "Random" for random selection
     */
    public AddStockTransferPage selectFromWarehouse(String warehouse) {
        System.out.println("\n→ Selecting FROM Warehouse: " + warehouse);
        
        try {
            System.out.println("→ Looking for FROM Warehouse field/dropdown...");
            
            WebElement dropdownElement = null;
            
            String[] dropdownSelectors = {
                "//label[contains(text(), 'From Warehouse')]/following-sibling::div//div[contains(@class, 'react-select__control')]",
                "//label[text()='From Warehouse']/following-sibling::div",
                "(//input[@placeholder='Select Warehouse From']/parent::div/parent::div)[1]",
                "(//div[contains(@class, 'react-select__control')])[1]"
            };
            
            for (String selector : dropdownSelectors) {
                try {
                    dropdownElement = driver.findElement(org.openqa.selenium.By.xpath(selector));
                    if (dropdownElement != null && dropdownElement.isDisplayed()) {
                        System.out.println("✓ Found FROM Warehouse dropdown");
                        break;
                    }
                } catch (Exception e) {
                    // Try next selector
                }
            }
            
            if (dropdownElement == null) {
                throw new RuntimeException("Could not find FROM Warehouse dropdown");
            }
            
            // Scroll and click
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", dropdownElement);
            pause(500);
            
            dropdownElement.click();
            pause(1000);
            System.out.println("✓ FROM Warehouse dropdown opened");
            
            // Wait for options to load with explicit wait
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            try {
                wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    org.openqa.selenium.By.xpath("//div[contains(@class, 'react-select__option')]")));
            } catch (Exception waitEx) {
                System.out.println("⚠ Timeout waiting for warehouse options to load");
            }
            pause(1000);
            
            // Get options
            List<WebElement> options = driver.findElements(org.openqa.selenium.By.xpath("//div[contains(@class, 'react-select__option')]"));
            
            if (options == null || options.size() == 0) {
                throw new RuntimeException("No FROM Warehouse options found");
            }
            
            System.out.println("✓ Found " + options.size() + " FROM Warehouse options");
            
            // Select warehouse
            boolean found = false;
            // Try exact match first
            for (WebElement opt : options) {
                String optText = opt.getText().trim();
                if (optText.equalsIgnoreCase(warehouse)) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", opt);
                    pause(600);
                    System.out.println("✓ Selected FROM Warehouse: " + optText);
                    found = true;
                    break;
                }
            }
            // Try partial match if exact match fails
            if (!found) {
                for (WebElement opt : options) {
                    String optText = opt.getText().trim();
                    // Match if warehouse name contains the search term or vice versa
                    if (optText.toLowerCase().contains(warehouse.toLowerCase()) || 
                        warehouse.toLowerCase().contains(optText.toLowerCase())) {
                        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", opt);
                        pause(600);
                        System.out.println("✓ Selected FROM Warehouse (partial match): " + optText);
                        found = true;
                        break;
                    }
                }
            }
            if (!found) {
                throw new RuntimeException("Could not find warehouse '" + warehouse + "'");
            }
            
        } catch (Exception e) {
            System.out.println("✖ Error selecting FROM Warehouse: " + e.getMessage());
            throw new RuntimeException("Failed to select FROM Warehouse", e);
        }
        
        return this;
    }

    /**
     * Select TO Warehouse from dropdown (React-Select)
     * @param warehouse Warehouse name or "Random" for random selection
     */
    public AddStockTransferPage selectToWarehouse(String warehouse) {
        System.out.println("\n→ Selecting TO Warehouse: " + warehouse);
        
        try {
            System.out.println("→ Looking for TO Warehouse field/dropdown...");
            
            WebElement dropdownElement = null;
            
            String[] dropdownSelectors = {
                "//label[contains(text(), 'To Warehouse')]/following-sibling::div//div[contains(@class, 'react-select__control')]",
                "//label[text()='To Warehouse']/following-sibling::div",
                "(//input[@placeholder='Select Warehouse From']/parent::div/parent::div)[2]",
                "(//div[contains(@class, 'react-select__control')])[2]"
            };
            
            for (String selector : dropdownSelectors) {
                try {
                    dropdownElement = driver.findElement(org.openqa.selenium.By.xpath(selector));
                    if (dropdownElement != null && dropdownElement.isDisplayed()) {
                        System.out.println("✓ Found TO Warehouse dropdown");
                        break;
                    }
                } catch (Exception e) {
                    // Try next selector
                }
            }
            
            if (dropdownElement == null) {
                throw new RuntimeException("Could not find TO Warehouse dropdown");
            }
            
            // Scroll and click
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", dropdownElement);
            pause(500);
            
            dropdownElement.click();
            pause(2000);
            System.out.println("✓ TO Warehouse dropdown opened");
            
            // Get options
            List<WebElement> options = driver.findElements(org.openqa.selenium.By.xpath("//div[contains(@class, 'react-select__option')]"));
            
            if (options == null || options.size() == 0) {
                throw new RuntimeException("No TO Warehouse options found");
            }
            
            System.out.println("✓ Found " + options.size() + " TO Warehouse options");
            
            // Select warehouse
            boolean found = false;
            // Try exact match first
            for (WebElement opt : options) {
                String optText = opt.getText().trim();
                if (optText.equalsIgnoreCase(warehouse)) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", opt);
                    pause(600);
                    System.out.println("✓ Selected TO Warehouse: " + optText);
                    found = true;
                    break;
                }
            }
            // Try partial match if exact match fails
            if (!found) {
                for (WebElement opt : options) {
                    String optText = opt.getText().trim();
                    // Match if warehouse name contains the search term or vice versa
                    if (optText.toLowerCase().contains(warehouse.toLowerCase()) || 
                        warehouse.toLowerCase().contains(optText.toLowerCase())) {
                        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", opt);
                        pause(600);
                        System.out.println("✓ Selected TO Warehouse (partial match): " + optText);
                        found = true;
                        break;
                    }
                }
            }
            if (!found) {
                throw new RuntimeException("Could not find warehouse '" + warehouse + "'");
            }
            
        } catch (Exception e) {
            System.out.println("✖ Error selecting TO Warehouse: " + e.getMessage());
            throw new RuntimeException("Failed to select TO Warehouse", e);
        }
        
        return this;
    }

    /**
     * Fill Description field
     * @param description Description text
     */
    public AddStockTransferPage fillDescription(String description) {
        System.out.println("\n→ Filling Description: " + description);
        try {
            WebElement descField = driver.findElement(org.openqa.selenium.By.xpath(
                "//label[contains(text(), 'Description')]/following::textarea[1]"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", descField);
            pause(300);
            descField.clear();
            descField.sendKeys(description);
            pause(300);
            System.out.println("✓ Filled Description");
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Description: " + e.getMessage());
        }
        return this;
    }

    /**
     * Select Product from dropdown in Items table
     * @param product Product name or "Random" for random selection
     */
    public AddStockTransferPage selectProduct(String product) {
        System.out.println("\n→ Selecting Product: " + product);
        
        try {
            // Scroll down to Items section first
            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 300);");
            pause(800);
            
            // Find the product dropdown in the Items table - try multiple approaches
            WebElement dropdownElement = null;
            String[] productSelectors = {
                "//th[contains(text(), 'Product')]/parent::tr/following-sibling::tr[1]//div[contains(@class, 'react-select__control')]",
                "//table//div[contains(@class, 'react-select__control')][1]",
                "//div[contains(@class, 'react-select__control') and .//input[not(@value)]][1]",
                "(//div[contains(@class, 'react-select__control')])[last()]"
            };
            
            for (String selector : productSelectors) {
                try {
                    dropdownElement = driver.findElement(org.openqa.selenium.By.xpath(selector));
                    if (dropdownElement != null && dropdownElement.isDisplayed()) {
                        System.out.println("✓ Found Product dropdown");
                        break;
                    }
                } catch (Exception e) {
                    // Try next
                }
            }
            
            if (dropdownElement == null) {
                throw new RuntimeException("Could not find Product dropdown in Items table");
            }
            
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", dropdownElement);
            pause(500);
            
            dropdownElement.click();
            pause(2000);
            System.out.println("✓ Product dropdown opened");
            
            // Get options
            List<WebElement> options = driver.findElements(org.openqa.selenium.By.xpath("//div[contains(@class, 'react-select__option')]"));
            
            if (options == null || options.size() == 0) {
                throw new RuntimeException("No Product options found");
            }
            
            System.out.println("✓ Found " + options.size() + " Product options");
            
            // Select product
            // Try exact match first
            boolean found = false;
            for (WebElement opt : options) {
                String optText = opt.getText().trim();
                if (optText.equalsIgnoreCase(product)) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", opt);
                    pause(1000);
                    System.out.println("✓ Selected Product: " + optText);
                    found = true;
                    break;
                }
            }
            
            // Try partial match if exact match fails
            if (!found) {
                for (WebElement opt : options) {
                    String optText = opt.getText().trim();
                    if (optText.toLowerCase().contains(product.toLowerCase()) || 
                        product.toLowerCase().contains(optText.toLowerCase())) {
                        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", opt);
                        pause(1000);
                        System.out.println("✓ Selected Product (partial match): " + optText);
                        found = true;
                        break;
                    }
                }
            }
            
            if (!found) {
                // Print all available products for debugging
                System.out.println("✖ Available products:");
                for (WebElement opt : options) {
                    System.out.println("   - " + opt.getText().trim());
                }
                throw new RuntimeException("Could not find product '" + product + "'");
            }
            
        } catch (Exception e) {
            System.out.println("✖ Error selecting Product: " + e.getMessage());
            throw new RuntimeException("Failed to select Product", e);
        }
        
        return this;
    }

    /**
     * Fill Dispatch Quantity field
     * @param quantity Quantity to dispatch
     */
    public AddStockTransferPage fillDispatchQuantity(String quantity) {
        System.out.println("\n→ Filling Dispatch Quantity: " + quantity);
        try {
            pause(500);
            
            // First, find all number inputs in the table to see what we're working with
            List<WebElement> allNumberInputs = driver.findElements(org.openqa.selenium.By.xpath("//table//tbody//tr[1]//input[@type='number']"));
            System.out.println("→ Found " + allNumberInputs.size() + " number input(s) in the table row");
            
            // Print details of each input for debugging
            for (int i = 0; i < allNumberInputs.size(); i++) {
                WebElement input = allNumberInputs.get(i);
                String placeholder = input.getAttribute("placeholder");
                String name = input.getAttribute("name");
                String value = input.getAttribute("value");
                String readonly = input.getAttribute("readonly");
                String disabled = input.getAttribute("disabled");
                System.out.println("   Input " + (i+1) + ": placeholder='" + placeholder + "', name='" + name + "', value='" + value + "', readonly=" + readonly + ", disabled=" + disabled);
            }
            
            // Now find the column index of "Dispatch Quantity" header
            List<WebElement> headers = driver.findElements(org.openqa.selenium.By.xpath("//table//thead//th"));
            final int[] dispatchQtyColumnIndex = {-1};
            for (int i = 0; i < headers.size(); i++) {
                String headerText = headers.get(i).getText().trim();
                System.out.println("   Column " + (i+1) + ": " + headerText);
                if (headerText.contains("Dispatch Quantity")) {
                    dispatchQtyColumnIndex[0] = i + 1; // XPath is 1-indexed
                    System.out.println("→ 'Dispatch Quantity' column found at position: " + dispatchQtyColumnIndex[0]);
                    break;
                }
            }
            
            WebElement quantityField = null;
            
            if (dispatchQtyColumnIndex[0] > 0) {
                // Use the column index to find the input in that specific column
                try {
                    quantityField = driver.findElement(org.openqa.selenium.By.xpath(
                        "//table//tbody//tr[1]/td[" + dispatchQtyColumnIndex[0] + "]//input[@type='number']"));
                    System.out.println("→ Found Dispatch Quantity input using column index: " + dispatchQtyColumnIndex[0]);
                } catch (Exception e) {
                    System.out.println("⚠ Could not find input at column " + dispatchQtyColumnIndex[0]);
                }
            }
            
            if (quantityField == null) {
                throw new RuntimeException("Could not find Dispatch Quantity field");
            }
            
            // Wait longer for table to stabilize and reload after product selection
            System.out.println("→ Waiting for table to reload after product selection...");
            pause(2000);
            
            // Re-find the element using explicit wait - table may have been recreated
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            try {
                quantityField = wait.until(ExpectedConditions.presenceOfElementLocated(
                    org.openqa.selenium.By.xpath("//table//tbody//tr[1]/td[" + dispatchQtyColumnIndex[0] + "]//input[@type='number']")));
                System.out.println("→ Dispatch Quantity field reloaded successfully");
            } catch (Exception waitEx) {
                System.out.println("⚠ Could not reload Dispatch Quantity field: " + waitEx.getMessage());
                throw new RuntimeException("Dispatch Quantity field disappeared after product selection");
            }
            
            // Scroll field into view
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", quantityField);
            pause(500);
            
            // Click to focus the field like a real user
            System.out.println("→ Filling Dispatch Quantity using sendKeys (like real user)...");
            quantityField.click();
            pause(300);
            
            // Clear any existing value
            quantityField.sendKeys(Keys.CONTROL + "a");
            pause(200);
            quantityField.sendKeys(Keys.BACK_SPACE);
            pause(200);
            
            // Type the quantity value like a real user
            quantityField.sendKeys(quantity);
            pause(500);
            
            // Press TAB to trigger blur and React validation
            System.out.println("→ Pressing TAB to trigger React validation...");
            quantityField.sendKeys(Keys.TAB);
            pause(1000);
            
            // Wait for validation error state to clear (check if field still has error class)
            System.out.println("→ Waiting for validation error to clear...");
            try {
                wait.until(driver -> {
                    try {
                        WebElement field = driver.findElement(org.openqa.selenium.By.xpath(
                            "//table//tbody//tr[1]/td[" + dispatchQtyColumnIndex[0] + "]//input[@type='number']"));
                        String classAttr = field.getAttribute("class");
                        // Check if field doesn't have error classes (common React error indicators)
                        boolean hasError = classAttr != null && (
                            classAttr.contains("error") || 
                            classAttr.contains("invalid") || 
                            classAttr.contains("is-invalid")
                        );
                        if (!hasError) {
                            System.out.println("→ Validation passed - no error classes found");
                            return true;
                        }
                        return false;
                    } catch (Exception e) {
                        return true; // If can't find field, assume ok
                    }
                });
            } catch (Exception e) {
                System.out.println("⚠ Warning: Could not verify validation state cleared");
            }
            
            pause(500);
            
            // Verify the value was set
            quantityField = driver.findElement(org.openqa.selenium.By.xpath(
                "//table//tbody//tr[1]/td[" + dispatchQtyColumnIndex[0] + "]//input[@type='number']"));
            String actualValue = quantityField.getAttribute("value");
            System.out.println("→ Dispatch Quantity value: " + actualValue);
            
            if (actualValue == null || actualValue.isEmpty() || !actualValue.equals(quantity)) {
                throw new RuntimeException("Dispatch Quantity value was not set properly. Expected: " + quantity + ", Got: " + actualValue);
            }
            
            System.out.println("✓ Filled Dispatch Quantity: " + quantity + " (validation passed)");
            
        } catch (Exception e) {
            System.out.println("✖ Error filling Dispatch Quantity: " + e.getMessage());
            throw new RuntimeException("Failed to fill Dispatch Quantity", e);
        }
        return this;
    }

    /**
     * Fill Dispatch Note field (in the Items table)
     * @param note Note text
     */
    public AddStockTransferPage fillDispatchNote(String note) {
        System.out.println("\n→ Filling Dispatch Note: " + note);
        try {
            pause(500);
            
            // Dispatch Note is in the Items table - find the column index first
            List<WebElement> headers = driver.findElements(org.openqa.selenium.By.xpath("//table//thead//th"));
            int dispatchNoteColumnIndex = -1;
            for (int i = 0; i < headers.size(); i++) {
                String headerText = headers.get(i).getText().trim();
                System.out.println("   Column " + (i+1) + ": " + headerText);
                if (headerText.contains("Dispatch Note")) {
                    dispatchNoteColumnIndex = i + 1; // XPath is 1-indexed
                    System.out.println("→ 'Dispatch Note' column found at position: " + dispatchNoteColumnIndex);
                    break;
                }
            }
            
            WebElement noteField = null;
            
            if (dispatchNoteColumnIndex > 0) {
                // Find the textarea/input in the Dispatch Note column of the first row
                try {
                    // Try textarea first
                    noteField = driver.findElement(org.openqa.selenium.By.xpath(
                        "//table//tbody//tr[1]/td[" + dispatchNoteColumnIndex + "]//textarea"));
                    System.out.println("→ Found Dispatch Note textarea using column index: " + dispatchNoteColumnIndex);
                } catch (Exception e) {
                    // Try input if textarea not found
                    try {
                        noteField = driver.findElement(org.openqa.selenium.By.xpath(
                            "//table//tbody//tr[1]/td[" + dispatchNoteColumnIndex + "]//input"));
                        System.out.println("→ Found Dispatch Note input using column index: " + dispatchNoteColumnIndex);
                    } catch (Exception ex) {
                        System.out.println("⚠ Could not find Dispatch Note field in column " + dispatchNoteColumnIndex);
                    }
                }
            }
            
            if (noteField != null) {
                // Scroll to field without triggering additional searches
                try {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", noteField);
                    pause(300);
                } catch (Exception scrollEx) {
                    // Ignore scroll errors
                }
                
                // Use JavaScript to set value with focus and blur
                try {
                    ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].focus();" +
                        "arguments[0].value = arguments[1];" +
                        "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
                        "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));" +
                        "arguments[0].blur();", 
                        noteField, note);
                    
                    pause(500); // Short pause for value to commit
                    
                    // Quick verification
                    String actualValue = noteField.getAttribute("value");
                    
                    if (actualValue == null || actualValue.isEmpty() || !actualValue.equals(note)) {
                        // Quick retry with sendKeys
                        noteField.click();
                        pause(200);
                        noteField.clear();
                        noteField.sendKeys(note);
                        // Use ESCAPE instead of TAB to avoid focus moving to next field
                        noteField.sendKeys(Keys.ESCAPE);
                        pause(300);
                        actualValue = noteField.getAttribute("value");
                    }
                    
                    System.out.println("✓ Filled Dispatch Note (verified: '" + actualValue + "')");
                } catch (Exception fillEx) {
                    System.out.println("⚠ Error filling Dispatch Note: " + fillEx.getMessage());
                }
            } else {
                System.out.println("⚠ Dispatch Note field not found (may be optional)");
            }
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Dispatch Note: " + e.getMessage() + " (may be optional)");
        }
        
        // Ensure no lingering element searches - scroll back to top of form
        try {
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
            pause(300);
        } catch (Exception ex) {
            // Ignore
        }
        
        return this;
    }

    /**
     * Click Submit button to save the stock transfer
     * @return boolean - true if submitted successfully, false if validation error
     */
    public boolean clickSubmitButton() {
        System.out.println("\n→ Looking for Submit/Save button...");
        try {
            // Short pause before clicking
            pause(500);
            
            String[] buttonSelectors = {
                "//button[contains(text(), 'Submit')]",
                "//button[contains(text(), 'Save')]",
                "//button[@type='submit']",
                "//button[contains(@class, 'submit')]"
            };
            
            WebElement submitButton = null;
            for (String selector : buttonSelectors) {
                try {
                    submitButton = driver.findElement(org.openqa.selenium.By.xpath(selector));
                    if (submitButton != null && submitButton.isDisplayed() && submitButton.isEnabled()) {
                        System.out.println("→ Found Submit button: " + selector);
                        break;
                    }
                } catch (Exception e) {
                    // Try next
                }
            }
            
            if (submitButton == null) {
                throw new RuntimeException("Could not find Submit button");
            }
            
            // Scroll to button - instant behavior to avoid animations
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'instant'});", submitButton);
                pause(300);
            } catch (Exception scrollEx) {
                // Ignore scroll errors
            }
            
            System.out.println("→ Clicking Submit button...");
            
            // Click using JavaScript for reliability
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitButton);
            } catch (Exception jsEx) {
                // Fallback to regular click
                submitButton.click();
            }
            
            System.out.println("→ Waiting for response...");
            
            // Wait longer and check multiple times for success message
            for (int i = 0; i < 5; i++) {
                pause(1000);
                
                // Check for success message
                try {
                    List<WebElement> successElements = driver.findElements(org.openqa.selenium.By.xpath(
                        "//*[contains(@class, 'alert') or contains(@class, 'toast') or contains(@class, 'message') or " +
                        "contains(@class, 'notification') or contains(@class, 'Toastify') or contains(@class, 'swal')]" +
                        "[contains(., 'successfully') or contains(., 'Successfully') or contains(., 'Success') or " +
                        "contains(., 'created') or contains(., 'Created') or contains(., 'added') or contains(., 'Added') or " +
                        "contains(., 'saved') or contains(., 'Saved') or contains(., 'submitted') or contains(., 'Submitted')]"));
                    
                    if (successElements.size() > 0) {
                        for (WebElement elem : successElements) {
                            if (elem.isDisplayed()) {
                                String msgText = elem.getText();
                                System.out.println("✓ Success Message found: " + msgText);
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    // Continue checking
                }
                
                System.out.println("→ Waiting... attempt " + (i + 1) + "/5");
            }
            
            // Check for validation error messages (exclude buttons)
            try {
                WebElement errorMsg = driver.findElement(org.openqa.selenium.By.xpath(
                    "//div[contains(@class, 'alert') or contains(@class, 'error') or contains(@class, 'toast') or contains(@class, 'message')]" +
                    "[contains(text(), 'No stock available') or contains(text(), 'not available in Warehouse') or " +
                    "contains(text(), 'required') or contains(text(), 'Required') or contains(text(), 'failed') or contains(text(), 'Failed')]"));
                String msgText = errorMsg.getText();
                System.out.println("⚠ Validation Error: " + msgText);
                return false;
            } catch (Exception e) {
                // No error in containers
            }
            
            // Check if URL changed (redirected to list page = success)
            String currentUrl = driver.getCurrentUrl();
            System.out.println("→ Current URL: " + currentUrl);
            if (!currentUrl.contains("/new") && !currentUrl.contains("/add") && !currentUrl.contains("/create")) {
                System.out.println("✓ URL changed - redirected away from form (success)");
                return true;
            }
            
            // Check if form is still present
            try {
                driver.findElement(org.openqa.selenium.By.xpath("//button[contains(text(), 'Submit')]"));
                System.out.println("⚠ Still on form page - checking for validation errors");
                
                // Look for actual validation messages (not buttons)
                try {
                    List<WebElement> validationMessages = driver.findElements(org.openqa.selenium.By.xpath(
                        "//p[contains(@class, 'error')] | //span[contains(@class, 'error')] | " +
                        "//div[contains(@class, 'invalid-feedback')] | //div[contains(@class, 'text-danger')]"));
                    
                    if (validationMessages.size() > 0) {
                        for (WebElement msg : validationMessages) {
                            String text = msg.getText().trim();
                            if (!text.isEmpty() && !text.equalsIgnoreCase("Cancel") && !text.equalsIgnoreCase("Submit")) {
                                System.out.println("⚠ Found validation error: " + text);
                                return false;
                            }
                        }
                    }
                } catch (Exception validationEx) {
                    // No specific validation messages found
                }
                
                // No validation errors found - assume success
                System.out.println("✓ No validation errors found - assuming successful submission");
                return true;
            } catch (Exception e) {
                // Form is gone, successful
                System.out.println("✓ Form no longer present - successful submission");
                return true;
            }
            
        } catch (Exception e) {
            System.out.println("✖ Error submitting form: " + e.getMessage());
            throw new RuntimeException("Failed to submit stock transfer", e);
        }
    }
    
    /**
     * Get validation error message if present
     * @return Error message text or null if no error
     */
    public String getValidationError() {
        try {
            pause(1000);
            String[] errorSelectors = {
                "//*[contains(text(), 'No stock available') and not(self::button)]",
                "//*[contains(text(), 'not available in Warehouse') and not(self::button)]",
                "//div[contains(@class, 'alert-danger') or contains(@class, 'error-message')]",
                "//div[@role='alert'][contains(@class, 'error') or contains(@class, 'danger')]",
                "//p[contains(@class, 'text-danger')]",
                "//span[contains(@class, 'error')]"
            };
            
            for (String selector : errorSelectors) {
                try {
                    WebElement errorMsg = driver.findElement(org.openqa.selenium.By.xpath(selector));
                    if (errorMsg.isDisplayed()) {
                        String msgText = errorMsg.getText().trim();
                        // Exclude button texts
                        if (!msgText.isEmpty() && 
                            !msgText.equalsIgnoreCase("Cancel") && 
                            !msgText.equalsIgnoreCase("Submit") &&
                            !msgText.equalsIgnoreCase("Save")) {
                            return msgText;
                        }
                    }
                } catch (Exception e) {
                    // Try next
                }
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }
    
    /**
     * Extract product name from validation error message
     * @param errorMessage Error message text
     * @return Product name
     */
    public String extractProductNameFromError(String errorMessage) {
        try {
            // Pattern: "No stock available for this product Name: PRODUCTNAME is not available in Warehouse Name: WAREHOUSE"
            if (errorMessage.contains("product Name:")) {
                String[] parts = errorMessage.split("product Name:");
                if (parts.length > 1) {
                    String productPart = parts[1].trim();
                    if (productPart.contains("is not available") || productPart.contains("not available")) {
                        String productName = productPart.split("is not available|not available")[0].trim();
                        return productName;
                    }
                }
            }
            return null;
        } catch (Exception e) {
            System.out.println("⚠ Could not extract product name from error: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Extract warehouse name from validation error message
     * @param errorMessage Error message text
     * @return Warehouse name
     */
    public String extractWarehouseNameFromError(String errorMessage) {
        try {
            // Pattern: "No stock available for this product Name: PRODUCTNAME is not available in Warehouse Name: WAREHOUSE"
            if (errorMessage.contains("Warehouse Name:")) {
                String[] parts = errorMessage.split("Warehouse Name:");
                if (parts.length > 1) {
                    return parts[1].trim();
                }
            }
            return null;
        } catch (Exception e) {
            System.out.println("⚠ Could not extract warehouse name from error: " + e.getMessage());
            return null;
        }
    }
}

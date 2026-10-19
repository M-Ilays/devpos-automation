package com.devtechfusion.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.io.File;
import java.time.LocalDate;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class AddCustomerSalesPage extends BasePage {
    
    // Basic Information Section Locators
    private By customerDropdown = By.xpath("//input[@id='react-select-2-input']");
    private By warehouseAddressDropdown = By.xpath("//input[@id='react-select-3-input']");
    private By salesOrderNoField = By.xpath("//input[@name='distributorSaleOrder.salesOrderNumber']");
    private By referenceNoField = By.xpath("//input[@name='distributorSaleOrder.referenceNumber']");
    private By salesDateField = By.xpath("//input[@name='distributorSaleOrder.salesDate']");
    private By expectedShipmentDateField = By.xpath("//input[@name='distributorSaleOrder.expectedShippmentDate']");
    private By paymentTermsDropdown = By.xpath("//input[@id='react-select-4-input']");
    private By deliveryMethodDropdown = By.xpath("//input[@id='react-select-5-input']");
    private By salesPersonDropdown = By.xpath("//input[@id='react-select-6-input']");
    private By descriptionField = By.xpath("//textarea[@name='distributorSaleOrder.description']");
    private By customerNoteField = By.xpath("//textarea[@name='distributorSaleOrder.customerNote']");
    private By termsConditionsField = By.xpath("//textarea[@name='distributorSaleOrder.termsAndCondition']");
    
    // Product Section Locators
    private By priceListDropdown = By.xpath("//input[@id='react-select-7-input']");
    private By productDropdown = By.xpath("//input[@id='react-select-8-input']");
    private By quantityField = By.xpath("//input[@name='distributorSaleOrderLineItem.0.quantity']");
    private By saleRateField = By.xpath("//input[@name='distributorSaleOrderLineItem.0.saleRate']");
    private By discountField = By.xpath("//input[@name='distributorSaleOrderLineItem.0.discount']");
    private By taxField = By.xpath("//input[@name='distributorSaleOrderLineItem.0.tax']");
    private By amountField = By.xpath("//input[@name='distributorSaleOrderLineItem.0.totalAmount']");
    private By addItemButton = By.xpath("//button[contains(text(), 'Add Item')]");
    
    // Summary Section Locators
    private By shippingChargesField = By.xpath("//input[@name='distributorSaleOrder.shippingCharges']");
    private By adjustedAmountField = By.xpath("//input[@name='distributorSaleOrder.adjustedAmount']");
    private By roundOffValueField = By.xpath("//input[@name='distributorSaleOrder.roundOffValue']");
    
    // Buttons
    private By submitButton = By.xpath("//button[contains(text(), 'Submit')]");
    private By cancelButton = By.xpath("//button[contains(text(), 'Cancel')]");
    
    public AddCustomerSalesPage(WebDriver driver) {
        super(driver);
    }
    
    // Basic Information Methods
    
    public void selectCustomer(String customer) {
        System.out.println("        → Selecting Customer: " + customer);
        selectFromDropdown(customerDropdown, customer);
        System.out.println("        ✓ Selected Customer: " + customer);
    }
    
    public void selectWarehouseAddress(String address) {
        System.out.println("        → Selecting Warehouse Address: " + address);
        selectFromDropdown(warehouseAddressDropdown, address);
        System.out.println("        ✓ Selected Warehouse Address: " + address);
    }
    
    public void enterReferenceNo(String refNo) {
        System.out.println("        → Entering Reference No: " + refNo);
        fillTextField(referenceNoField, refNo);
        System.out.println("        ✓ Reference No entered: " + refNo);
    }
    
    public void enterSalesDate(String date) {
        System.out.println("        → Entering Sales Date: " + date);
        fillDateField(salesDateField, date);
        System.out.println("        ✓ Sales Date entered: " + date);
    }
    
    public void enterExpectedShipmentDate(String date) {
        System.out.println("        → Entering Expected Shipment Date: " + date);
        fillDateField(expectedShipmentDateField, date);
        System.out.println("        ✓ Expected Shipment Date entered: " + date);
    }
    
    public void selectPaymentTerms(String terms) {
        System.out.println("        → Selecting Payment Terms: " + terms);
        selectFromDropdown(paymentTermsDropdown, terms);
        System.out.println("        ✓ Selected Payment Terms: " + terms);
    }
    
    public void selectDeliveryMethod(String method) {
        System.out.println("        → Selecting Delivery Method: " + method);
        selectFromDropdown(deliveryMethodDropdown, method);
        System.out.println("        ✓ Selected Delivery Method: " + method);
    }
    
    public void selectSalesPerson(String person) {
        System.out.println("        → Selecting Sales Person: " + person);
        selectFromDropdown(salesPersonDropdown, person);
        System.out.println("        ✓ Selected Sales Person: " + person);
    }
    
    public void enterDescription(String description) {
        System.out.println("        → Entering Description: " + description);
        fillTextField(descriptionField, description);
        System.out.println("        ✓ Description entered: " + description);
    }
    
    public void enterCustomerNote(String note) {
        System.out.println("        → Entering Customer Note: " + note);
        fillTextField(customerNoteField, note);
        System.out.println("        ✓ Customer Note entered: " + note);
    }
    
    public void enterTermsConditions(String terms) {
        System.out.println("        → Entering Terms & Conditions: " + terms);
        fillTextField(termsConditionsField, terms);
        System.out.println("        ✓ Terms & Conditions entered: " + terms);
    }
    
    // Product Section Methods
    
    public void selectPriceList(String priceList) {
        System.out.println("        → Selecting Price List: " + priceList);
        selectFromDropdown(priceListDropdown, priceList);
        System.out.println("        ✓ Selected Price List: " + priceList);
    }
    
    public void selectProduct(String product) {
        System.out.println("        → Selecting Product: " + product);
        selectFromDropdown(productDropdown, product);
        System.out.println("        ✓ Selected Product: " + product);
    }
    
    public void enterQuantity(String quantity) {
        System.out.println("        → Entering Quantity: " + quantity);
        fillTextField(quantityField, quantity);
        System.out.println("        ✓ Quantity entered: " + quantity);
    }
    
    public void enterSaleRate(String rate) {
        System.out.println("        → Entering Sale Rate: " + rate);
        fillTextField(saleRateField, rate);
        System.out.println("        ✓ Sale Rate entered: " + rate);
    }
    
    public void enterDiscount(String discount) {
        System.out.println("        → Entering Discount: " + discount);
        fillTextField(discountField, discount);
        System.out.println("        ✓ Discount entered: " + discount);
    }
    
    public void enterTax(String tax) {
        System.out.println("        → Entering Tax: " + tax);
        fillTextField(taxField, tax);
        System.out.println("        ✓ Tax entered: " + tax);
    }
    
    // Summary Section Methods
    
    public void enterShippingCharges(String charges) {
        System.out.println("        → Entering Shipping Charges: " + charges);
        fillTextField(shippingChargesField, charges);
        System.out.println("        ✓ Shipping Charges entered: " + charges);
    }
    
    public void enterAdjustedAmount(String amount) {
        System.out.println("        → Entering Adjusted Amount: " + amount);
        fillTextField(adjustedAmountField, amount);
        System.out.println("        ✓ Adjusted Amount entered: " + amount);
    }
    
    public void enterRoundOffValue(String value) {
        System.out.println("        → Entering Round Off Value: " + value);
        fillTextField(roundOffValueField, value);
        System.out.println("        ✓ Round Off Value entered: " + value);
    }
    
    // Helper Methods
    
    private void selectFromDropdown(By dropdownLocator, String value) {
        if (value == null || value.trim().isEmpty() || value.equalsIgnoreCase("Random")) {
            selectRandomFromDropdown(dropdownLocator);
        } else {
            try {
                WebElement inputElement = driver.findElement(dropdownLocator);
                JavascriptExecutor js = (JavascriptExecutor) driver;
                
                // Find the react-select wrapper
                WebElement reactSelectWrapper = inputElement.findElement(By.xpath(
                    "./ancestor::div[contains(@class, 'react-select') or contains(@class, 'Select')]"
                ));
                
                // Scroll into view
                js.executeScript("arguments[0].scrollIntoView({block: 'center'});", reactSelectWrapper);
                pause(1000);
                
                System.out.println("        → Opening dropdown...");
                
                // Try multiple approaches to open the dropdown
                // Approach 1: Click the wrapper
                try {
                    js.executeScript("arguments[0].click();", reactSelectWrapper);
                    pause(1000);
                } catch (Exception e) {
                    System.out.println("        → Wrapper click failed, trying input...");
                }
                
                // Approach 2: Click the input and type some characters to trigger dropdown
                try {
                    inputElement.click();
                    pause(500);
                    inputElement.sendKeys(value.substring(0, Math.min(2, value.length())));
                    pause(1500);
                } catch (Exception e) {
                    System.out.println("        → Input interaction failed");
                }
                
                // Now find and click the option
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
                
                // Wait for options to appear
                try {
                    wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//div[contains(@class, 'select__option') or contains(@class, 'Select-option')]")
                    ));
                } catch (Exception e) {
                    System.out.println("        → Options not visible yet, continuing anyway...");
                }
                
                // Get all visible options
                List<WebElement> allOptions = driver.findElements(By.xpath(
                    "//div[contains(@class, 'select__option') or contains(@class, 'Select-option')]"
                ));
                
                System.out.println("        → Found " + allOptions.size() + " options in dropdown");
                
                boolean found = false;
                for (WebElement option : allOptions) {
                    try {
                        String optionText = option.getText().trim();
                        System.out.println("        → Checking option: '" + optionText + "'");
                        
                        // Normalize both strings for better matching
                        String normalizedOption = optionText.toLowerCase()
                            .replaceAll("\\s+", "")  // Remove all spaces
                            .replaceAll("[()\\[\\]]", "");  // Remove parentheses and brackets
                        
                        String normalizedValue = value.toLowerCase()
                            .replaceAll("\\s+", "")
                            .replaceAll("[()\\[\\]]", "");
                        
                        // Try multiple matching strategies
                        if (normalizedOption.equals(normalizedValue) ||
                            normalizedOption.contains(normalizedValue) ||
                            normalizedValue.contains(normalizedOption) ||
                            optionText.equalsIgnoreCase(value) ||
                            areNamesSimilar(optionText, value)) {
                            
                            System.out.println("        → Matched! Clicking: " + optionText);
                            
                            // Scroll option into view first
                            js.executeScript("arguments[0].scrollIntoView({block: 'nearest'});", option);
                            pause(300);
                            
                            // Click using JavaScript
                            js.executeScript("arguments[0].click();", option);
                            pause(1500);
                            
                            System.out.println("        ✓ Selected from menu: " + optionText);
                            found = true;
                            break;
                        }
                    } catch (Exception e) {
                        System.out.println("        → Error checking option: " + e.getMessage());
                    }
                }
                
                if (!found) {
                    System.out.println("        ⚠ No matching option found for: " + value);
                }
                
            } catch (Exception e) {
                System.out.println("        ✗ Failed: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
    
    // Helper method to check if two names are similar (handles typos like Asad vs Saad)
    private boolean areNamesSimilar(String name1, String name2) {
        String[] words1 = name1.toLowerCase().split("\\s+");
        String[] words2 = name2.toLowerCase().split("\\s+");
        
        // Count matching words
        int matchCount = 0;
        for (String word1 : words1) {
            for (String word2 : words2) {
                if (word1.equals(word2) || isSimilarWord(word1, word2)) {
                    matchCount++;
                    break;
                }
            }
        }
        
        // If more than 50% words match, consider similar
        return matchCount >= Math.max(words1.length, words2.length) / 2.0;
    }
    
    // Check if two words are similar (edit distance of 1 or 2)
    private boolean isSimilarWord(String word1, String word2) {
        if (Math.abs(word1.length() - word2.length()) > 2) {
            return false;
        }
        
        int differences = 0;
        int minLen = Math.min(word1.length(), word2.length());
        
        for (int i = 0; i < minLen; i++) {
            if (word1.charAt(i) != word2.charAt(i)) {
                differences++;
            }
        }
        
        differences += Math.abs(word1.length() - word2.length());
        return differences <= 2;  // Allow up to 2 character differences
    }
    
    private void selectRandomFromDropdown(By dropdownLocator) {
        WebElement dropdown = driver.findElement(dropdownLocator);
        dropdown.click();
        pause(1000);
        dropdown.sendKeys(Keys.ARROW_DOWN);
        pause(1000);
        dropdown.sendKeys(Keys.ENTER);
        pause(1000);
    }
    
    private void fillTextField(By fieldLocator, String value) {
        if (value != null && !value.trim().isEmpty()) {
            WebElement field = driver.findElement(fieldLocator);
            enhancedFill(field, value);
            pause(1000);
        }
    }
    
    private void fillDateField(By fieldLocator, String dateValue) {
        if (dateValue != null && !dateValue.trim().isEmpty()) {
            try {
                WebElement dateField = driver.findElement(fieldLocator);
                JavascriptExecutor js = (JavascriptExecutor) driver;
                
                // Handle different date formats
                String formattedDate;
                if (dateValue.equalsIgnoreCase("Today") || dateValue.equalsIgnoreCase("Current Date")) {
                    formattedDate = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
                } else if (dateValue.contains("Next to Current Date") || dateValue.contains("Next")) {
                    formattedDate = LocalDate.now().plusDays(7).format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
                } else {
                    formattedDate = dateValue;
                }
                
                System.out.println("        → Date to select: " + formattedDate);
                
                // Parse the date
                LocalDate targetDate = LocalDate.parse(formattedDate, DateTimeFormatter.ofPattern("MM/dd/yyyy"));
                int targetDay = targetDate.getDayOfMonth();
                
                // Scroll into view
                js.executeScript("arguments[0].scrollIntoView({block: 'center'});", dateField);
                pause(500);
                
                // Find and click the calendar icon/button
                // The calendar icon appears as a button with SVG next to the input field
                WebElement calendarButton = null;
                boolean calendarOpened = false;
                
                try {
                    // Get the date field's ID to use in XPath
                    String dateFieldId = dateField.getAttribute("id");
                    System.out.println("        → Date field ID: " + dateFieldId);
                    
                    // Try to find calendar button using multiple strategies
                    // Strategy 1: Direct sibling button (most common for date pickers)
                    try {
                        WebElement parentDiv = dateField.findElement(By.xpath("./parent::div"));
                        List<WebElement> buttons = parentDiv.findElements(By.tagName("button"));
                        if (!buttons.isEmpty()) {
                            calendarButton = buttons.get(0);
                            System.out.println("        → Found calendar button in parent div");
                        }
                    } catch (Exception e1) {
                        // Try Strategy 2: Following sibling
                        try {
                            calendarButton = dateField.findElement(By.xpath("./following-sibling::button"));
                            System.out.println("        → Found calendar button as following sibling");
                        } catch (Exception e2) {
                            // Try Strategy 3: Look for button anywhere in parent container
                            try {
                                calendarButton = driver.findElement(By.xpath(
                                    "//input[@id='" + dateFieldId + "']/ancestor::div[1]//button"
                                ));
                                System.out.println("        → Found calendar button in ancestor div");
                            } catch (Exception e3) {
                                System.out.println("        → No calendar button found");
                            }
                        }
                    }
                    
                    if (calendarButton != null) {
                        System.out.println("        → Clicking calendar button to open picker");
                        js.executeScript("arguments[0].click();", calendarButton);
                        pause(2500); // Wait longer for calendar animation
                        calendarOpened = true;
                    } else {
                        // Last resort: click the input field itself
                        System.out.println("        → Trying to click input field to open calendar");
                        js.executeScript("arguments[0].click();", dateField);
                        pause(2000);
                        // Check if calendar opened by looking for calendar elements
                        List<WebElement> calendarElements = driver.findElements(By.xpath(
                            "//div[contains(@class, 'calendar') or contains(@class, 'picker') or contains(@class, 'datepicker')]"
                        ));
                        calendarOpened = !calendarElements.isEmpty();
                        System.out.println("        → Calendar opened after input click: " + calendarOpened);
                    }
                } catch (Exception e) {
                    System.out.println("        → Exception in calendar button logic: " + e.getMessage());
                    calendarOpened = false;
                }
                
                // Wait for calendar picker to appear
                pause(1000);
                
                // Check if calendar actually opened
                if (!calendarOpened) {
                    System.out.println("        ⚠ Calendar did not open, attempting direct date input");
                    dateField.clear();
                    dateField.sendKeys(formattedDate);
                    dateField.sendKeys(Keys.TAB);
                    pause(500);
                    return;
                }
                
                // Find and click the target date in the calendar
                // Look for the day number in the calendar picker
                try {
                    System.out.println("        → Looking for day " + targetDay + " in calendar");
                    
                    // Try multiple XPath strategies to find calendar day cells
                    List<WebElement> dayCells = null;
                    String[] xpathPatterns = {
                        "//div[contains(@class, 'react-datepicker__day') and text()='" + targetDay + "' and not(contains(@class, 'outside-month'))]",
                        "//div[contains(@class, 'react-datepicker')]//div[contains(@class, 'day') and normalize-space(text())='" + targetDay + "']",
                        "//*[contains(@class, 'calendar')]//*[contains(@class, 'day') and text()='" + targetDay + "']",
                        "//*[contains(@class, 'date-picker')]//*[text()='" + targetDay + "' or @aria-label*='" + targetDay + "']",
                        "//td[contains(@class, 'day') and text()='" + targetDay + "']",
                        "//*[@role='gridcell' and text()='" + targetDay + "']"
                    };
                    
                    for (String xpath : xpathPatterns) {
                        try {
                            dayCells = driver.findElements(By.xpath(xpath));
                            if (!dayCells.isEmpty()) {
                                System.out.println("        → Found " + dayCells.size() + " date cells using: " + xpath.substring(0, Math.min(50, xpath.length())));
                                break;
                            }
                        } catch (Exception e) {
                            continue;
                        }
                    }
                    
                    if (dayCells == null || dayCells.isEmpty()) {
                        // Generic approach: find all day elements
                        dayCells = driver.findElements(By.xpath(
                            "//div[contains(@class, 'calendar') or contains(@class, 'picker') or contains(@class, 'date')]" +
                            "//*[contains(@class, 'day') or contains(@role, 'gridcell') or contains(@class, 'cell')]" +
                            "[not(contains(@class, 'disabled')) and not(contains(@class, 'outside'))]"
                        ));
                        System.out.println("        → Found " + dayCells.size() + " date cells using generic approach");
                    }
                    
                    boolean dateClicked = false;
                    for (WebElement dayCell : dayCells) {
                        try {
                            String dayText = dayCell.getText().trim();
                            if (dayText.equals(String.valueOf(targetDay))) {
                                System.out.println("        → Found and clicking day: " + dayText);
                                js.executeScript("arguments[0].scrollIntoView({block: 'nearest'});", dayCell);
                                pause(300);
                                js.executeScript("arguments[0].click();", dayCell);
                                pause(1500);
                                dateClicked = true;
                                System.out.println("        ✓ Date clicked successfully");
                                break;
                            }
                        } catch (Exception e) {
                            // Skip this cell
                        }
                    }
                    
                    if (!dateClicked) {
                        System.out.println("        ⚠ Could not find day " + targetDay + " in calendar, trying direct input");
                        // Fallback: try typing the date
                        dateField.click();
                        pause(300);
                        dateField.clear();
                        pause(300);
                        dateField.sendKeys(formattedDate);
                        pause(500);
                        dateField.sendKeys(Keys.TAB);
                        pause(1000);
                    }
                    
                    // Verify the value was set
                    String actualValue = (String) js.executeScript("return arguments[0].value;", dateField);
                    System.out.println("        → Date field value after selection: " + actualValue);
                    
                } catch (Exception e) {
                    System.out.println("        ⚠ Calendar picker not found, trying direct input");
                    dateField.clear();
                    dateField.sendKeys(formattedDate);
                    dateField.sendKeys(Keys.TAB);
                    pause(1000);
                }
                
            } catch (Exception e) {
                System.out.println("        ⚠ Warning: Could not fill date field - " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
    
    // Submit and Verify
    
    public void clickSubmit() {
        System.out.println("        → Clicking Submit button...");
        WebElement button = driver.findElement(submitButton);
        jsClick(button);
        System.out.println("        ✓ Submit button clicked");
        pause(3000);
    }
    
    public boolean verifySuccessMessage() {
        System.out.println("        → Verifying success message...");
        pause(3000);
        
        // VALIDATION 1: Check for error messages (text-based)
        try {
            List<WebElement> errorMessages = driver.findElements(By.xpath(
                "//*[contains(@class, 'error') or contains(@class, 'Error') or " +
                "contains(@class, 'alert') or contains(@class, 'Alert') or " +
                "contains(text(), 'required') or contains(text(), 'Required') or " +
                "contains(text(), 'invalid') or contains(text(), 'Invalid') or " +
                "contains(text(), 'Select ')]"
            ));
            
            if (!errorMessages.isEmpty()) {
                for (WebElement error : errorMessages) {
                    if (error.isDisplayed()) {
                        String errorText = error.getText().trim();
                        
                        // Exclude button texts and common false positives
                        if (errorText != null && !errorText.isEmpty() &&
                            !errorText.equalsIgnoreCase("Cancel") &&
                            !errorText.equalsIgnoreCase("Submit") &&
                            !errorText.equalsIgnoreCase("Save") &&
                            !errorText.equalsIgnoreCase("Close") &&
                            !error.getTagName().equalsIgnoreCase("button")) {
                            
                            System.out.println("        ✗ ERROR MESSAGE FOUND: " + errorText);
                            takeScreenshot("validation_error");
                            return false;
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("        → No error messages found");
        }
        
        // VALIDATION 2: Check for red borders (CSS-based validation)
        try {
            List<WebElement> fieldsWithErrors = driver.findElements(By.xpath(
                "//*[contains(@class, 'error') or contains(@class, 'Mui-error') or @aria-invalid='true']"
            ));
            
            if (!fieldsWithErrors.isEmpty()) {
                for (WebElement field : fieldsWithErrors) {
                    if (field.isDisplayed()) {
                        System.out.println("        ✗ FIELD WITH RED BORDER FOUND - validation failed");
                        takeScreenshot("red_border_error");
                        return false;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("        → No red borders detected");
        }
        
        // VALIDATION 3: Check if required fields are filled
        System.out.println("        → Checking required fields are filled...");
        boolean hasEmptyRequiredFields = checkRequiredFields();
        if (hasEmptyRequiredFields) {
            System.out.println("        ✗ EMPTY REQUIRED FIELDS DETECTED");
            takeScreenshot("empty_required_fields");
            return false;
        }
        
        // VALIDATION 4: Check if still on /add page
        String currentUrl = driver.getCurrentUrl();
        System.out.println("        → Current URL: " + currentUrl);
        
        if (currentUrl.contains("/sales/add")) {
            System.out.println("        ✗ STILL ON ADD PAGE - Form not submitted");
            takeScreenshot("still_on_add_page");
            return false;
        }
        
        // VALIDATION 5: Check for success message
        try {
            WebElement successMessage = driver.findElement(By.xpath(
                "//*[contains(@class, 'Toastify') or contains(@class, 'toast') or " +
                "contains(text(), 'successfully') or contains(text(), 'Successfully') or " +
                "contains(text(), 'created') or contains(text(), 'Created')]"
            ));
            
            if (successMessage.isDisplayed()) {
                System.out.println("        ✓ Success message displayed");
            }
        } catch (Exception e) {
            System.out.println("        → No explicit success message (may still be successful)");
        }
        
        // VALIDATION 6: URL redirect verification
        if (!currentUrl.contains("/sales/add")) {
            System.out.println("        ✓ Form submitted - redirected to: " + currentUrl);
            return true;
        }
        
        // VALIDATION 7: If we reach here, something went wrong
        System.out.println("        ✗ SUBMISSION STATUS UNCLEAR");
        takeScreenshot("unclear_status");
        return false;
    }
    
    // Helper method to check required fields
    private boolean checkRequiredFields() {
        try {
            // Check mandatory fields: Customer, Warehouse Address, Sales Date, Payment Terms, Delivery Method, Sales Person
            String[] requiredFieldXPaths = {
                "//input[@id='react-select-2-input']/..",  // Customer
                "//input[@id='react-select-3-input']/..",  // Warehouse Address
                "//input[@name='distributorSaleOrder.salesDate']",  // Sales Date
                "//input[@id='react-select-4-input']/..",  // Payment Terms
                "//input[@id='react-select-5-input']/..",  // Delivery Method
                "//input[@id='react-select-6-input']/.."   // Sales Person
            };
            
            for (String xpath : requiredFieldXPaths) {
                try {
                    WebElement field = driver.findElement(By.xpath(xpath));
                    String value = field.getAttribute("value");
                    
                    if (value == null || value.trim().isEmpty()) {
                        System.out.println("        ✗ Required field is empty: " + xpath);
                        return true;  // Has empty required fields
                    }
                } catch (Exception e) {
                    // Field not found or not accessible
                }
            }
            
            System.out.println("        ✓ All required fields appear to be filled");
            return false;  // No empty required fields
            
        } catch (Exception e) {
            System.out.println("        ⚠ Could not verify all required fields");
            return false;
        }
    }
    
    // Screenshot helper
    private void takeScreenshot(String fileName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            String timestamp = LocalDate.now().toString();
            File destination = new File("target/screenshots/" + fileName + "_" + timestamp + ".png");
            destination.getParentFile().mkdirs();
            FileHandler.copy(source, destination);
            System.out.println("        📸 Screenshot saved: " + destination.getAbsolutePath());
        } catch (Exception e) {
            System.out.println("        ⚠ Could not take screenshot: " + e.getMessage());
        }
    }
}

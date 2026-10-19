package com.devtechfusion.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

/**
 * Page Object for Add Inventory Adjustment Page
 * URL: http://119.73.109.209:8081/adjustments/add
 */
public class AddAdjustmentPage extends BasePage {

    private Random random = new Random();
    private String selectedReferenceNumber;

    public AddAdjustmentPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Wait for form to be ready
     */
    public AddAdjustmentPage waitForFormReady() {
        System.out.println("→ Waiting for adjustment form to be ready...");
        pause(500);
        scrollToTop();
        System.out.println("✓ Adjustment form is ready");
        return this;
    }

    /**
     * Helper method to select from MUI dropdown with improved reliability
     * @param dropdownSelectors Array of selectors to find the dropdown
     * @param value Value to select or "Random" for random selection
     * @param fieldName Name of the field for logging
     * @return Selected value text
     */
    private String selectFromMuiDropdown(String[] dropdownSelectors, String value, String fieldName) {
        System.out.println("\n→ Selecting " + fieldName + ": " + value);
        String selectedText = "";
        
        try {
            // Step 1: Find the dropdown
            System.out.println("→ Step 1: Looking for " + fieldName + " dropdown...");
            WebElement dropdown = null;
            
            for (String selector : dropdownSelectors) {
                try {
                    dropdown = driver.findElement(org.openqa.selenium.By.xpath(selector));
                    if (dropdown != null && dropdown.isDisplayed()) {
                        System.out.println("✓ Found dropdown with selector: " + selector);
                        break;
                    }
                } catch (Exception ex) {
                    // Continue to next selector
                }
            }
            
            if (dropdown == null) {
                throw new RuntimeException("Could not find " + fieldName + " dropdown");
            }
            
            System.out.println("✓ Found " + fieldName + " dropdown");
            
            // Step 2: Scroll into view and click the dropdown
            System.out.println("→ Step 2: Clicking dropdown to open menu...");
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", dropdown);
            pause(300);
            
            // For React-Select, use JavaScript click to avoid interception
            boolean dropdownOpened = false;
            List<WebElement> checkOptions = null;
            
            for (int attempt = 0; attempt < 3 && !dropdownOpened; attempt++) {
                try {
                    // Use JavaScript click to bypass overlay issues
                    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                        "arguments[0].click();", dropdown);
                    
                    // Wait longer for React-Select to render
                    pause(800);
                    
                    // Check if dropdown opened - look for react-select menu or options
                    checkOptions = driver.findElements(
                        org.openqa.selenium.By.xpath(
                            "//div[contains(@class, 'react-select__menu')] | " +
                            "//div[contains(@class, 'react-select__option')] | " +
                            "//ul[@role='listbox'] | " +
                            "//li[@role='option']"));
                    
                    if (checkOptions.size() > 0) {
                        dropdownOpened = true;
                        System.out.println("✓ Dropdown opened on attempt " + (attempt + 1));
                    } else {
                        System.out.println("→ Attempt " + (attempt + 1) + " failed, retrying...");
                    }
                } catch (Exception e) {
                    System.out.println("→ Exception on attempt " + (attempt + 1) + ": " + e.getMessage());
                    pause(300);
                }
            }
            
            if (!dropdownOpened) {
                System.out.println("⚠ Warning: Dropdown did not open after all attempts");
            }
            
            // Step 3: Wait for dropdown options with timeout
            System.out.println("→ Step 3: Waiting for dropdown options...");
            List<WebElement> options = null;
            
            // Try multiple selector patterns for options (React-Select specific)
            String[] optionSelectors = {
                "//div[contains(@class, 'react-select__option')]",
                "//div[contains(@class, 'react-select__menu')]//div[contains(@id, 'react-select')]",
                "//ul[@role='listbox']//li[@role='option']",
                "//li[@role='option']",
                "//li[contains(@class, 'MuiMenuItem-root')]"
            };
            
            for (int i = 0; i < 8 && (options == null || options.size() == 0); i++) {
                for (String selector : optionSelectors) {
                    options = driver.findElements(org.openqa.selenium.By.xpath(selector));
                    if (options.size() > 0) {
                        break;
                    }
                }
                if (options.size() == 0) {
                    pause(250);
                }
            }
            
            if (options.size() == 0) {
                System.out.println("⚠ No options found, retrying dropdown click...");
                jsClick(dropdown);
                pause(600);
                options = driver.findElements(org.openqa.selenium.By.xpath("//li[@role='option']"));
            }
            
            System.out.println("✓ Found " + options.size() + " options in dropdown");
            
            if (options.size() == 0) {
                throw new RuntimeException("Failed to load " + fieldName + " options after retries");
            }
            
            // Step 4: Select an option
            if (options.size() > 0) {
                if (value.equalsIgnoreCase("Random") || value.isEmpty()) {
                    int randomIndex = random.nextInt(options.size());
                    WebElement selectedOption = options.get(randomIndex);
                    selectedText = selectedOption.getText();
                    System.out.println("→ Step 4: Selecting random option: " + selectedText);
                    
                    // Scroll option into view before clicking
                    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                        "arguments[0].scrollIntoView({block: 'center'});", selectedOption);
                    pause(200);
                    
                    // Try clicking the option

                    try {
                        selectedOption.click();
                    } catch (Exception e) {
                        jsClick(selectedOption);
                    }
                    pause(400);
                    System.out.println("✓ Randomly selected " + fieldName + ": " + selectedText);
                } else {
                    System.out.println("→ Step 4: Looking for option: " + value);
                    boolean found = false;
                    
                    // First, print all available options
                    System.out.println("→ Available options:");
                    for (int i = 0; i < options.size(); i++) {
                        System.out.println("   " + (i+1) + ". [" + options.get(i).getText() + "]");
                    }
                    
                    // Try exact match first, then partial match
                    WebElement matchedOption = null;
                    String matchedText = "";
                    
                    // First pass: exact match (case insensitive)
                    for (WebElement opt : options) {
                        String optionText = opt.getText().trim();
                        if (optionText.equalsIgnoreCase(value)) {
                            matchedOption = opt;
                            matchedText = optionText;
                            System.out.println("→ Found exact match: " + matchedText);
                            break;
                        }
                    }
                    
                    // Second pass: partial match (case insensitive)
                    if (matchedOption == null) {
                        for (WebElement opt : options) {
                            String optionText = opt.getText().trim();
                            if (optionText.toLowerCase().contains(value.toLowerCase())) {
                                matchedOption = opt;
                                matchedText = optionText;
                                System.out.println("→ Found partial match: " + matchedText);
                                break;
                            }
                        }
                    }
                    
                    if (matchedOption != null) {
                        selectedText = matchedText;
                        
                        // Scroll option into view
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                            "arguments[0].scrollIntoView({block: 'center'});", matchedOption);
                        pause(300);
                        
                        // Highlight the option for visibility
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                            "arguments[0].style.border='3px solid red'", matchedOption);
                        pause(200);
                        
                        // Try multiple click strategies
                        boolean clicked = false;
                        for (int clickAttempt = 0; clickAttempt < 3 && !clicked; clickAttempt++) {
                            try {
                                if (clickAttempt == 0) {
                                    matchedOption.click();
                                } else if (clickAttempt == 1) {
                                    jsClick(matchedOption);
                                } else {
                                    // Force click via JavaScript
                                    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                                        "arguments[0].click();", matchedOption);
                                }
                                clicked = true;
                                pause(400);
                                System.out.println("✓ Selected " + fieldName + ": " + selectedText + " (attempt " + (clickAttempt + 1) + ")");
                            } catch (Exception e) {
                                System.out.println("→ Click attempt " + (clickAttempt + 1) + " failed: " + e.getMessage());
                                pause(200);
                            }
                        }
                        
                        if (!clicked) {
                            throw new RuntimeException("Could not click option '" + value + "' after multiple attempts");
                        }
                        found = true;
                    }
                    
                    if (!found) {
                        throw new RuntimeException("Could not find option '" + value + "' in " + fieldName + " dropdown. Available options: " + 
                            options.stream().map(o -> o.getText()).reduce((a, b) -> a + ", " + b).orElse("none"));
                    }
                }
            } else {
                System.out.println("⚠ No options available for " + fieldName);
            }
            
            // Close dropdown if still open by pressing Escape
            try {
                driver.findElement(org.openqa.selenium.By.tagName("body"))
                    .sendKeys(org.openqa.selenium.Keys.ESCAPE);
                pause(200);
            } catch (Exception e) {
                // Ignore
            }
            
        } catch (Exception e) {
            System.out.println("❌ ERROR: Could not select " + fieldName + ": " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to select " + fieldName, e);
        }
        
        return selectedText;
    }

    /**
     * Select Mode of Adjustment from dropdown (React-Select)
     * @param mode Mode value (e.g., "Stock In", "Stock Out")
     */
    public AddAdjustmentPage selectModeOfAdjustment(String mode) {
        System.out.println("\n→ Selecting Mode of Adjustment: " + mode);
        
        try {
            // Find the react-select input element (first one on the form for Mode field)
            // Don't use hardcoded IDs as they change after first use
            WebElement selectInput = findElement(
                "(//div[contains(@class, 'react-select__control')])[1]//input",
                "(//input[contains(@id, 'react-select')])[1]",
                "//div[contains(@class, 'react-select__control')]//input"
            );
            
            System.out.println("✓ Found react-select input");
            
            // Scroll into view
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", selectInput);
            pause(300);
            
            // Click the input to open dropdown
            selectInput.click();
            pause(800);
            
            // Wait for options to appear
            System.out.println("→ Waiting for options...");
            List<WebElement> options = null;
            for (int i = 0; i < 10 && (options == null || options.size() == 0); i++) {
                options = driver.findElements(
                    org.openqa.selenium.By.xpath("//div[contains(@class, 'react-select__option')]"));
                if (options.size() == 0) {
                    pause(200);
                }
            }
            
            System.out.println("✓ Found " + options.size() + " options");
            
            if (options.size() == 0) {
                throw new RuntimeException("No options found in Mode of Adjustment dropdown");
            }
            
            // Print all options
            System.out.println("→ Available options:");
            for (int i = 0; i < options.size(); i++) {
                System.out.println("   " + (i+1) + ". [" + options.get(i).getText() + "]");
            }
            
            // Select the option
            String selectedText = "";
            boolean found = false;
            
            if (mode.equalsIgnoreCase("Random") || mode.isEmpty()) {
                // Select random option
                int randomIndex = random.nextInt(options.size());
                WebElement selectedOption = options.get(randomIndex);
                selectedText = selectedOption.getText();
                System.out.println("→ Selecting random: " + selectedText);
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", selectedOption);
                pause(400);
                System.out.println("✓ Selected: " + selectedText);
            } else {
                // Find and select specific option
                for (WebElement opt : options) {
                    String optText = opt.getText().trim();
                    if (optText.equalsIgnoreCase(mode) || optText.toLowerCase().contains(mode.toLowerCase())) {
                        selectedText = optText;
                        System.out.println("→ Found match: " + selectedText);
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                            "arguments[0].click();", opt);
                        pause(400);
                        System.out.println("✓ Selected: " + selectedText);
                        found = true;
                        break;
                    }
                }
                
                if (!found) {
                    throw new RuntimeException("Could not find option '" + mode + "' in dropdown");
                }
            }
            
        } catch (Exception e) {
            System.out.println("✖ Error selecting Mode of Adjustment: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to select Mode of Adjustment", e);
        }
        
        return this;
    }

    /**
     * Fill Date field - clicks calendar icon to show calendar and selects today's date
     * @param date Date string in mm/dd/yyyy format, or null for today
     */
    public AddAdjustmentPage fillDate(String date) {
        System.out.println("\n→ Selecting Date from calendar...");
        try {
            // Wait for form to stabilize after mode selection
            pause(1000);
            
            // Parse the date or use today
            LocalDate targetDate;
            if (date == null || date.isEmpty()) {
                targetDate = LocalDate.now();
                System.out.println("→ Using today's date: " + targetDate);
            } else {
                try {
                    targetDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("MM/dd/yyyy"));
                    System.out.println("→ Using specified date: " + targetDate);
                } catch (Exception e) {
                    targetDate = LocalDate.now();
                    System.out.println("→ Date parse failed, using today: " + targetDate);
                }
            }
            
            // Step 1: Find the date input field or its container
            System.out.println("→ Step 1: Looking for date field...");
            WebElement dateField = null;
            String[] fieldSelectors = {
                "//input[@name='stockUpdateDate']",
                "//input[@type='date']",
                "//label[text()='Date' or contains(text(),'Date')]/following-sibling::div//input"
            };
            
            for (String selector : fieldSelectors) {
                try {
                    dateField = driver.findElement(org.openqa.selenium.By.xpath(selector));
                    if (dateField != null && dateField.isDisplayed()) {
                        System.out.println("✓ Found date field");
                        break;
                    }
                } catch (Exception ex) {
                    // Continue
                }
            }
            
            if (dateField == null) {
                throw new RuntimeException("Could not find date field");
            }
            
            // Scroll into view
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", dateField);
            pause(500);
            
            // Step 2: Click the calendar picker icon to open the calendar
            System.out.println("→ Step 2: Clicking calendar picker icon to open calendar...");
            
            // Use showPicker() API to programmatically open the date picker
            Boolean pickerOpened = (Boolean) ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "try {" +
                "  const input = arguments[0];" +
                "  if (input.showPicker) {" +
                "    input.showPicker();" +
                "    console.log('Calendar opened via showPicker()');" +
                "    return true;" +
                "  }" +
                "  return false;" +
                "} catch(e) {" +
                "  console.log('showPicker() failed:', e);" +
                "  return false;" +
                "}",
                dateField);
            
            if (pickerOpened) {
                System.out.println("✓ Calendar picker opened successfully!");
            } else {
                // Fallback: Click on the calendar icon using Actions
                System.out.println("→ Fallback: Using Actions to click calendar icon...");
                org.openqa.selenium.interactions.Actions actions = new org.openqa.selenium.interactions.Actions(driver);
                
                // Focus the field first
                actions.moveToElement(dateField).click().perform();
                pause(500);
                
                // For HTML5 date inputs, send SPACE key to open picker
                dateField.sendKeys(org.openqa.selenium.Keys.SPACE);
                System.out.println("✓ Sent SPACE key to open calendar picker");
            }
            
            pause(3000); // Wait for native calendar picker to appear
            System.out.println("✓ Calendar should now be displayed");
            
            // Step 3: Navigate and select date in the native calendar using keyboard
            System.out.println("→ Step 3: Selecting date from calendar...");
            
            if (targetDate.equals(LocalDate.now())) {
                // For today's date, just press ENTER to select current date
                System.out.println("→ Selecting today's date - pressing ENTER...");
                dateField.sendKeys(org.openqa.selenium.Keys.ENTER);
                pause(500);
                System.out.println("✓ Today's date selected from calendar!");
            } else {
                // For other dates, we need to type the date
                // Clear any existing value first
                dateField.sendKeys(org.openqa.selenium.Keys.CONTROL + "a");
                dateField.sendKeys(org.openqa.selenium.Keys.DELETE);
                pause(300);
                
                // Type the date in MM/dd/yyyy format
                String dateStr = targetDate.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
                System.out.println("→ Typing date in calendar: " + dateStr);
                dateField.sendKeys(dateStr);
                pause(500);
                
                // Press ENTER to confirm
                dateField.sendKeys(org.openqa.selenium.Keys.ENTER);
                pause(500);
                System.out.println("✓ Date selected from calendar: " + dateStr);
            }
            
            // Verify the date was set correctly
            String setValue = dateField.getAttribute("value");
            System.out.println("✓ Date field value after selection: " + setValue);
            System.out.println("✓ Date selection complete!");
            
        } catch (Exception e) {
            System.out.println("⚠ Error selecting date: " + e.getMessage());
            e.printStackTrace();
        }
        return this;
    }

    /**
     * Select Warehouse (TO field) from dropdown (React-Select)
     * @param warehouse Warehouse name or "Random" for random selection
     */
    public AddAdjustmentPage selectWarehouse(String warehouse) {
        System.out.println("\n→ Selecting Warehouse (TO): " + warehouse);
        
        try {
            // First, take a screenshot of page source for debugging
            System.out.println("→ Looking for TO field/dropdown...");
            
            // Try multiple approaches to find and click the dropdown
            WebElement dropdownElement = null;
            boolean clicked = false;
            
            // Approach 1: Find by label "TO" and click the control next to it
            String[] dropdownSelectors = {
                "//label[contains(text(), 'TO')]/following-sibling::div//div[contains(@class, 'react-select__control')]",
                "//label[text()='TO']/following-sibling::div",
                "//label[contains(text(), 'TO')]/parent::div//div[contains(@class, 'select')]",
                "(//div[contains(@class, 'react-select__control')])[position()=2]",
                "//input[@placeholder='Select Warehouse To']/parent::div/parent::div"
            };
            
            for (String selector : dropdownSelectors) {
                try {
                    dropdownElement = driver.findElement(org.openqa.selenium.By.xpath(selector));
                    if (dropdownElement != null && dropdownElement.isDisplayed()) {
                        System.out.println("✓ Found dropdown with selector: " + selector);
                        break;
                    }
                } catch (Exception e) {
                    // Try next selector
                }
            }
            
            if (dropdownElement == null) {
                throw new RuntimeException("Could not find TO/Warehouse dropdown element");
            }
            
            // Scroll into view
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", dropdownElement);
            pause(800);
            
            // Click to open dropdown - try multiple methods
            System.out.println("→ Opening dropdown menu...");
            for (int clickAttempt = 0; clickAttempt < 3 && !clicked; clickAttempt++) {
                try {
                    if (clickAttempt == 0) {
                        // Try clicking the element directly
                        dropdownElement.click();
                        System.out.println("→ Clicked dropdown (standard click)");
                    } else if (clickAttempt == 1) {
                        // Try JavaScript click
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                            "arguments[0].click();", dropdownElement);
                        System.out.println("→ Clicked dropdown (JS click)");
                    } else {
                        // Try finding and clicking input inside
                        try {
                            WebElement input = dropdownElement.findElement(org.openqa.selenium.By.tagName("input"));
                            input.click();
                            System.out.println("→ Clicked input field inside dropdown");
                        } catch (Exception e) {
                            // Continue
                        }
                    }
                    pause(2000); // Wait longer for dropdown to open
                    
                    // Check if options appeared
                    List<WebElement> testOptions = driver.findElements(
                        org.openqa.selenium.By.xpath("//div[contains(@class, 'option')] | //li[@role='option']"));
                    if (testOptions.size() > 0) {
                        clicked = true;
                        System.out.println("✓ Dropdown opened successfully");
                    }
                } catch (Exception e) {
                    System.out.println("→ Click attempt " + (clickAttempt + 1) + " had issue: " + e.getMessage());
                }
            }
            
            // Wait for options to appear
            System.out.println("→ Waiting for dropdown options...");
            List<WebElement> options = null;
            String[] optionSelectors = {
                "//div[contains(@class, 'react-select__option')]",
                "//div[contains(@class, 'react-select__menu')]//div[contains(@class, 'option')]",
                "//div[@role='listbox']//div",
                "//ul[@role='listbox']//li",
                "//li[@role='option']",
                "//div[@role='option']",
                "//*[contains(@class, 'MuiMenuItem')]",
                "//*[contains(@class, 'menu')]//div[not(contains(@class, 'menu'))]"
            };
            
            for (int wait = 0; wait < 25 && (options == null || options.size() == 0); wait++) {
                for (String optSelector : optionSelectors) {
                    try {
                        options = driver.findElements(org.openqa.selenium.By.xpath(optSelector));
                        // Filter out empty or hidden options
                        options.removeIf(opt -> {
                            try {
                                return opt.getText().trim().isEmpty() || !opt.isDisplayed();
                            } catch (Exception e) {
                                return true;
                            }
                        });
                        
                        if (options.size() > 0) {
                            System.out.println("✓ Found " + options.size() + " options with selector: " + optSelector);
                            break;
                        }
                    } catch (Exception e) {
                        // Continue
                    }
                }
                
                if (options == null || options.size() == 0) {
                    pause(400);
                }
            }
            
            if (options == null || options.size() == 0) {
                System.out.println("⚠ Could not find options - printing page source snippet...");
                try {
                    String pageSource = driver.getPageSource();
                    if (pageSource.contains("react-select")) {
                        System.out.println("→ Page contains react-select elements");
                    }
                    if (pageSource.contains("option")) {
                        System.out.println("→ Page contains 'option' text");
                    }
                } catch (Exception e) {
                    // Ignore
                }
                throw new RuntimeException("No dropdown options found after extensive wait");
            }
            
            System.out.println("✓ Found " + options.size() + " Warehouse options");
            
            // Print available options
            System.out.println("→ Available Warehouse options:");
            for (int i = 0; i < Math.min(options.size(), 10); i++) {
                try {
                    System.out.println("   " + (i+1) + ". " + options.get(i).getText());
                } catch (Exception e) {
                    System.out.println("   " + (i+1) + ". [Could not get text]");
                }
            }
            
            // Select option
            if (warehouse.equalsIgnoreCase("Random") || warehouse.isEmpty()) {
                // Select random option
                int randomIndex = random.nextInt(options.size());
                WebElement selectedOption = options.get(randomIndex);
                String selectedText = selectedOption.getText();
                System.out.println("→ Selecting random Warehouse: " + selectedText);
                
                // Click the option
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center'});", selectedOption);
                pause(300);
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", selectedOption);
                pause(600);
                System.out.println("✓ Selected Warehouse: " + selectedText);
            } else {
                // Find and select specific option
                boolean found = false;
                for (WebElement opt : options) {
                    try {
                        String optText = opt.getText().trim();
                        if (optText.equalsIgnoreCase(warehouse) || optText.toLowerCase().contains(warehouse.toLowerCase())) {
                            System.out.println("→ Found matching Warehouse: " + optText);
                            
                            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                                "arguments[0].scrollIntoView({block: 'center'});", opt);
                            pause(300);
                            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                                "arguments[0].click();", opt);
                            pause(600);
                            System.out.println("✓ Selected Warehouse: " + optText);
                            found = true;
                            break;
                        }
                    } catch (Exception e) {
                        // Continue to next option
                    }
                }
                
                if (!found) {
                    throw new RuntimeException("Could not find warehouse '" + warehouse + "' in dropdown");
                }
            }
            
        } catch (Exception e) {
            System.out.println("✖ Error selecting Warehouse: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to select Warehouse", e);
        }
        
        return this;
    }

    /**
     * Select Warehouse FROM field for Stock Out from dropdown (React-Select)
     * @param warehouse Warehouse name or "Random" for random selection
     */
    public AddAdjustmentPage selectWarehouseFrom(String warehouse) {
        System.out.println("\n→ Selecting Warehouse (FROM): " + warehouse);
        
        try {
            System.out.println("→ Looking for FROM field/dropdown...");
            
            // Try multiple approaches to find and click the FROM dropdown
            WebElement dropdownElement = null;
            boolean clicked = false;
            
            // Approach 1: Find by label "FROM" or "From" and click the control next to it
            String[] dropdownSelectors = {
                "//label[contains(text(), 'From')]/following-sibling::div//div[contains(@class, 'react-select__control')]",
                "//label[text()='From']/following-sibling::div",
                "//label[contains(text(), 'From')]/parent::div//div[contains(@class, 'select')]",
                "//input[@placeholder='Select Warehouse From']/parent::div/parent::div",
                "(//div[contains(@class, 'react-select__control')])[position()=2]"
            };
            
            for (String selector : dropdownSelectors) {
                try {
                    dropdownElement = driver.findElement(org.openqa.selenium.By.xpath(selector));
                    if (dropdownElement != null && dropdownElement.isDisplayed()) {
                        System.out.println("✓ Found FROM dropdown with selector: " + selector);
                        break;
                    }
                } catch (Exception e) {
                    // Try next selector
                }
            }
            
            if (dropdownElement == null) {
                throw new RuntimeException("Could not find FROM/Warehouse dropdown element");
            }
            
            // Scroll into view
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", dropdownElement);
            pause(800);
            
            // Click to open dropdown - try multiple methods
            System.out.println("→ Opening FROM dropdown menu...");
            for (int clickAttempt = 0; clickAttempt < 3 && !clicked; clickAttempt++) {
                try {
                    if (clickAttempt == 0) {
                        dropdownElement.click();
                        System.out.println("→ Clicked FROM dropdown (standard click)");
                    } else if (clickAttempt == 1) {
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                            "arguments[0].click();", dropdownElement);
                        System.out.println("→ Clicked FROM dropdown (JS click)");
                    } else {
                        try {
                            WebElement input = dropdownElement.findElement(org.openqa.selenium.By.tagName("input"));
                            input.click();
                            System.out.println("→ Clicked input field inside FROM dropdown");
                        } catch (Exception e) {
                            // Continue
                        }
                    }
                    pause(2000);
                    
                    // Check if options appeared
                    List<WebElement> testOptions = driver.findElements(
                        org.openqa.selenium.By.xpath("//div[contains(@class, 'option')] | //li[@role='option']"));
                    if (testOptions.size() > 0) {
                        clicked = true;
                        System.out.println("✓ FROM dropdown opened successfully");
                    }
                } catch (Exception e) {
                    System.out.println("→ Click attempt " + (clickAttempt + 1) + " had issue: " + e.getMessage());
                }
            }
            
            // Wait for options to appear
            System.out.println("→ Waiting for FROM dropdown options...");
            List<WebElement> options = null;
            String[] optionSelectors = {
                "//div[contains(@class, 'react-select__option')]",
                "//div[contains(@class, 'react-select__menu')]//div[contains(@class, 'option')]",
                "//div[@role='listbox']//div",
                "//ul[@role='listbox']//li"
            };
            
            for (int wait = 0; wait < 25 && (options == null || options.size() == 0); wait++) {
                for (String optSelector : optionSelectors) {
                    try {
                        System.out.println("→ Trying selector: " + optSelector);
                        options = driver.findElements(org.openqa.selenium.By.xpath(optSelector));
                        if (options != null && options.size() > 0) {
                            System.out.println("→ Found " + options.size() + " options with selector: " + optSelector);
                            break;
                        }
                    } catch (Exception e) {
                        // Continue
                    }
                }
                if (options == null || options.size() == 0) {
                    pause(200);
                }
            }
            
            if (options == null || options.size() == 0) {
                throw new RuntimeException("No FROM warehouse options found in dropdown");
            }
            
            System.out.println("✓ Found " + options.size() + " Warehouse FROM options");
            
            // Print first 10 options
            System.out.println("→ Available Warehouse FROM options:");
            int displayCount = Math.min(10, options.size());
            for (int i = 0; i < displayCount; i++) {
                try {
                    String optText = options.get(i).getText().trim();
                    System.out.println("   " + (i + 1) + ". " + optText);
                } catch (Exception e) {
                    // Skip
                }
            }
            if (options.size() > 10) {
                System.out.println("   ... and " + (options.size() - 10) + " more");
            }
            
            // Select warehouse - random or specific
            if (warehouse.equalsIgnoreCase("Random")) {
                int randomIndex = (int) (Math.random() * options.size());
                WebElement randomOption = options.get(randomIndex);
                String selectedWarehouse = randomOption.getText().trim();
                System.out.println("→ Selecting random Warehouse FROM: " + selectedWarehouse);
                
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block: 'center'});", randomOption);
                pause(300);
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", randomOption);
                pause(600);
                System.out.println("✓ Selected Warehouse FROM: " + selectedWarehouse);
            } else {
                // Find specific warehouse
                boolean found = false;
                for (WebElement opt : options) {
                    try {
                        String optText = opt.getText().trim();
                        if (optText.equalsIgnoreCase(warehouse)) {
                            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                                "arguments[0].scrollIntoView({block: 'center'});", opt);
                            pause(300);
                            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                                "arguments[0].click();", opt);
                            pause(600);
                            System.out.println("✓ Selected Warehouse FROM: " + optText);
                            found = true;
                            break;
                        }
                    } catch (Exception e) {
                        // Continue to next option
                    }
                }
                
                if (!found) {
                    throw new RuntimeException("Could not find warehouse '" + warehouse + "' in FROM dropdown");
                }
            }
            
        } catch (Exception e) {
            System.out.println("✖ Error selecting Warehouse FROM: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to select Warehouse FROM", e);
        }
        
        return this;
    }

    /**
     * Fill Description field
     * @param description Description text
     */
    public AddAdjustmentPage fillDescription(String description) {
        System.out.println("\n→ Filling Description: " + description);
        try {
            WebElement descField = findElement(
                "//label[contains(text(), 'Description')]/following::textarea[1]",
                "//label[contains(text(), 'Description')]/following::input[1]",
                "textarea[name*='description']",
                "input[name*='description']",
                "//textarea[contains(@placeholder, 'Description')]"
            );
            enhancedFill(descField, description);
            pause(100);
            System.out.println("✓ Filled Description");
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Description: " + e.getMessage());
        }
        return this;
    }

    /**
     * Get the Reference Number from the form
     * @return Reference number value
     */
    public String getReferenceNumber() {
        try {
            WebElement refField = findElement(
                "//label[contains(text(), 'Reference')]/following::input[1]",
                "input[name*='reference']",
                "//input[contains(@value, 'ref-')]"
            );
            selectedReferenceNumber = refField.getAttribute("value");
            System.out.println("→ Reference Number: " + selectedReferenceNumber);
            return selectedReferenceNumber;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Select Product from dropdown (React-Select)
     * @param product Product name or "Random" for random selection
     */
    public AddAdjustmentPage selectProduct(String product) {
        System.out.println("\n→ Selecting Product: " + product);
        
        try {
            // Find the react-select input element for Product
            // Don't hardcode IDs - they increment with each form load
            // Try multiple strategies to find the Product field dynamically
            WebElement selectInput = null;
            
            // Strategy 1: Find by label "Product" followed by react-select
            try {
                selectInput = findElement(
                    "//label[contains(text(), 'Product')]/following-sibling::div//div[contains(@class, 'react-select__control')]//input",
                    "//label[contains(text(), 'Product')]/..//div[contains(@class, 'react-select__control')]//input"
                );
            } catch (Exception e1) {
                // Strategy 2: Count react-selects and pick the right index
                // For Stock-In: Product is 2nd react-select (Mode, Product, Reason)
                // For Stock-Out: Product is 2nd react-select after FROM (Mode, FROM, Product, Reason)
                try {
                    java.util.List<WebElement> allReactSelects = driver.findElements(
                        org.openqa.selenium.By.xpath("//div[contains(@class, 'react-select__control')]//input"));
                    
                    // Try to find Product field by checking all react-selects
                    for (int i = 0; i < allReactSelects.size(); i++) {
                        WebElement input = allReactSelects.get(i);
                        // Check if there's a label nearby with "Product"
                        try {
                            WebElement parent = input.findElement(org.openqa.selenium.By.xpath(
                                "./ancestor::div[contains(@class, 'form-group') or contains(@class, 'field')]"));
                            String parentText = parent.getText();
                            if (parentText != null && parentText.toLowerCase().contains("product")) {
                                selectInput = input;
                                break;
                            }
                        } catch (Exception e2) {
                            continue;
                        }
                    }
                    
                    // Fallback: assume Product is 2nd or 3rd react-select based on form structure
                    if (selectInput == null && allReactSelects.size() >= 2) {
                        // Try the 2nd one (index 1) for Stock-In forms
                        selectInput = allReactSelects.get(Math.min(1, allReactSelects.size() - 1));
                    }
                } catch (Exception e2) {
                    // Strategy 3: Last resort fallback to position-based
                    selectInput = findElement(
                        "(//div[contains(@class, 'react-select__control')])[last()-1]//input",
                        "(//input[contains(@id, 'react-select')])[2]"
                    );
                }
            }
            
            if (selectInput == null) {
                throw new RuntimeException("Could not locate Product field");
            }
            
            System.out.println("✓ Found Product dropdown");
            
            // Scroll into view
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", selectInput);
            pause(300);
            
            // Click the input to open dropdown
            selectInput.click();
            pause(800);
            
            // Wait for options to appear
            System.out.println("→ Waiting for Product options...");
            List<WebElement> options = null;
            for (int i = 0; i < 10 && (options == null || options.size() == 0); i++) {
                options = driver.findElements(
                    org.openqa.selenium.By.xpath("//div[contains(@class, 'react-select__option')]"));
                if (options.size() == 0) {
                    pause(200);
                }
            }
            
            System.out.println("✓ Found " + options.size() + " Product options");
            
            if (options.size() == 0) {
                throw new RuntimeException("No options found in Product dropdown");
            }
            
            // Select the option
            if (product.equalsIgnoreCase("Random") || product.isEmpty()) {
                // Select random option
                int randomIndex = random.nextInt(options.size());
                WebElement selectedOption = options.get(randomIndex);
                String selectedText = selectedOption.getText();
                System.out.println("→ Selecting random Product: " + selectedText);
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", selectedOption);
                pause(400);
                System.out.println("✓ Selected Product: " + selectedText);
            } else {
                // Find and select specific option
                boolean found = false;
                for (WebElement opt : options) {
                    String optText = opt.getText().trim();
                    if (optText.equalsIgnoreCase(product) || optText.toLowerCase().contains(product.toLowerCase())) {
                        System.out.println("→ Found match: " + optText);
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                            "arguments[0].click();", opt);
                        pause(400);
                        System.out.println("✓ Selected Product: " + optText);
                        found = true;
                        break;
                    }
                }
                
                if (!found) {
                    throw new RuntimeException("Could not find product '" + product + "' in dropdown");
                }
            }
            
        } catch (Exception e) {
            System.out.println("✖ Error selecting Product: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to select Product", e);
        }
        
        return this;
    }

    /**
     * Fill Adjusted Quantity field
     * @param quantity Quantity value
     */
    public AddAdjustmentPage fillAdjustedQuantity(String quantity) {
        System.out.println("\n→ Filling Adjusted Quantity: " + quantity);
        try {
            WebElement qtyField = findElement(
                "//label[contains(text(), 'Adjusted Quantity')]/following::input[1]",
                "input[name*='adjustedQuantity']",
                "input[name*='adjusted']",
                "//input[contains(@placeholder, 'Adjusted')]"
            );
            enhancedFill(qtyField, quantity);
            pause(100);
            System.out.println("✓ Filled Adjusted Quantity: " + quantity);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Adjusted Quantity: " + e.getMessage());
        }
        return this;
    }

    /**
     * Select Reason from dropdown (React-Select)
     * @param reason Reason text or "Random" for random selection
     */
    public AddAdjustmentPage selectReason(String reason) {
        System.out.println("\n→ Selecting Reason: " + reason);
        
        try {
            // Find the react-select input element for Reason
            // Don't hardcode IDs - they increment with each form load
            WebElement selectInput = null;
            
            // Strategy 1: Find by label "Reason" followed by react-select
            try {
                selectInput = findElement(
                    "//label[contains(text(), 'Reason')]/following-sibling::div//div[contains(@class, 'react-select__control')]//input",
                    "//label[contains(text(), 'Reason')]/..//div[contains(@class, 'react-select__control')]//input"
                );
            } catch (Exception e1) {
                // Strategy 2: Last react-select on the page (Reason is usually last)
                try {
                    java.util.List<WebElement> allReactSelects = driver.findElements(
                        org.openqa.selenium.By.xpath("//div[contains(@class, 'react-select__control')]//input"));
                    
                    // Try to find Reason field by checking all react-selects
                    for (int i = 0; i < allReactSelects.size(); i++) {
                        WebElement input = allReactSelects.get(i);
                        // Check if there's a label nearby with "Reason"
                        try {
                            WebElement parent = input.findElement(org.openqa.selenium.By.xpath(
                                "./ancestor::div[contains(@class, 'form-group') or contains(@class, 'field')]"));
                            String parentText = parent.getText();
                            if (parentText != null && parentText.toLowerCase().contains("reason")) {
                                selectInput = input;
                                break;
                            }
                        } catch (Exception e2) {
                            continue;
                        }
                    }
                    
                    // Fallback: assume Reason is the last react-select
                    if (selectInput == null && allReactSelects.size() > 0) {
                        selectInput = allReactSelects.get(allReactSelects.size() - 1);
                    }
                } catch (Exception e2) {
                    // Strategy 3: Last resort fallback
                    selectInput = findElement(
                        "(//div[contains(@class, 'react-select__control')])[last()]//input",
                        "(//input[contains(@id, 'react-select')])[last()]"
                    );
                }
            }
            
            if (selectInput == null) {
                throw new RuntimeException("Could not locate Reason field");
            }
            
            System.out.println("✓ Found Reason react-select input");
            
            // Scroll into view
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", selectInput);
            pause(300);
            
            // Click the input to open dropdown
            selectInput.click();
            pause(800);
            
            // Wait for options to appear
            System.out.println("→ Waiting for Reason options...");
            List<WebElement> options = null;
            for (int i = 0; i < 10 && (options == null || options.size() == 0); i++) {
                options = driver.findElements(
                    org.openqa.selenium.By.xpath("//div[contains(@class, 'react-select__option')]"));
                if (options.size() == 0) {
                    pause(200);
                }
            }
            
            System.out.println("✓ Found " + options.size() + " Reason options");
            
            if (options.size() == 0) {
                throw new RuntimeException("No options found in Reason dropdown");
            }
            
            // Select the option
            if (reason.equalsIgnoreCase("Random") || reason.isEmpty()) {
                // Select random option
                int randomIndex = random.nextInt(options.size());
                WebElement selectedOption = options.get(randomIndex);
                String selectedText = selectedOption.getText();
                System.out.println("→ Selecting random Reason: " + selectedText);
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", selectedOption);
                pause(400);
                System.out.println("✓ Selected Reason: " + selectedText);
            } else {
                // Find and select specific option
                boolean found = false;
                for (WebElement opt : options) {
                    String optText = opt.getText().trim();
                    if (optText.equalsIgnoreCase(reason) || optText.toLowerCase().contains(reason.toLowerCase())) {
                        System.out.println("→ Found match: " + optText);
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                            "arguments[0].click();", opt);
                        pause(400);
                        System.out.println("✓ Selected Reason: " + optText);
                        found = true;
                        break;
                    }
                }
                
                if (!found) {
                    throw new RuntimeException("Could not find reason '" + reason + "' in dropdown");
                }
            }
            
        } catch (Exception e) {
            System.out.println("✖ Error selecting Reason: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to select Reason", e);
        }
        
        return this;
    }

    /**
     * Fill Notes/Comments field
     * @param notes Notes text
     */
    public AddAdjustmentPage fillNotesComments(String notes) {
        System.out.println("\n→ Filling Notes/Comments: " + notes);
        try {
            WebElement notesField = findElement(
                "//label[contains(text(), 'Notes')]/following::textarea[1]",
                "//label[contains(text(), 'Comments')]/following::textarea[1]",
                "textarea[name*='notes']",
                "textarea[name*='comment']",
                "//textarea[contains(@placeholder, 'Notes')]",
                "//textarea[contains(@placeholder, 'Comments')]"
            );
            enhancedFill(notesField, notes);
            pause(100);
            System.out.println("✓ Filled Notes/Comments");
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Notes/Comments: " + e.getMessage());
        }
        return this;
    }

    /**
     * Click Submit/Save button
     * @return AdjustmentsPage object
     */
    public AdjustmentsPage clickSubmitButton() {
        System.out.println("\n→ Looking for Submit/Save button...");
        
        // Save the reference number before submitting
        getReferenceNumber();
        
        WebElement submitButton = findElement(
            "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'submit')]",
            "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'save')]",
            "//button[@type='submit']",
            "button:contains('Submit')",
            "button:contains('Save')",
            "//button[contains(@class, 'MuiButton')][contains(text(), 'Submit')]",
            "//button[contains(@class, 'MuiButton')][contains(text(), 'Save')]"
        );
        System.out.println("→ Clicking Submit button...");
        jsClick(submitButton);
        pause(500);
        
        // Wait for confirmation
        waitForConfirmation();
        
        return new AdjustmentsPage(driver);
    }

    /**
     * Wait for confirmation message after submit
     */
    private void waitForConfirmation() {
        System.out.println("→ Waiting for confirmation...");
        String initialUrl = getCurrentUrl();
        int maxWait = 20; // Increased from 10 to 20
        int waited = 0;
        
        while (waited < maxWait) {
            try {
                String currentUrl = getCurrentUrl();
                if (!currentUrl.equals(initialUrl) && !currentUrl.contains("/add")) {
                    System.out.println("✓ Page navigated - adjustment saved");
                    return;
                }
                
                WebElement message = findElement(
                    "//div[contains(@class, 'success')]",
                    "//div[@role='alert']",
                    "//*[contains(text(), 'Success')]",
                    "//*[contains(text(), 'Created')]",
                    "//*[contains(text(), 'saved')]"
                );
                if (message != null && message.isDisplayed()) {
                    System.out.println("✓ Confirmation: " + message.getText());
                    pause(500);
                    return;
                }
            } catch (Exception e) {
                // Continue waiting
            }
            pause(500);
            waited++;
        }
        System.out.println("→ Proceeding after wait...");
    }

    /**
     * Get the saved reference number
     */
    public String getSavedReferenceNumber() {
        return selectedReferenceNumber;
    }
}

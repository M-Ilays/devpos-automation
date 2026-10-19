package com.devtechfusion.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object for Add Warehouse Page
 * Handles warehouse form fields and submission with dropdown support
 */
public class AddWarehousePage extends BasePage {

    public AddWarehousePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Verify add warehouse page is loaded
     * @return true if on warehouse form page
     */
    public boolean isAddWarehousePage() {
        String currentUrl = getCurrentUrl();
        return currentUrl.toLowerCase().contains("warehouse");
    }

    /**
     * Wait for warehouse form to be ready
     * @return AddWarehousePage (for chaining)
     */
    public AddWarehousePage waitForFormReady() {
        System.out.println("→ Waiting for warehouse form to be ready...");
        pause(500);
        scrollToTop();
        System.out.println("✓ Warehouse form is ready");
        return this;
    }

    /**
     * Fill Warehouse Name field
     * @param value Warehouse name
     */
    public AddWarehousePage fillWarehouseName(String value) {
        System.out.println("→ Filling Warehouse Name: " + value);
        try {
            WebElement field = findElement(
                "input[name*='name']",
                "input[placeholder*='name']",
                "input[placeholder*='Name']",
                "//label[contains(text(), 'Name')]/following::input[1]",
                "//label[contains(text(), 'Warehouse Name')]/following::input[1]"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Warehouse Name: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Warehouse Name: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Warehouse Code field
     * @param value Warehouse code
     */
    public AddWarehousePage fillWarehouseCode(String value) {
        System.out.println("→ Filling Warehouse Code: " + value);
        try {
            WebElement field = findElement(
                "input[name*='code']",
                "input[placeholder*='code']",
                "input[placeholder*='Code']",
                "//label[contains(text(), 'Code')]/following::input[1]",
                "//label[contains(text(), 'Warehouse Code')]/following::input[1]"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Warehouse Code: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Warehouse Code: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Location field
     * @param value Location
     */
    public AddWarehousePage fillLocation(String value) {
        System.out.println("→ Filling Location: " + value);
        try {
            WebElement field = findElement(
                "input[name*='location']",
                "input[placeholder*='location']",
                "input[placeholder*='Location']",
                "//label[contains(text(), 'Location')]/following::input[1]",
                "textarea[name*='location']"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Location: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Location: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Address field
     * @param value Address
     */
    public AddWarehousePage fillAddress(String value) {
        System.out.println("\n→ FILLING WAREHOUSE ADDRESS FIELD (Field #2 in form)");
        System.out.println("→ Value to fill: " + value);
        try {
            // First, let's find ALL textarea/input fields on the form to understand the structure
            System.out.println("→ Scanning form to locate address field...");
            
            WebElement field = null;
            
            // Strategy 1: Find the SECOND input/textarea field on the form (first is Warehouse Name, second is Address)
            try {
                java.util.List<WebElement> allFields = driver.findElements(org.openqa.selenium.By.xpath(
                    "(//textarea | //input[@type='text' or not(@type)])[position() <= 10]"
                ));
                
                System.out.println("→ Found " + allFields.size() + " input/textarea fields, looking for the Address field (should be 2nd)...");
                
                // Skip first field (Warehouse Name), get second field (should be Address)
                if (allFields.size() >= 2) {
                    for (int i = 0; i < Math.min(5, allFields.size()); i++) {
                        WebElement f = allFields.get(i);
                        String placeholder = f.getAttribute("placeholder");
                        String name = f.getAttribute("name");
                        System.out.println("   Field " + (i+1) + ": placeholder='" + placeholder + "', name='" + name + "'");
                        
                        // The second field that is visible and not description should be address
                        if (i == 1 && f.isDisplayed() && 
                            (name == null || !name.toLowerCase().contains("description"))) {
                            field = f;
                            System.out.println("✓ Selected field #2 as Address field");
                            break;
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("⚠ Position-based search failed: " + e.getMessage());
            }
            
            // Strategy 2: If not found, look for textarea/input with placeholder containing "address" but NOT "description"
            if (field == null) {
                System.out.println("→ Trying placeholder-based search...");
                java.util.List<WebElement> allFields = driver.findElements(org.openqa.selenium.By.xpath(
                    "//textarea | //input[@type='text' or not(@type)]"
                ));
                
                for (WebElement f : allFields) {
                    try {
                        String placeholder = f.getAttribute("placeholder");
                        String name = f.getAttribute("name");
                        String id = f.getAttribute("id");
                        
                        System.out.println("   Checking field - placeholder: " + placeholder + ", name: " + name + ", id: " + id);
                        
                        if (placeholder != null && placeholder.toLowerCase().contains("address") && !placeholder.toLowerCase().contains("description")) {
                            field = f;
                            System.out.println("✓ Found address field by placeholder: " + placeholder);
                            break;
                        }
                        if (name != null && name.toLowerCase().contains("address") && !name.toLowerCase().contains("description")) {
                            field = f;
                            System.out.println("✓ Found address field by name attribute: " + name);
                            break;
                        }
                    } catch (Exception e) {
                        // Skip problematic elements
                    }
                }
            }
            
            if (field == null) {
                throw new Exception("Could not locate Warehouse Address field after trying all strategies");
            }
            
            // Log what we found
            String foundPlaceholder = field.getAttribute("placeholder");
            String foundName = field.getAttribute("name");
            System.out.println("✓ Located Address field: placeholder='" + foundPlaceholder + "', name='" + foundName + "'");
            
            // Scroll to field and highlight it
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'}); " +
                "arguments[0].style.border='3px solid red';", field
            );
            pause(500);
            
            // Clear and fill
            System.out.println("→ Clearing field...");
            field.clear();
            pause(300);
            
            System.out.println("→ Typing value: " + value);
            field.sendKeys(value);
            pause(500);
            
            // Verify it was filled
            String filledValue = field.getAttribute("value");
            System.out.println("→ Verification - Field value after filling: '" + filledValue + "'");
            
            if (filledValue != null && filledValue.contains(value)) {
                System.out.println("✓ SUCCESS: Warehouse Address filled correctly with: " + value);
            } else {
                System.out.println("✗ WARNING: Field value doesn't match! Expected: '" + value + "', Found: '" + filledValue + "'");
            }
            
            // Remove highlight
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].style.border='';", field);
            
            pause(500);
        } catch (Exception e) {
            System.out.println("✗✗✗ FAILED to fill Warehouse Address field ✗✗✗");
            System.out.println("   Error: " + e.getMessage());
            e.printStackTrace();
        }
        return this;
    }

    /**
     * Fill City field
     * @param value City
     */
    public AddWarehousePage fillCity(String value) {
        System.out.println("→ Filling City: " + value);
        try {
            WebElement field = findElement(
                "input[name*='city']",
                "input[placeholder*='city']",
                "input[placeholder*='City']",
                "//label[contains(text(), 'City')]/following::input[1]"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled City: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill City: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill State field
     * @param value State
     */
    public AddWarehousePage fillState(String value) {
        System.out.println("→ Filling State: " + value);
        try {
            WebElement field = findElement(
                "input[name*='state']",
                "input[placeholder*='state']",
                "input[placeholder*='State']",
                "//label[contains(text(), 'State')]/following::input[1]"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled State: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill State: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Country field
     * @param value Country
     */
    public AddWarehousePage fillCountry(String value) {
        System.out.println("→ Filling Country: " + value);
        try {
            WebElement field = findElement(
                "input[name*='country']",
                "input[placeholder*='country']",
                "input[placeholder*='Country']",
                "//label[contains(text(), 'Country')]/following::input[1]"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Country: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Country: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Postal Code field
     * @param value Postal code
     */
    public AddWarehousePage fillPostalCode(String value) {
        System.out.println("→ Filling Postal Code: " + value);
        try {
            WebElement field = findElement(
                "input[name*='postal']",
                "input[name*='zip']",
                "input[placeholder*='postal']",
                "input[placeholder*='Postal']",
                "input[placeholder*='zip']",
                "//label[contains(text(), 'Postal')]/following::input[1]",
                "//label[contains(text(), 'ZIP')]/following::input[1]"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Postal Code: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Postal Code: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Phone field
     * @param value Phone number
     */
    public AddWarehousePage fillPhone(String value) {
        System.out.println("→ Filling Phone: " + value);
        try {
            WebElement field = findElement(
                "input[name*='phone']",
                "input[placeholder*='phone']",
                "input[placeholder*='Phone']",
                "input[type='tel']",
                "//label[contains(text(), 'Phone')]/following::input[1]"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Phone: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Phone: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Email field
     * @param value Email address
     */
    public AddWarehousePage fillEmail(String value) {
        System.out.println("→ Filling Email: " + value);
        try {
            WebElement field = findElement(
                "input[name*='email']",
                "input[type='email']",
                "input[placeholder*='email']",
                "input[placeholder*='Email']",
                "//label[contains(text(), 'Email')]/following::input[1]"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Email: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Email: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Manager Name / Contact Person field
     * @param value Manager name or contact person
     */
    public AddWarehousePage fillManagerName(String value) {
        System.out.println("→ Filling Manager/Contact Person: " + value);
        try {
            WebElement field = findElement(
                "//label[contains(text(), 'Contact Person')]/following::input[1]",
                "//input[@placeholder='Contact Person']",
                "//label[contains(text(), 'Manager')]/following::input[1]",
                "//input[@placeholder='Manager Name']",
                "input[name*='contact']",
                "input[placeholder*='Contact']",
                "input[name*='manager']",
                "input[placeholder*='manager']"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Manager/Contact Person: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Manager/Contact Person: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Capacity field
     * @param value Capacity
     */
    public AddWarehousePage fillCapacity(String value) {
        System.out.println("→ Filling Capacity: " + value);
        try {
            WebElement field = findElement(
                "input[name*='capacity']",
                "input[placeholder*='capacity']",
                "input[placeholder*='Capacity']",
                "//label[contains(text(), 'Capacity')]/following::input[1]"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Capacity: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Capacity: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Description field
     * @param value Description
     */
    public AddWarehousePage fillDescription(String value) {
        System.out.println("→ Filling Description: " + value);
        try {
            WebElement field = findElement(
                "textarea[name*='description']",
                "textarea[placeholder*='description']",
                "textarea[placeholder*='Description']",
                "input[name*='description']",
                "//label[contains(text(), 'Description')]/following::textarea[1]",
                "//label[contains(text(), 'Description')]/following::input[1]"
            );
            enhancedFill(field, value);
            System.out.println("✓ Filled Description: " + value);
            pause(300);
        } catch (Exception e) {
            System.out.println("⚠ Could not fill Description: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill Notes/Comments field (last textarea field on form)
     * @param value Notes or Comments
     */
    public AddWarehousePage fillNotes(String value) {
        System.out.println("\n→ FILLING NOTES/COMMENTS FIELD (Last field in form)");
        System.out.println("→ Value to fill: " + value);
        try {
            // Strategy: Find all textarea fields and get the last one (should be Notes/Comments)
            java.util.List<WebElement> allTextareas = driver.findElements(org.openqa.selenium.By.xpath("//textarea"));
            
            System.out.println("→ Found " + allTextareas.size() + " textarea fields on form");
            
            WebElement notesField = null;
            
            // Try to find by label first
            try {
                notesField = findElement(
                    "//label[contains(text(), 'Notes') or contains(text(), 'notes')]/following::textarea[1]",
                    "//label[contains(text(), 'Comments') or contains(text(), 'comments')]/following::textarea[1]",
                    "//textarea[@placeholder*='Notes']",
                    "//textarea[@placeholder*='Comments']",
                    "//textarea[contains(@placeholder, 'notes')]",
                    "//textarea[contains(@placeholder, 'comments')]"
                );
                System.out.println("✓ Found Notes field via label/placeholder");
            } catch (Exception e) {
                // If not found by label, use the last textarea (should be Notes/Comments)
                if (allTextareas.size() > 0) {
                    notesField = allTextareas.get(allTextareas.size() - 1);
                    System.out.println("✓ Using last textarea field as Notes/Comments field");
                }
            }
            
            if (notesField == null) {
                throw new Exception("Could not locate Notes/Comments field");
            }
            
            // Log field details
            String fieldName = notesField.getAttribute("name");
            String fieldPlaceholder = notesField.getAttribute("placeholder");
            System.out.println("✓ Located Notes field: placeholder='" + fieldPlaceholder + "', name='" + fieldName + "'");
            
            // Highlight field
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'}); " +
                "arguments[0].style.border='3px solid blue';", notesField
            );
            pause(500);
            
            // Clear and fill
            notesField.clear();
            pause(300);
            notesField.sendKeys(value);
            pause(500);
            
            // Verify
            String filledValue = notesField.getAttribute("value");
            System.out.println("→ Verification - Field value after filling: '" + filledValue + "'");
            
            if (filledValue != null && filledValue.contains(value)) {
                System.out.println("✓ SUCCESS: Notes/Comments filled correctly with: " + value);
            } else {
                System.out.println("⚠ WARNING: Field value doesn't match! Expected: '" + value + "', Found: '" + filledValue + "'");
            }
            
            // Remove highlight
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].style.border='';", notesField);
            
            pause(500);
        } catch (Exception e) {
            System.out.println("✗ Could not fill Notes/Comments field");
            System.out.println("   Error: " + e.getMessage());
        }
        return this;
    }

    /**
     * Select from dropdown (generic method for any dropdown field)
     * @param fieldLabel Label of the dropdown field (e.g., "Type", "Status", "Country", "City", "Region")
     * @param optionValue Value to select from dropdown (use "Random" or empty for random selection)
     */
    public AddWarehousePage selectFromDropdown(String fieldLabel, String optionValue) {
        // Check if random selection is requested
        boolean selectRandom = optionValue == null || optionValue.trim().isEmpty() || 
                               optionValue.equalsIgnoreCase("Random") || optionValue.equalsIgnoreCase("Any");
        
        if (selectRandom) {
            System.out.println("\n→ Randomly selecting from '" + fieldLabel + "' dropdown");
        } else {
            System.out.println("\n→ Selecting '" + optionValue + "' from '" + fieldLabel + "' dropdown");
        }
        
        try {
            // Extra wait for dependent dropdowns (City depends on Country, Region depends on City)
            if (fieldLabel.equalsIgnoreCase("City") || fieldLabel.equalsIgnoreCase("Region")) {
                System.out.println("→ Waiting for '" + fieldLabel + "' dropdown to load after previous selection...");
                pause(2000); // Extra wait for dependent dropdown to populate
            }
            
            pause(800);
            
            // Step 1: Find and click the dropdown field
            System.out.println("→ Looking for '" + fieldLabel + "' dropdown field...");
            WebElement dropdownField = findElement(
                // Look for field by label (more specific)
                "//label[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" + fieldLabel.toLowerCase() + "')]/following-sibling::div//input",
                "//label[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" + fieldLabel.toLowerCase() + "')]/following::div[1]//input",
                "//div[contains(@class, 'MuiFormControl')]//label[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" + fieldLabel.toLowerCase() + "')]/..//input",
                
                // MUI Select/Autocomplete
                "//input[@placeholder='Select " + fieldLabel + "']",
                "//input[contains(@placeholder, '" + fieldLabel + "')]",
                "//div[contains(@class, 'MuiAutocomplete-root')]//input[@role='combobox']",
                
                // React-select
                "//div[contains(@class, 'react-select__control')]",
                "//div[contains(@class, 'react-select')]//input",
                
                // Generic combobox
                "//label[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" + fieldLabel.toLowerCase() + "')]/following::input[@role='combobox'][1]",
                "//input[@role='combobox'][@aria-autocomplete='list']"
            );

            System.out.println("✓ Found '" + fieldLabel + "' dropdown field");
            
            // Clear any existing value first
            try {
                dropdownField.clear();
                pause(300);
            } catch (Exception e) {
                // Ignore if clear fails
            }
            
            // Step 2: Click to open the dropdown
            System.out.println("→ Clicking dropdown to open menu...");
            try {
                dropdownField.click();
            } catch (Exception e) {
                jsClick(dropdownField);
            }
            pause(1500);

            if (selectRandom) {
                // Random selection: get all options and pick one randomly
                System.out.println("→ Getting all available options...");
                
                // Wait a bit for dropdown to stabilize
                pause(500);
                
                java.util.List<WebElement> options = driver.findElements(org.openqa.selenium.By.xpath(
                    "//li[@role='option'] | //div[@role='option'] | " +
                    "//li[contains(@class, 'MuiAutocomplete-option')] | " +
                    "//div[contains(@class, 'react-select__option')]"
                ));
                
                if (options.isEmpty()) {
                    System.out.println("⚠ No options found, trying alternative selectors...");
                    options = driver.findElements(org.openqa.selenium.By.xpath(
                        "//*[contains(@class, 'option')] | " +
                        "//ul[@role='listbox']//li | " +
                        "//div[@role='listbox']//div"
                    ));
                }
                
                if (!options.isEmpty()) {
                    // Filter out empty or non-visible options
                    java.util.List<WebElement> visibleOptions = new java.util.ArrayList<>();
                    for (WebElement opt : options) {
                        try {
                            String optText = opt.getText().trim();
                            if (opt.isDisplayed() && !optText.isEmpty() && 
                                !optText.equalsIgnoreCase("No options") &&
                                !optText.equalsIgnoreCase("No results") &&
                                !optText.equalsIgnoreCase("Loading...")) {
                                visibleOptions.add(opt);
                            }
                        } catch (Exception e) {
                            // Skip if element is stale or not accessible
                        }
                    }
                    
                    if (!visibleOptions.isEmpty()) {
                        // Pick random option
                        java.util.Random random = new java.util.Random();
                        int randomIndex = random.nextInt(visibleOptions.size());
                        WebElement randomOption = visibleOptions.get(randomIndex);
                        String selectedValue = "";
                        
                        try {
                            selectedValue = randomOption.getText().trim();
                            System.out.println("→ Found " + visibleOptions.size() + " options, randomly selecting: " + selectedValue);
                            
                            // Try to click, retry if stale
                            int retries = 3;
                            for (int i = 0; i < retries; i++) {
                                try {
                                    randomOption.click();
                                    break; // Success
                                } catch (org.openqa.selenium.StaleElementReferenceException e) {
                                    if (i == retries - 1) throw e; // Last retry failed
                                    System.out.println("⚠ Element became stale, retrying...");
                                    pause(500);
                                    // Re-fetch options
                                    java.util.List<WebElement> freshOptions = driver.findElements(org.openqa.selenium.By.xpath(
                                        "//li[@role='option'] | //div[@role='option'] | " +
                                        "//li[contains(@class, 'MuiAutocomplete-option')] | " +
                                        "//div[contains(@class, 'react-select__option')]"
                                    ));
                                    if (randomIndex < freshOptions.size()) {
                                        randomOption = freshOptions.get(randomIndex);
                                    }
                                } catch (Exception e) {
                                    if (i == retries - 1) {
                                        jsClick(randomOption);
                                    }
                                }
                            }
                            
                            pause(1000);
                            System.out.println("✓ Randomly selected '" + selectedValue + "' from '" + fieldLabel + "' dropdown\n");
                        } catch (Exception e) {
                            System.out.println("⚠ Could not select option, error: " + e.getMessage());
                        }
                    } else {
                        System.out.println("⚠ No valid options found in dropdown (all were 'No options' or empty)");
                    }
                } else {
                    System.out.println("⚠ Could not find any dropdown options");
                }
                
            } else {
                // Specific value selection: type and select
                System.out.println("→ Typing '" + optionValue + "' to search/filter...");
                dropdownField.clear();
                dropdownField.sendKeys(optionValue);
                pause(1500);

                // Step 4: Find and click the option from dropdown list
                System.out.println("→ Looking for '" + optionValue + "' in dropdown list...");
                WebElement option = findElement(
                    // MUI Autocomplete options
                    "//li[@role='option'][contains(text(), '" + optionValue + "')]",
                    "//li[contains(@class, 'MuiAutocomplete-option')][contains(text(), '" + optionValue + "')]",
                    "//div[@role='option'][contains(text(), '" + optionValue + "')]",
                    
                    // React-select options
                    "//div[contains(@class, 'react-select__option')][contains(text(), '" + optionValue + "')]",
                    "//div[contains(@class, 'option')][contains(text(), '" + optionValue + "')]",
                    
                    // Generic option
                    "//*[@role='option'][text()='" + optionValue + "']",
                    "//*[contains(@class, 'option')][text()='" + optionValue + "']",
                    
                    // Case insensitive
                    "//*[@role='option'][contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" + optionValue.toLowerCase() + "')]"
                );

                System.out.println("✓ Found '" + optionValue + "' in dropdown list");
                
                // Click the option
                try {
                    option.click();
                } catch (Exception e) {
                    jsClick(option);
                }
                
                pause(1000);
                System.out.println("✓ Selected '" + optionValue + "' from '" + fieldLabel + "' dropdown\n");
                
                // Extra wait after selecting Country (so City can load)
                if (fieldLabel.equalsIgnoreCase("Country")) {
                    System.out.println("→ Waiting for dependent dropdowns (City, Region) to load...");
                    pause(2000);
                }
                // Extra wait after selecting City (so Region can load)
                if (fieldLabel.equalsIgnoreCase("City")) {
                    System.out.println("→ Waiting for Region dropdown to load...");
                    pause(2000);
                }
            }
            
        } catch (Exception e) {
            System.out.println("✗ Could not select from '" + fieldLabel + "' dropdown");
            System.out.println("   Error: " + e.getMessage());
        }
        return this;
    }

    /**
     * Fill field based on field name and value
     * Intelligently detects if field is dropdown or text input
     * @param fieldName Name of the field from Excel column (may include "(Dropdown)" suffix)
     * @param value Value to fill/select (empty or "Random" for random dropdown selection)
     */
    public AddWarehousePage fillField(String fieldName, String value) {
        // Check if field name contains "(Dropdown)" suffix
        boolean isDropdown = fieldName.contains("(Dropdown)") || fieldName.contains("(dropdown)");
        
        // Clean field name by removing "(Dropdown)" suffix
        String cleanFieldName = fieldName.replace("(Dropdown)", "").replace("(dropdown)", "").trim();
        
        // Skip empty non-dropdown fields
        if (!isDropdown && (value == null || value.trim().isEmpty())) {
            System.out.println("→ Skipping empty field: " + fieldName);
            return this;
        }
        
        System.out.println("\n→ Processing field: " + fieldName + " = " + (value == null || value.trim().isEmpty() ? "Random" : value));
        
        // If marked as dropdown, use dropdown selection (supports random if value is empty)
        if (isDropdown) {
            System.out.println("→ Detected dropdown field: " + cleanFieldName);
            return selectFromDropdown(cleanFieldName, value);
        }
        
        // For non-empty values, route to appropriate method based on field name
        if (value != null && !value.trim().isEmpty()) {
            switch (cleanFieldName.toLowerCase().replace(" ", "")) {
                case "warehousename":
                case "name":
                    return fillWarehouseName(value);
                case "warehousecode":
                case "code":
                    return fillWarehouseCode(value);
                case "location":
                    return fillLocation(value);
                case "address":
                case "warehouseaddress":
                    return fillAddress(value);
                case "city":
                    return fillCity(value);
                case "state":
                    return fillState(value);
                case "country":
                    return fillCountry(value);
                case "region":
                    return fillLocation(value); // Region maps to Location field
                case "postalcode":
                case "zipcode":
                case "zip":
                    return fillPostalCode(value);
                case "phone":
                case "phonenumber":
                    return fillPhone(value);
                case "email":
                    return fillEmail(value);
                case "managername":
                case "manager":
                case "contactperson":
                    return fillManagerName(value);
                case "capacity":
                    return fillCapacity(value);
                case "description":
                    return fillDescription(value);
                case "notes":
                case "comments":
                case "notes/comments":
                case "notescomments":
                    return fillDescription(value); // Notes map to Description
                default:
                    // Unknown field, try generic text input
                    System.out.println("⚠ Unknown field: " + cleanFieldName + ", attempting generic text input");
                    try {
                        WebElement field = findElement(
                            "//label[contains(text(), '" + cleanFieldName + "')]/following::input[1]",
                            "//label[contains(text(), '" + cleanFieldName + "')]/following::textarea[1]",
                            "input[name*='" + cleanFieldName.toLowerCase() + "']"
                        );
                        enhancedFill(field, value);
                        System.out.println("✓ Filled " + cleanFieldName + ": " + value);
                    } catch (Exception e) {
                        System.out.println("✗ Could not fill " + cleanFieldName + " - field may not exist on form");
                    }
            }
        }
        return this;
    }

    /**
     * Click Save button
     * @return WarehousesPage object (after save)
     */
    public WarehousesPage clickSaveButton() {
        System.out.println("\n→ Looking for Save button...");
        try {
            WebElement saveButton = findElement(
                "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'save')]",
                "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'submit')]",
                "//button[@type='submit']",
                "button[type='submit']"
            );
            System.out.println("✓ Found Save button");
            System.out.println("→ Clicking Save button...");
            
            // Scroll to save button before clicking
            try {
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", saveButton);
                pause(500);
            } catch (Exception e) {
                // Ignore scroll errors
            }
            
            // Get current URL before clicking save
            String urlBeforeSave = driver.getCurrentUrl();
            System.out.println("→ Current URL before save: " + urlBeforeSave);
            
            saveButton.click();
            System.out.println("✓ Save button clicked");
            
            // Wait longer for save operation and check for errors
            pause(3000);
            
            // Check if URL changed (indicates successful save and redirect)
            String urlAfterSave = driver.getCurrentUrl();
            System.out.println("→ Current URL after save: " + urlAfterSave);
            if (!urlAfterSave.equals(urlBeforeSave)) {
                System.out.println("✓ URL changed - likely redirected after successful save");
            } else {
                System.out.println("⚠ URL did not change - possible validation error or save failed");
            }
            
            // Check for validation errors or success messages
            try {
                java.util.List<org.openqa.selenium.WebElement> errorMessages = driver.findElements(org.openqa.selenium.By.xpath(
                    "//*[contains(@class, 'error')] | //*[contains(@class, 'alert')] | " +
                    "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'required')] | " +
                    "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'error')] | " +
                    "//*[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'invalid')]"
                ));
                
                if (!errorMessages.isEmpty()) {
                    System.out.println("⚠ Validation errors detected:");
                    for (org.openqa.selenium.WebElement error : errorMessages) {
                        try {
                            String errorText = error.getText().trim();
                            if (!errorText.isEmpty() && error.isDisplayed()) {
                                System.out.println("   - " + errorText);
                            }
                        } catch (Exception e) {
                            // Skip stale elements
                        }
                    }
                }
            } catch (Exception e) {
                // No errors found or error checking failed
            }
            
            System.out.println("→ Waiting for save operation to complete...");
            pause(2000);
            
        } catch (Exception e) {
            System.out.println("✗ Error clicking Save button: " + e.getMessage());
        }
        return new WarehousesPage(driver);
    }

    /**
     * Auto-fill all visible input fields on the form
     * This is a fallback method to fill any fields that weren't caught by specific methods
     */
    public AddWarehousePage autoFillAllFields(java.util.Map<String, String> fieldData) {
        System.out.println("\n→ Auto-filling all visible form fields...");
        try {
            // Get all input and textarea elements
            java.util.List<WebElement> allInputs = driver.findElements(org.openqa.selenium.By.xpath(
                "//input[not(@type='hidden') and not(@type='checkbox') and not(@type='radio') and not(@type='submit') and not(@type='button')] | //textarea"
            ));
            
            System.out.println("→ Found " + allInputs.size() + " input fields on form");
            
            for (WebElement input : allInputs) {
                try {
                    if (!input.isDisplayed()) continue;
                    
                    String placeholder = input.getAttribute("placeholder");
                    String name = input.getAttribute("name");
                    String id = input.getAttribute("id");
                    String currentValue = input.getAttribute("value");
                    
                    // Skip if already filled
                    if (currentValue != null && !currentValue.trim().isEmpty()) {
                        System.out.println("→ Field already filled: " + (placeholder != null ? placeholder : name));
                        continue;
                    }
                    
                    String fieldKey = placeholder != null ? placeholder : (name != null ? name : id);
                    System.out.println("→ Checking field: " + fieldKey);
                    
                    // Try to find matching data
                    for (java.util.Map.Entry<String, String> entry : fieldData.entrySet()) {
                        String key = entry.getKey().toLowerCase().replace(" ", "").replace("_", "");
                        String fieldKeyLower = fieldKey != null ? fieldKey.toLowerCase().replace(" ", "").replace("_", "") : "";
                        
                        if (fieldKeyLower.contains(key) || key.contains(fieldKeyLower)) {
                            String value = entry.getValue();
                            if (value != null && !value.trim().isEmpty()) {
                                enhancedFill(input, value);
                                System.out.println("✓ Auto-filled " + fieldKey + ": " + value);
                                pause(300);
                                break;
                            }
                        }
                    }
                } catch (Exception e) {
                    // Skip problematic fields
                }
            }
        } catch (Exception e) {
            System.out.println("⚠ Could not auto-fill fields: " + e.getMessage());
        }
        return this;
    }
}

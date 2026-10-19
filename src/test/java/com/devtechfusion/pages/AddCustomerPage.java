package com.devtechfusion.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import java.util.List;
import java.util.Random;

/**
 * Page Object for Add Customer Page
 * URL: http://119.73.109.209:8081/customers/add
 */
public class AddCustomerPage extends BasePage {

    private Random random = new Random();

    public AddCustomerPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Wait for form to be ready
     */
    public AddCustomerPage waitForFormReady() {
        System.out.println("→ Waiting for customer form to be ready...");
        pause(500);
        scrollToTop();
        System.out.println("✓ Customer form is ready");
        return this;
    }

    /**
     * Helper method to select from dropdown
     */
    private String selectFromDropdown(String[] dropdownSelectors, String value, String fieldName) {
        System.out.println("\n→ Selecting " + fieldName + ": " + value);
        String selectedText = "";
        
        try {
            // First try to find the dropdown
            WebElement dropdown = null;
            for (String selector : dropdownSelectors) {
                try {
                    List<WebElement> elements = driver.findElements(By.xpath(selector));
                    if (!elements.isEmpty()) {
                        dropdown = elements.get(0);
                        break;
                    }
                } catch (Exception e) {
                    continue;
                }
            }
            
            if (dropdown == null) {
                throw new RuntimeException("Dropdown not found for " + fieldName);
            }
            
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", dropdown);
            pause(300);
            dropdown.click();
            pause(800);
            
            List<WebElement> options = null;
            for (int i = 0; i < 10 && (options == null || options.size() == 0); i++) {
                options = driver.findElements(By.xpath("//ul[@role='listbox']//li[@role='option'] | //div[@role='option']"));
                if (options.size() == 0) {
                    pause(200);
                }
            }
            
            if (options.size() == 0) {
                throw new RuntimeException("No options found for " + fieldName);
            }
            
            System.out.println("✓ Found " + options.size() + " options");
            
            if (value.equalsIgnoreCase("Random") || value.isEmpty()) {
                int randomIndex = random.nextInt(options.size());
                WebElement selectedOption = options.get(randomIndex);
                selectedText = selectedOption.getText();
                selectedOption.click();
                pause(400);
                System.out.println("✓ Selected " + fieldName + ": " + selectedText);
            } else {
                boolean found = false;
                for (WebElement opt : options) {
                    String optText = opt.getText().trim();
                    if (optText.equalsIgnoreCase(value) || optText.toLowerCase().contains(value.toLowerCase())) {
                        selectedText = optText;
                        opt.click();
                        pause(400);
                        System.out.println("✓ Selected " + fieldName + ": " + selectedText);
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    throw new RuntimeException("Could not find '" + value + "' in " + fieldName);
                }
            }
        } catch (Exception e) {
            System.err.println("✗ Error selecting " + fieldName + ": " + e.getMessage());
            throw e;
        }
        
        return selectedText;
    }

    private AddCustomerPage fillTextField(String[] selectors, String value, String fieldName, boolean optional) {
        if (optional && (value == null || value.isEmpty())) {
            System.out.println("\n→ Skipping " + fieldName + " (optional)");
            return this;
        }
        
        System.out.println("\n→ Entering " + fieldName + ": " + value);
        WebElement field = findElement(selectors);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block: 'center'});", field);
        pause(200);
        enhancedFill(field, value);
        System.out.println("✓ " + fieldName + " entered: " + value);
        return this;
    }

    // BASIC INFORMATION
    public AddCustomerPage enterCustomerTitle(String title) {
        return fillTextField(new String[]{
            "//input[@name='distributorDto.distributorTitle']"
        }, title, "Customer Title", false);
    }

    public AddCustomerPage selectCustomerType(String customerType) {
        selectFromDropdown(new String[]{
            "//input[@id='react-select-2-input']/..",
            "//input[@id='react-select-2-input']/ancestor::div[contains(@class, 'react-select')]"
        }, customerType, "Customer Type");
        return this;
    }

    public AddCustomerPage enterCustomerDisplayName(String displayName) {
        return fillTextField(new String[]{
            "//input[@name='distributorDto.distributorDisplayName']"
        }, displayName, "Customer Display Name", false);
    }

    public AddCustomerPage enterCustomerEmail(String email) {
        return fillTextField(new String[]{
            "//input[@name='distributorDto.distributorEmail']"
        }, email, "Customer Email", false);
    }

    public AddCustomerPage enterCustomerPhoneNumber(String phoneNumber) {
        return fillTextField(new String[]{
            "//input[@name='distributorDto.distributorPhoneNo']"
        }, phoneNumber, "Customer Phone Number", false);
    }

    // CUSTOMER DETAILS
    public AddCustomerPage selectCurrency(String currency) {
        selectFromDropdown(new String[]{
            "//input[@id='react-select-3-input']/..",
            "//input[@id='react-select-3-input']/ancestor::div[contains(@class, 'react-select')]"
        }, currency, "Currency");
        return this;
    }

    public AddCustomerPage selectPaymentTerms(String paymentTerms) {
        selectFromDropdown(new String[]{
            "//input[@id='react-select-4-input']/..",
            "//input[@id='react-select-4-input']/ancestor::div[contains(@class, 'react-select')]"
        }, paymentTerms, "Payment Terms");
        return this;
    }

    public AddCustomerPage enterTaxRate(String taxRate) {
        return fillTextField(new String[]{
            "//input[@name='distributorDetailsDto.taxRate']"
        }, taxRate, "Tax Rate", true);
    }

    public AddCustomerPage selectPriceList(String priceList) {
        selectFromDropdown(new String[]{
            "//input[@id='react-select-5-input']/..",
            "//input[@id='react-select-5-input']/ancestor::div[contains(@class, 'react-select')]"
        }, priceList, "Price List");
        return this;
    }

    // CUSTOMER WAREHOUSE ADDRESS
    public AddCustomerPage enterAttention(String attention) {
        return fillTextField(new String[]{
            "//input[@name='distributorWareHouseAddressDto.0.attention']"
        }, attention, "Attention", false);
    }

    public AddCustomerPage enterAddress1(String address1) {
        return fillTextField(new String[]{
            "//textarea[@name='distributorWareHouseAddressDto.0.address1']"
        }, address1, "Address 1", false);
    }

    public AddCustomerPage enterAddress2(String address2) {
        return fillTextField(new String[]{
            "//textarea[@name='distributorWareHouseAddressDto.0.address2']"
        }, address2, "Address 2", true);
    }

    public AddCustomerPage selectCountryRegion(String country) {
        selectFromDropdown(new String[]{
            "//input[@id='react-select-6-input']/..",
            "//input[@id='react-select-6-input']/ancestor::div[contains(@class, 'react-select')]"
        }, country, "Country/Region");
        return this;
    }

    public AddCustomerPage selectState(String state) {
        selectFromDropdown(new String[]{
            "//input[@id='react-select-7-input']/..",
            "//input[@id='react-select-7-input']/ancestor::div[contains(@class, 'react-select')]"
        }, state, "State");
        return this;
    }

    public AddCustomerPage selectCity(String city) {
        selectFromDropdown(new String[]{
            "//input[@id='react-select-8-input']/..",
            "//input[@id='react-select-8-input']/ancestor::div[contains(@class, 'react-select')]"
        }, city, "City");
        return this;
    }

    public AddCustomerPage enterZipCode(String zipCode) {
        return fillTextField(new String[]{
            "//input[@name='distributorWareHouseAddressDto.0.zipCode']"
        }, zipCode, "Zip Code", true);
    }

    public AddCustomerPage enterWarehousePhoneNumber(String phoneNumber) {
        return fillTextField(new String[]{
            "//input[@name='distributorWareHouseAddressDto.0.dwReceiverNumber']"
        }, phoneNumber, "Warehouse Phone Number", true);
    }

    // CUSTOMER CONTACT
    public AddCustomerPage enterContactEmail(String email) {
        return fillTextField(new String[]{
            "//input[@name='distributorContactDto.ddEmail']"
        }, email, "Contact Email", true);
    }

    public AddCustomerPage enterContactPerson(String contactPerson) {
        return fillTextField(new String[]{
            "//input[@name='distributorContactDto.ddContactPerson']"
        }, contactPerson, "Contact Person", false);
    }

    public AddCustomerPage enterContactPhoneNumber(String phoneNumber) {
        return fillTextField(new String[]{
            "//input[@name='distributorContactDto.ddPhoneNumber']"
        }, phoneNumber, "Contact Phone Number", false);
    }

    public AddCustomerPage enterRemarks(String remarks) {
        return fillTextField(new String[]{
            "//textarea[@name='distributorContactDto.remarks']"
        }, remarks, "Remarks", true);
    }

    // CUSTOMER ACCOUNT INFO
    public AddCustomerPage selectAccountHead(String accountHead) {
        selectFromDropdown(new String[]{
            "//input[@id='react-select-9-input']/..",
            "//input[@id='react-select-9-input']/ancestor::div[contains(@class, 'react-select')]"
        }, accountHead, "Account Head");
        return this;
    }

    public AddCustomerPage selectOpeningBalanceType(String balanceType) {
        selectFromDropdown(new String[]{
            "//input[@id='react-select-10-input']/..",
            "//input[@id='react-select-10-input']/ancestor::div[contains(@class, 'react-select')]"
        }, balanceType, "Opening Balance Type");
        return this;
    }

    public AddCustomerPage enterOpeningBalance(String openingBalance) {
        return fillTextField(new String[]{
            "//input[@name='distributorDto.openingBalance']"
        }, openingBalance, "Opening Balance", false);
    }

    public AddCustomerPage enterNTN(String ntn) {
        return fillTextField(new String[]{
            "//input[@name='distributorDto.ntn']"
        }, ntn, "NTN", true);
    }

    // SUBMIT
    public AddCustomerPage clickSubmit() {
        System.out.println("\n→ Clicking Submit button...");
        WebElement submitButton = findElement(
            "//button[contains(text(), 'Submit')]",
            "//button[@type='submit']"
        );
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block: 'center'});", submitButton);
        pause(500);
        submitButton.click();
        pause(2000);
        System.out.println("✓ Submit button clicked");
        return this;
    }

    public boolean verifySuccessMessage() {
        System.out.println("\n→ Verifying success message...");
        pause(2000); // Wait for success message or error to appear
        
        try {
            // 1. Check for validation error MESSAGES (text)
            List<org.openqa.selenium.WebElement> errorMessages = driver.findElements(
                org.openqa.selenium.By.xpath(
                    "//p[contains(@class, 'error')] | " +
                    "//span[contains(@class, 'error')] | " +
                    "//div[contains(@class, 'error')] | " +
                    "//*[contains(text(), 'required')] | " +
                    "//*[contains(text(), 'Required')] | " +
                    "//*[contains(text(), 'must')] | " +
                    "//*[contains(@class, 'Mui-error')]"
                )
            );
            
            boolean hasErrorMessages = false;
            if (!errorMessages.isEmpty()) {
                System.out.println("❌ Validation error messages found:");
                for (org.openqa.selenium.WebElement error : errorMessages) {
                    if (error.isDisplayed()) {
                        System.out.println("   - " + error.getText());
                        hasErrorMessages = true;
                    }
                }
            }
            
            // 2. Check for fields with RED BORDERS (error styling)
            List<org.openqa.selenium.WebElement> fieldsWithErrors = driver.findElements(
                org.openqa.selenium.By.xpath(
                    "//input[contains(@class, 'error')] | " +
                    "//input[contains(@class, 'Mui-error')] | " +
                    "//input[@aria-invalid='true'] | " +
                    "//textarea[contains(@class, 'error')] | " +
                    "//textarea[contains(@class, 'Mui-error')] | " +
                    "//textarea[@aria-invalid='true'] | " +
                    "//div[contains(@class, 'error')]//input | " +
                    "//div[contains(@class, 'Mui-error')]//input"
                )
            );
            
            boolean hasRedBorders = false;
            if (!fieldsWithErrors.isEmpty()) {
                System.out.println("❌ Fields with error styling (red borders) found:");
                for (org.openqa.selenium.WebElement field : fieldsWithErrors) {
                    try {
                        if (field.isDisplayed()) {
                            String fieldName = field.getAttribute("name");
                            if (fieldName == null || fieldName.isEmpty()) {
                                fieldName = field.getAttribute("placeholder");
                            }
                            if (fieldName == null || fieldName.isEmpty()) {
                                fieldName = "Unknown field";
                            }
                            System.out.println("   - " + fieldName);
                            hasRedBorders = true;
                        }
                    } catch (Exception e) {
                        // Skip if can't get field info
                    }
                }
            }
            
            // 3. Check if required fields are empty (based on your form structure)
            boolean hasEmptyRequiredFields = checkRequiredFields();
            
            // If any validation issue found, return false
            if (hasErrorMessages || hasRedBorders || hasEmptyRequiredFields) {
                return false;
            }
            
            // Check if still on add page (form not submitted)
            String currentUrl = driver.getCurrentUrl();
            if (currentUrl.contains("/add")) {
                System.out.println("⚠ Still on Add page - form may not have submitted");
                System.out.println("⚠ Current URL: " + currentUrl);
                
                // Take screenshot for debugging
                try {
                    takeScreenshot("form_not_submitted");
                } catch (Exception e) {
                    // Screenshot failed, continue
                }
                return false;
            }
            
            // Check for success message
            try {
                WebElement message = findElement(
                    "//div[contains(@class, 'Toastify')]//div[contains(text(), 'success')]",
                    "//div[contains(@class, 'toast')]//div[contains(text(), 'success')]",
                    "//div[contains(text(), 'successfully')]",
                    "//div[contains(text(), 'created')]"
                );
                if (message != null && message.isDisplayed()) {
                    System.out.println("✓ Success message found: " + message.getText());
                    return true;
                }
            } catch (Exception e) {
                // No success message found
            }
            
            // If URL changed from /add, consider it success
            if (!currentUrl.contains("/add")) {
                System.out.println("✓ Form submitted - redirected to: " + currentUrl);
                return true;
            }
            
            System.out.println("⚠ Could not verify submission - no success message or redirect");
            return false;
            
        } catch (Exception e) {
            System.out.println("❌ Error verifying submission: " + e.getMessage());
            return false;
        }
    }
    
    private boolean checkRequiredFields() {
        System.out.println("→ Checking required fields are filled...");
        boolean hasEmptyFields = false;
        
        // List of required fields (marked with * in Excel)
        String[][] requiredFields = {
            {"distributorDto.distributorTitle", "Customer Title"},
            {"distributorDto.distributorDisplayName", "Display Name"},
            {"distributorWareHouseAddressDto.0.attention", "Attention"},
            {"distributorWareHouseAddressDto.0.address1", "Address 1"},
            {"distributorContactDto.ddContactPerson", "Contact Person"},
            {"distributorDto.openingBalance", "Opening Balance"}
        };
        
        for (String[] field : requiredFields) {
            try {
                org.openqa.selenium.WebElement element = driver.findElement(
                    org.openqa.selenium.By.xpath("//input[@name='" + field[0] + "'] | //textarea[@name='" + field[0] + "']")
                );
                
                if (element.isDisplayed()) {
                    String value = element.getAttribute("value");
                    if (value == null || value.trim().isEmpty()) {
                        System.out.println("   ❌ Required field is empty: " + field[1]);
                        hasEmptyFields = true;
                    }
                }
            } catch (Exception e) {
                // Field not found or not accessible, skip
            }
        }
        
        return hasEmptyFields;
    }
    
    private void takeScreenshot(String name) {
        try {
            org.openqa.selenium.TakesScreenshot ts = (org.openqa.selenium.TakesScreenshot) driver;
            java.io.File screenshot = ts.getScreenshotAs(org.openqa.selenium.OutputType.FILE);
            String path = "target/screenshots/" + name + "_" + System.currentTimeMillis() + ".png";
            java.nio.file.Files.createDirectories(java.nio.file.Paths.get("target/screenshots"));
            java.nio.file.Files.copy(screenshot.toPath(), java.nio.file.Paths.get(path));
            System.out.println("📸 Screenshot saved: " + path);
        } catch (Exception e) {
            System.out.println("⚠ Could not save screenshot: " + e.getMessage());
        }
    }
}

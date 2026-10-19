package com.devtechfusion;

import com.devtechfusion.pages.DashboardPage;
import com.devtechfusion.pages.CustomerSalesPage;
import com.devtechfusion.pages.AddCustomerSalesPage;
import com.devtechfusion.pages.LoginPage;
import com.devtechfusion.utils.TestDataProvider;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import java.time.Duration;
import java.util.List;
import java.util.Map;

public class CustomerSalesDataDrivenTest {
    
    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private CustomerSalesPage customerSalesPage;
    private AddCustomerSalesPage addCustomerSalesPage;
    
    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
        customerSalesPage = new CustomerSalesPage(driver);
        addCustomerSalesPage = new AddCustomerSalesPage(driver);
    }
    
    @Test(dataProvider = "customerSalesData", dataProviderClass = TestDataProvider.class)
    public void testAddCustomerSales(Map<String, String> testData) {
        System.out.println("\n========================================");
        System.out.println("  CUSTOMER SALES DATA-DRIVEN TEST");
        System.out.println("========================================\n");
        
        // Print test data for verification
        System.out.println("=== TEST DATA FROM EXCEL ===");
        testData.forEach((key, value) -> System.out.println(key + " = " + value));
        System.out.println();
        
        try {
            // Step 1: Login
            System.out.println("📍 Step 1: Login to application");
            loginPage.navigateToLoginPage("http://119.73.109.209:8081/login");
            loginPage.login("ali@gmail.com", "dtf123");
            System.out.println("    ✓ Login successful\n");
            
            // Step 2: Navigate to Customer Sales page
            System.out.println("📍 Step 2: Navigate to Customer Sales page");
            dashboardPage.clickSalesMenu();
            dashboardPage.clickCustomerSalesSubmenu();
            System.out.println("    ✓ Navigated to Customer Sales page\n");
            
            // Step 3: Click Add Sales Order button
            System.out.println("📍 Step 3: Click Add Sales Order button");
            customerSalesPage.clickAddSalesOrderButton();
            System.out.println("    ✓ Add Sales Order form opened\n");
            
            // Step 4: Fill Basic Information
            System.out.println("📍 Step 4: Fill in Basic Information");
            
            try {
                String customer = testData.getOrDefault("Customer*", "");
                if (!customer.isEmpty()) {
                    addCustomerSalesPage.selectCustomer(customer);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not select Customer: " + e.getMessage());
            }
            
            try {
                String warehouseAddress = testData.getOrDefault("Customer Warehouse Address*", "");
                if (!warehouseAddress.isEmpty()) {
                    addCustomerSalesPage.selectWarehouseAddress(warehouseAddress);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not select Warehouse Address: " + e.getMessage());
            }
            
            try {
                String referenceNo = testData.getOrDefault("Reference No", "");
                if (!referenceNo.isEmpty()) {
                    addCustomerSalesPage.enterReferenceNo(referenceNo);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not enter Reference No: " + e.getMessage());
            }
            
            // Fill dates in sequence
            try {
                String salesDate = testData.getOrDefault("Sales Date*", "");
                if (!salesDate.isEmpty()) {
                    System.out.println("    → Filling Sales Date: " + salesDate);
                    addCustomerSalesPage.enterSalesDate(salesDate);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not enter Sales Date: " + e.getMessage());
            }
            
            try {
                String expectedShipmentDate = testData.getOrDefault("Expected Shipment Date", "");
                if (!expectedShipmentDate.isEmpty()) {
                    System.out.println("    → Filling Expected Shipment Date: " + expectedShipmentDate);
                    addCustomerSalesPage.enterExpectedShipmentDate(expectedShipmentDate);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not enter Expected Shipment Date: " + e.getMessage());
            }
            
            System.out.println("    ✓ Basic Information filled\n");
            
            // Step 5: Fill Description Fields
            System.out.println("📍 Step 5: Fill in Description Fields");
            
            try {
                String description = testData.getOrDefault("Description", "");
                if (!description.isEmpty()) {
                    addCustomerSalesPage.enterDescription(description);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not enter Description: " + e.getMessage());
            }
            
            try {
                String customerNote = testData.getOrDefault("Customer Note", "");
                if (!customerNote.isEmpty()) {
                    addCustomerSalesPage.enterCustomerNote(customerNote);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not enter Customer Note: " + e.getMessage());
            }
            
            try {
                String termsConditions = testData.getOrDefault("Terms & Conditions", "");
                if (!termsConditions.isEmpty()) {
                    addCustomerSalesPage.enterTermsConditions(termsConditions);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not enter Terms & Conditions: " + e.getMessage());
            }
            
            System.out.println("    ✓ Description fields filled\n");
            
            // Step 6: Fill Product Information
            System.out.println("📍 Step 6: Fill in Product Information");
            
            try {
                String priceList = testData.getOrDefault("Select Price List", "");
                if (!priceList.isEmpty()) {
                    addCustomerSalesPage.selectPriceList(priceList);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not select Price List: " + e.getMessage());
            }
            
            try {
                String product = testData.getOrDefault("Product", "");
                if (!product.isEmpty()) {
                    addCustomerSalesPage.selectProduct(product);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not select Product: " + e.getMessage());
            }
            
            try {
                String quantity = testData.getOrDefault("Quantity", "");
                if (!quantity.isEmpty()) {
                    addCustomerSalesPage.enterQuantity(quantity);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not enter Quantity: " + e.getMessage());
            }
            
            try {
                String saleRate = testData.getOrDefault("Sale Rate", "");
                if (!saleRate.isEmpty()) {
                    addCustomerSalesPage.enterSaleRate(saleRate);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not enter Sale Rate: " + e.getMessage());
            }
            
            try {
                String discount = testData.getOrDefault("Discount", "");
                if (!discount.isEmpty()) {
                    addCustomerSalesPage.enterDiscount(discount);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not enter Discount: " + e.getMessage());
            }
            
            try {
                String tax = testData.getOrDefault("Tax %", "");
                if (!tax.isEmpty()) {
                    addCustomerSalesPage.enterTax(tax);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not enter Tax: " + e.getMessage());
            }
            
            System.out.println("    ✓ Product information filled\n");
            
            // Step 7: Fill Summary Fields
            System.out.println("📍 Step 7: Fill in Summary Fields");
            
            try {
                String shippingCharges = testData.getOrDefault("Shipping Charges", "");
                if (!shippingCharges.isEmpty()) {
                    addCustomerSalesPage.enterShippingCharges(shippingCharges);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not enter Shipping Charges: " + e.getMessage());
            }
            
            try {
                String adjustedAmount = testData.getOrDefault("Adjusted Amount", "");
                if (!adjustedAmount.isEmpty()) {
                    addCustomerSalesPage.enterAdjustedAmount(adjustedAmount);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not enter Adjusted Amount: " + e.getMessage());
            }
            
            try {
                String roundOffValue = testData.getOrDefault("Round Off Value", "");
                if (!roundOffValue.isEmpty()) {
                    addCustomerSalesPage.enterRoundOffValue(roundOffValue);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not enter Round Off Value: " + e.getMessage());
            }
            
            System.out.println("    ✓ Summary fields filled\n");
            
            // Step 7.5: Fill ALL DROPDOWNS RIGHT BEFORE submit (to avoid resets from form dependencies)
            System.out.println("📍 Step 7.5: Fill dropdown selections (right before submit)");
                        // Re-fill dates first (in case they were cleared by form dependencies)
            try {
                String salesDate = testData.getOrDefault("Sales Date*", "");
                if (!salesDate.isEmpty()) {
                    System.out.println("    → Re-filling Sales Date: " + salesDate);
                    addCustomerSalesPage.enterSalesDate(salesDate);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not re-fill Sales Date: " + e.getMessage());
            }
            
            try {
                String expectedShipmentDate = testData.getOrDefault("Expected Shipment Date", "");
                if (!expectedShipmentDate.isEmpty()) {
                    System.out.println("    → Re-filling Expected Shipment Date: " + expectedShipmentDate);
                    addCustomerSalesPage.enterExpectedShipmentDate(expectedShipmentDate);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not re-fill Expected Shipment Date: " + e.getMessage());
            }
                        // Fill ALL dropdowns in sequence, as close to submit as possible
            try {
                String priceList = testData.getOrDefault("Select Price List", "");
                if (!priceList.isEmpty()) {
                    System.out.println("    → Selecting Price List: " + priceList);
                    addCustomerSalesPage.selectPriceList(priceList);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not select Price List: " + e.getMessage());
            }
            
            try {
                String paymentTerms = testData.getOrDefault("Payment Terms*", "");
                if (!paymentTerms.isEmpty()) {
                    System.out.println("    → Selecting Payment Terms: " + paymentTerms);
                    addCustomerSalesPage.selectPaymentTerms(paymentTerms);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not select Payment Terms: " + e.getMessage());
            }
            
            try {
                String deliveryMethod = testData.getOrDefault("Delivery Method*", "");
                if (!deliveryMethod.isEmpty()) {
                    System.out.println("    → Selecting Delivery Method: " + deliveryMethod);
                    addCustomerSalesPage.selectDeliveryMethod(deliveryMethod);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not select Delivery Method: " + e.getMessage());
            }
            
            try {
                String salesPerson = testData.getOrDefault("Sales Person*", "");
                if (!salesPerson.isEmpty()) {
                    System.out.println("    → Selecting Sales Person: " + salesPerson);
                    addCustomerSalesPage.selectSalesPerson(salesPerson);
                }
            } catch (Exception e) {
                System.out.println("        ⚠ Could not select Sales Person: " + e.getMessage());
            }
            
            // CRITICAL: Wait a moment for all date and dropdown selections to register
            Thread.sleep(2000);
            
            System.out.println("    ✓ All dates and dropdowns filled\n");
            
            // Step 8: Submit form IMMEDIATELY
            System.out.println("📍 Step 8: Submit form");
            addCustomerSalesPage.clickSubmit();
            System.out.println("    ✓ Form submitted\n");
            
            // Step 9: Verify customer sales creation
            System.out.println("📍 Step 9: Verify customer sales order creation");
            boolean isSuccess = addCustomerSalesPage.verifySuccessMessage();
            
            if (isSuccess) {
                System.out.println("    ✅ TEST PASSED: Sales order created successfully!\n");
            } else {
                System.out.println("    ✗ TEST FAILED: Sales order creation failed\n");
            }
            
            Assert.assertTrue(isSuccess, "Sales order creation verification failed");
            
        } catch (Exception e) {
            System.out.println("    ✗ TEST ERROR: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
        
        System.out.println("========================================\n");
    }
    
    @Test
    public void inspectDateFieldStructure() {
        System.out.println("\n========== DATE FIELD STRUCTURE INSPECTION ==========\n");
        
        try {
            // Step 1: Login
            loginPage.navigateToLoginPage("http://119.73.109.209:8081/login");
            loginPage.login("ali@gmail.com", "dtf123");
            System.out.println("✓ Login successful\n");
            
            // Step 2: Navigate to Customer Sales form
            dashboardPage.clickSalesMenu();
            dashboardPage.clickCustomerSalesSubmenu();
            customerSalesPage.clickAddSalesOrderButton();
            System.out.println("✓ Navigated to Add Customer Sales form\n");
            
            // Step 3: Inspect Sales Date field
            WebElement salesDateInput = driver.findElement(By.xpath("//input[@name='distributorSaleOrder.salesDate']"));
            System.out.println("Sales Date Input Field:");
            System.out.println("  Tag: " + salesDateInput.getTagName());
            System.out.println("  ID: " + salesDateInput.getAttribute("id"));
            System.out.println("  Name: " + salesDateInput.getAttribute("name"));
            System.out.println("  Type: " + salesDateInput.getAttribute("type"));
            System.out.println("  Class: " + salesDateInput.getAttribute("class"));
            System.out.println("  Placeholder: " + salesDateInput.getAttribute("placeholder"));
            System.out.println("  Value: " + salesDateInput.getAttribute("value"));
            
            // Get parent element
            WebElement parent = salesDateInput.findElement(By.xpath("./parent::*"));
            System.out.println("\nParent Container:");
            System.out.println("  Tag: " + parent.getTagName());
            System.out.println("  Class: " + parent.getAttribute("class"));
            
            // Find all siblings
            List<WebElement> siblings = salesDateInput.findElements(By.xpath("./following-sibling::*"));
            System.out.println("\nFollowing Siblings (" + siblings.size() + "):");
            for (int i = 0; i < siblings.size(); i++) {
                WebElement sib = siblings.get(i);
                System.out.println("  " + (i+1) + ". Tag: " + sib.getTagName() + 
                                 ", Class: " + sib.getAttribute("class") +
                                 ", Text: '" + sib.getText() + "'");
                                 
                // Check if it's a button or has buttons inside
                if (sib.getTagName().equals("button")) {
                    System.out.println("     -> This is a BUTTON!");
                    System.out.println("     -> Type: " + sib.getAttribute("type"));
                    System.out.println("     -> Aria-label: " + sib.getAttribute("aria-label"));
                    System.out.println("     -> Inner HTML: " + sib.getAttribute("innerHTML"));
                }
                
                List<WebElement> buttons = sib.findElements(By.tagName("button"));
                if (!buttons.isEmpty()) {
                    System.out.println("     -> Contains " + buttons.size() + " button(s)");
                    for (WebElement btn : buttons) {
                        System.out.println("        Button type: " + btn.getAttribute("type"));
                        System.out.println("        Button class: " + btn.getAttribute("class"));
                        System.out.println("        Button aria-label: " + btn.getAttribute("aria-label"));
                    }
                }
            }
            
            // Check parent's children
            List<WebElement> parentChildren = parent.findElements(By.xpath("./*"));
            System.out.println("\nParent's All Children (" + parentChildren.size() + "):");
            for (int i = 0; i < parentChildren.size(); i++) {
                WebElement child = parentChildren.get(i);
                System.out.println("  " + (i+1) + ". Tag: " + child.getTagName() + 
                                 ", Class: " + child.getAttribute("class"));
                if (child.getTagName().equals("button")) {
                    System.out.println("     -> BUTTON FOUND!");
                    System.out.println("     -> Button type: " + child.getAttribute("type"));
                    System.out.println("     -> Button aria-label: " + child.getAttribute("aria-label"));
                }
            }
            
            // Try to find any calendar-related elements
            List<WebElement> calendarElements = driver.findElements(By.xpath("//*[contains(@class, 'calendar') or contains(@class, 'date') or contains(@class, 'picker')]"));
            System.out.println("\nCalendar-related elements found: " + calendarElements.size());
            for (WebElement cal : calendarElements) {
                System.out.println("  Tag: " + cal.getTagName() + ", Class: " + cal.getAttribute("class"));
            }
            
            // Try clicking the date field to see if calendar opens
            System.out.println("\nTrying to click date field to open calendar...");
            salesDateInput.click();
            Thread.sleep(2000);
            
            // Check if calendar appeared
            List<WebElement> calendarAfterClick = driver.findElements(By.xpath("//div[contains(@class, 'react-datepicker') or contains(@class, 'calendar')]"));
            System.out.println("Calendar elements after click: " + calendarAfterClick.size());
            
            if (!calendarAfterClick.isEmpty()) {
                System.out.println("✓ Calendar opened!");
                for (WebElement cal : calendarAfterClick) {
                    System.out.println("  Calendar class: " + cal.getAttribute("class"));
                    
                    // Look for day cells
                    List<WebElement> days = cal.findElements(By.xpath(".//*[contains(@class, 'day') or @role='gridcell']"));
                    System.out.println("  Day cells found: " + days.size());
                    if (!days.isEmpty()) {
                        System.out.println("  First few days: ");
                        for (int i = 0; i < Math.min(5, days.size()); i++) {
                            System.out.println("    " + days.get(i).getText() + " (class: " + days.get(i).getAttribute("class") + ")");
                        }
                    }
                }
            } else {
                System.out.println("✗ Calendar did not open");
            }
            
            System.out.println("\n========== INSPECTION COMPLETE ==========\n");
            
        } catch (Exception e) {
            System.out.println("✗ Inspection failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

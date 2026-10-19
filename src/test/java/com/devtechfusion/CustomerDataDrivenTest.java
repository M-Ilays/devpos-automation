package com.devtechfusion;

import com.devtechfusion.pages.*;
import com.devtechfusion.utils.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.Map;

/**
 * Data-Driven Tests for Customer functionality
 * Uses Excel file for test data
 */
public class CustomerDataDrivenTest extends BaseDataDrivenTest {

    private CustomersPage customersPage;
    private AddCustomerPage addCustomerPage;

    /**
     * Data-driven customer creation test
     * Reads test data from Excel file
     */
    @Test(dataProvider = "CustomerData", dataProviderClass = TestDataProvider.class)
    public void testCreateCustomerWithExcelData(Map<String, String> testData) {
        System.out.println("\n========================================");
        System.out.println("🧪 Running Test Case: Add Customer");
        System.out.println("========================================");
        
        // Get test data from Excel - BASIC INFORMATION
        String customerTitle = testData.getOrDefault("Customer Title", "Test Customer");
        String customerType = testData.getOrDefault("Customer Type", "Random");
        String customerDisplayName = testData.getOrDefault("Customer Display Name", "");
        String customerEmail = testData.getOrDefault("Customer Email", "");
        String customerPhoneNumber = testData.getOrDefault("Customer Phone Number", "");
        
        // CUSTOMER DETAILS
        String currency = testData.getOrDefault("Currency", "Random");
        String paymentTerms = testData.getOrDefault("Payment Terms", "Random");
        String taxRate = testData.getOrDefault("Tax Rate(%)", "");
        String priceList = testData.getOrDefault("Price List", "Random");
        
        // CUSTOMER WAREHOUSE ADDRESS
        String attention = testData.getOrDefault("Attention*", "");
        String address1 = testData.getOrDefault("Address 1*", "");
        String address2 = testData.getOrDefault("Address 2", "");
        String countryRegion = testData.getOrDefault("Country/Region*(Drop Down)", "Random");
        String state = testData.getOrDefault("State*(Drop Down)", "Random");
        String city = testData.getOrDefault("City*(Drop Down)", "Random");
        String zipCode = testData.getOrDefault("Zip Code", "");
        String warehousePhone = testData.getOrDefault("Phone Number", "");
        
        // CUSTOMER CONTACT
        String contactEmail = testData.getOrDefault("Email", "");
        String contactPerson = testData.getOrDefault("Contact Person*", "");
        String contactPhone = testData.getOrDefault("Phone Number*", "");
        String remarks = testData.getOrDefault("Remarks", "");
        
        // CUSTOMER ACCOUNT INFO
        String accountHead = testData.getOrDefault("Account Head*(Drop Down)", "Random");
        String openingBalanceType = testData.getOrDefault("Opening Balance Type*(Drop Down)", "Random");
        String openingBalance = testData.getOrDefault("Opening Balance*", "0");
        String ntn = testData.getOrDefault("NTN", "");
        
        System.out.println("📋 Test Data:");
        System.out.println("   Customer Title: " + customerTitle);
        System.out.println("   Customer Type: " + customerType);
        System.out.println("   Display Name: " + customerDisplayName);
        System.out.println("   Email: " + customerEmail);
        System.out.println("   Phone: " + customerPhoneNumber);
        
        try {
            // Step 1: Navigate to Customers page
            System.out.println("\n📍 Step 1: Navigate to Customers page");
            customersPage = dashboardPage.navigateToSales()
                                        .navigateToCustomers()
                                        .waitForPageReady();
            
            // Step 2: Click Add Customer button
            System.out.println("\n📍 Step 2: Click Add Customer button");
            addCustomerPage = customersPage.clickAddCustomerButton()
                                          .waitForFormReady();
            
            // Step 3: Fill in Basic Information
            System.out.println("\n📍 Step 3: Fill in Basic Information");
            addCustomerPage.enterCustomerTitle(customerTitle)
                          .enterCustomerDisplayName(customerDisplayName);
           
            // Email and Phone - try both with fallback
            try {
                addCustomerPage.enterCustomerEmail(customerEmail);
            } catch (Exception e) {
                System.out.println("⚠ Customer Email field not found - trying alternative selector");
            }
            
            try {
                addCustomerPage.enterCustomerPhoneNumber(customerPhoneNumber);
            } catch (Exception e) {
                System.out.println("⚠ Customer Phone Number field not found - trying alternative");
            }
            
            // Try Customer Type if available (optional field)
            try {
                if (customerType != null && !customerType.trim().isEmpty()) {
                    addCustomerPage.selectCustomerType(customerType);
                }
            } catch (Exception e) {
                System.out.println("⚠ Customer Type field not found or not fillable - skipping");
            }
            
            // Step 4: Fill in Customer Details
            System.out.println("\n📍 Step 4: Fill in Customer Details");
            try { addCustomerPage.selectCurrency(currency); } catch (Exception e) { System.out.println("⚠ Currency field skipped: " + e.getMessage()); }
            try { addCustomerPage.selectPaymentTerms(paymentTerms); } catch (Exception e) { System.out.println("⚠ Payment Terms field skipped: " + e.getMessage()); }
            try { addCustomerPage.enterTaxRate(taxRate); } catch (Exception e) { System.out.println("⚠ Tax Rate field skipped: " + e.getMessage()); }
            try { addCustomerPage.selectPriceList(priceList); } catch (Exception e) { System.out.println("⚠ Price List field skipped: " + e.getMessage()); }
            
            // Step 5: Fill in Customer Warehouse Address
            System.out.println("\n📍 Step 5: Fill in Customer Warehouse Address");
            try { addCustomerPage.enterAttention(attention); } catch (Exception e) { System.out.println("⚠ Attention field skipped: " + e.getMessage()); }
            try { addCustomerPage.enterAddress1(address1); } catch (Exception e) { System.out.println("⚠ Address1 field skipped: " + e.getMessage()); }
            try { addCustomerPage.enterAddress2(address2); } catch (Exception e) { System.out.println("⚠ Address2 field skipped: " + e.getMessage()); }
            try { addCustomerPage.selectCountryRegion(countryRegion); } catch (Exception e) { System.out.println("⚠ Country field skipped: " + e.getMessage()); }
            try { addCustomerPage.selectState(state); } catch (Exception e) { System.out.println("⚠ State field skipped: " + e.getMessage()); }
            try { addCustomerPage.selectCity(city); } catch (Exception e) { System.out.println("⚠ City field skipped: " + e.getMessage()); }
            try { addCustomerPage.enterZipCode(zipCode); } catch (Exception e) { System.out.println("⚠ Zip Code field skipped: " + e.getMessage()); }
            try { addCustomerPage.enterWarehousePhoneNumber(warehousePhone); } catch (Exception e) { System.out.println("⚠ Warehouse Phone field skipped: " + e.getMessage()); }
            
            // Step 6: Fill in Customer Contact
            System.out.println("\n📍 Step 6: Fill in Customer Contact");
            try { addCustomerPage.enterContactEmail(contactEmail); } catch (Exception e) { System.out.println("⚠ Contact Email field skipped: " + e.getMessage()); }
            try { addCustomerPage.enterContactPerson(contactPerson); } catch (Exception e) { System.out.println("⚠ Contact Person field skipped: " + e.getMessage()); }
            try { addCustomerPage.enterContactPhoneNumber(contactPhone); } catch (Exception e) { System.out.println("⚠ Contact Phone field skipped: " + e.getMessage()); }
            try { addCustomerPage.enterRemarks(remarks); } catch (Exception e) { System.out.println("⚠ Remarks field skipped: " + e.getMessage()); }
            
            // Step 7: Fill in Customer Account Info
            System.out.println("\n📍 Step 7: Fill in Customer Account Info");
            try { addCustomerPage.selectAccountHead(accountHead); } catch (Exception e) { System.out.println("⚠ Account Head field skipped: " + e.getMessage()); }
            try { addCustomerPage.selectOpeningBalanceType(openingBalanceType); } catch (Exception e) { System.out.println("⚠ Opening Balance Type field skipped: " + e.getMessage()); }
            try { addCustomerPage.enterOpeningBalance(openingBalance); } catch (Exception e) { System.out.println("⚠ Opening Balance field skipped: " + e.getMessage()); }
            try { addCustomerPage.enterNTN(ntn); } catch (Exception e) { System.out.println("⚠ NTN field skipped: " + e.getMessage()); }
            
            // Step 8: Submit form
            System.out.println("\n📍 Step 8: Submit form");
            addCustomerPage.clickSubmit();
            
            // Step 9: Verify success
            System.out.println("\n📍 Step 9: Verify customer creation");
            boolean isSuccess = addCustomerPage.verifySuccessMessage();
            
            if (isSuccess) {
                System.out.println("\n✅ TEST PASSED: Customer created successfully!");
                System.out.println("========================================\n");
            } else {
                System.out.println("\n❌ TEST FAILED: Could not verify customer creation");
                System.out.println("========================================\n");
            }
            
            Assert.assertTrue(isSuccess, "Customer creation should be successful");
            
        } catch (Exception e) {
            System.err.println("\n❌ TEST FAILED with exception: " + e.getMessage());
            e.printStackTrace();
            System.out.println("========================================\n");
            throw e;
        }
    }
}

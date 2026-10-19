# Sales Module - Customer Automation

## Overview
Complete automation framework for the Sales/Customer module of DevPOS application.

## Files Created

### Page Objects
1. **CustomersPage.java** - Main customers list page with navigation
2. **AddCustomerPage.java** - Add customer form with all fields and validations

### Test Class
3. **CustomerDataDrivenTest.java** - Data-driven test for customer creation

### Test Data
4. **customers.xlsx** - Excel file with customer test data
   - Location: `src/test/resources/testdata/customers.xlsx`
   - Sheet Name: "Customers"

### Configuration
5. **TestDataProvider.java** - Updated with CustomerData provider
6. **testng-data-driven.xml** - Updated to include Customer tests
7. **DashboardPage.java** - Updated with navigateToSales() method

### Documentation
8. **CUSTOMER_EXCEL_SETUP_GUIDE.md** - Complete guide for Excel setup

## Test Coverage

### Form Sections Automated

#### 1. Basic Information
- ✅ Customer Title (required)
- ✅ Customer Type (dropdown - required)
- ✅ Customer Display Name (required)
- ✅ Customer Email (required)
- ✅ Customer Phone Number (required)

#### 2. Customer Details
- ✅ Currency (dropdown - required)
- ✅ Payment Terms (dropdown - required)
- ✅ Tax Rate (%) (optional)
- ✅ Price List (dropdown - required)

#### 3. Customer Warehouse Address
- ✅ Attention (required)
- ✅ Address 1 (required)
- ✅ Address 2 (optional)
- ✅ Country/Region (dropdown - required)
- ✅ State (dropdown - required)
- ✅ City (dropdown - required)
- ✅ Zip Code (optional)
- ✅ Phone Number (optional)

#### 4. Customer Contact
- ✅ Email (optional)
- ✅ Contact Person (required)
- ✅ Phone Number (required)
- ✅ Remarks (optional)

#### 5. Customer Account Info
- ✅ Account Head (dropdown - required)
- ✅ Opening Balance Type (dropdown - required)
- ✅ Opening Balance (required)
- ✅ NTN (optional)

## Excel File Setup

### Quick Setup Steps:

1. **Open Excel File:**
   ```
   devpos/src/test/resources/testdata/customers.xlsx
   ```

2. **Check Sheet Name:** 
   - Must be named: **Customers**

3. **Add Test Data:**
   - Row 1: Headers (already present)
   - Row 2+: Your test data

### Sample Data Format:

| Customer Title | Customer Type | Customer Display Name | Customer Email | Customer Phone Number | Currency | ... |
|----------------|---------------|----------------------|----------------|----------------------|----------|-----|
| Ali Paint House | Retailor | Ali Asad | ali@gmail.com | 3001579090 | PKR | ... |
| ABC Electronics | Wholesaler | Ahmed Khan | ahmed@example.com | 3211234567 | PKR | ... |

📖 **See CUSTOMER_EXCEL_SETUP_GUIDE.md for complete column details and examples**

## Running the Tests

### Run Customer Tests Only:
```bash
mvn test -Dtest=CustomerDataDrivenTest
```

### Run All Data-Driven Tests (including Customers):
```bash
mvn test -Dsurefire.suiteXmlFiles=src/test/resources/testng-data-driven.xml
```

### Run with TestNG XML:
```bash
mvn clean test -DsuiteXmlFile=src/test/resources/testng-data-driven.xml
```

## Features

### Smart Dropdown Handling
- ✅ Supports "Random" selection for any dropdown
- ✅ Exact match and partial match support
- ✅ Automatic retry mechanism
- ✅ Detailed console logging

### Validation & Error Handling
- ✅ Form validation before submission
- ✅ Success message verification
- ✅ Comprehensive error logging
- ✅ Screenshot capture on failure

### Excel Integration
- ✅ Reads from Excel file
- ✅ Maps columns to form fields
- ✅ Handles optional vs required fields
- ✅ Supports multiple test cases

## Test Execution Flow

```
1. Login (shared session from BaseDataDrivenTest)
   ↓
2. Navigate to Dashboard
   ↓
3. Click Sales Menu → Customers
   ↓
4. Click Add Customer Button
   ↓
5. Fill Basic Information
   ↓
6. Fill Customer Details
   ↓
7. Fill Warehouse Address
   ↓
8. Fill Customer Contact
   ↓
9. Fill Account Info
   ↓
10. Submit Form
   ↓
11. Verify Success Message
   ↓
12. Return to Dashboard
```

## Page Object Methods

### CustomersPage
```java
navigateToCustomers()       // Navigate to customers page
clickAddCustomerButton()    // Open add customer form
waitForPageReady()          // Wait for page load
```

### AddCustomerPage
```java
// Basic Information
enterCustomerTitle(String)
selectCustomerType(String)
enterCustomerDisplayName(String)
enterCustomerEmail(String)
enterCustomerPhoneNumber(String)

// Customer Details
selectCurrency(String)
selectPaymentTerms(String)
enterTaxRate(String)
selectPriceList(String)

// Warehouse Address
enterAttention(String)
enterAddress1(String)
enterAddress2(String)
selectCountryRegion(String)
selectState(String)
selectCity(String)
enterZipCode(String)
enterWarehousePhoneNumber(String)

// Customer Contact
enterContactEmail(String)
enterContactPerson(String)
enterContactPhoneNumber(String)
enterRemarks(String)

// Account Info
selectAccountHead(String)
selectOpeningBalanceType(String)
enterOpeningBalance(String)
enterNTN(String)

// Actions
clickSubmit()
verifySuccessMessage()
```

## Tips for Using Random Selection

Use "Random" in Excel cells for dropdown fields to automatically select random options:

```
Customer Type: Random
Currency: Random
Payment Terms: Random
Price List: Random
Country/Region: Random
State: Random
City: Random
Account Head: Random
Opening Balance Type: Random
```

This is useful for:
- Testing with varied data
- Discovering available options
- Quick smoke testing

## Troubleshooting

### Issue: Tests not finding dropdown options
**Solution:** Use "Random" in Excel to let the test select any available option

### Issue: Excel data not being read
**Solution:** 
- Check sheet name is exactly "Customers"
- Verify file location: `src/test/resources/testdata/customers.xlsx`
- Ensure headers are in Row 1, data starts from Row 2

### Issue: Form submission fails
**Solution:**
- Check console output for which field failed
- Verify required fields are filled in Excel
- Login to application manually to verify field names match

### Issue: Tests can't navigate to Customers page
**Solution:**
- Verify Sales menu is visible for logged-in user
- Check user has permission to access Customers module

## Next Steps

### Other Sales Submodules to Automate:
- 📋 POS Sales
- 📋 Customer Sales  
- 📋 Invoices
- 📋 Quotations
- 📋 Price Lists

## Support Files

- 📖 CUSTOMER_EXCEL_SETUP_GUIDE.md - Detailed Excel setup instructions
- 📖 EXCEL_SETUP_GUIDE.md - General Excel setup guide for all modules

## Project Structure
```
devpos/
├── src/test/java/com/devtechfusion/
│   ├── CustomerDataDrivenTest.java
│   ├── pages/
│   │   ├── CustomersPage.java
│   │   ├── AddCustomerPage.java
│   │   └── DashboardPage.java (updated)
│   └── utils/
│       └── TestDataProvider.java (updated)
├── src/test/resources/
│   ├── testdata/
│   │   └── customers.xlsx
│   └── testng-data-driven.xml (updated)
├── CUSTOMER_EXCEL_SETUP_GUIDE.md
└── SALES_MODULE_README.md (this file)
```

---

✅ **Customer Module Automation Complete!**

Ready to run customer creation tests with data-driven approach using Excel.

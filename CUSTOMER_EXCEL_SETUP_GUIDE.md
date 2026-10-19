# Customer Module - Excel Setup Guide

## Excel File Location
`src/test/resources/testdata/customers.xlsx`

## Sheet Name
**Customers**

## Column Headers (in order)
The Excel file should have these columns in the first row:

| Column # | Column Name | Type | Required | Description | Example Values |
|----------|-------------|------|----------|-------------|----------------|
| 1 | Customer Title | Text | ✓ | Customer business/shop name | "Ali Paint House", "ABC Store" |
| 2 | Customer Type | Dropdown | ✓ | Type of customer | "Retailor", "Wholesaler", or "Random" |
| 3 | Customer Display Name | Text | ✓ | Display name for customer | "Ali Asad", "John Doe" |
| 4 | Customer Email | Email | ✓ | Customer email address | "ali@gmail.com", "test@example.com" |
| 5 | Customer Phone Number | Text | ✓ | Customer primary phone | "3001579090", "03001234567" |
| 6 | Currency | Dropdown | ✓ | Currency for transactions | "PKR", "USD", or "Random" |
| 7 | Payment Terms | Dropdown | ✓ | Payment terms | "Cash on Delivery (COD)", "Net 30", or "Random" |
| 8 | Tax Rate(%) | Number | Optional | Tax rate percentage | "5", "18", "" (empty) |
| 9 | Price List | Dropdown | ✓ | Price list to use | "Price list 6", or "Random" |
| 10 | Attention | Text | ✓ | Attention to person | "Mr. Ali", "Ms. Sarah" |
| 11 | Address 1 | Text | ✓ | Primary address | "House 123, Street 5", "Office Building" |
| 12 | Address 2 | Text | Optional | Secondary address | "Near Plaza", "" (empty) |
| 13 | Country/Region | Dropdown | ✓ | Country or region | "Pakistan", "Random" |
| 14 | State | Dropdown | ✓ | State/province | "Punjab", "Random" |
| 15 | City | Dropdown | ✓ | City name | "Lahore", "Random" |
| 16 | Zip Code | Text | Optional | Postal/ZIP code | "54000", "" (empty) |
| 17 | Phone Number | Text | Optional | Warehouse phone number | "3001579090", "" (empty) |
| 18 | Email | Email | Optional | Contact email | "ali@gmail.com", "" (empty) |
| 19 | Contact Person | Text | ✓ | Contact person name | "Ali Asad", "Manager Name" |
| 20 | Contact Phone Number | Text | ✓ | Contact person phone | "3001579090", "03001234567" |
| 21 | Remarks | Text | Optional | Additional remarks | "Valued customer", "" (empty) |
| 22 | Account Head | Dropdown | ✓ | Account head | "Random" |
| 23 | Opening Balance Type | Dropdown | ✓ | Balance type | "Debit", "Credit", or "Random" |
| 24 | Opening Balance | Number | ✓ | Opening balance amount | "10000", "0" |
| 25 | NTN | Text | Optional | National Tax Number | "1234567", "" (empty) |

## Sample Data Row

```
Ali Paint House | Retailor | Ali Asad | ali@gmail.com | 3001579090 | PKR | Cash on Delivery (COD) | 5 | Price list 6 | Mr. Ali | House 123, Street 5 | Near Plaza | Random | Random | Random | 54000 | 3001579090 | ali@gmail.com | Ali Asad | 3001579090 | Valued customer | Random | Random | 10000 | 
```

## Important Notes

### Random Selection
- Use "Random" in dropdown fields to automatically select a random option from available choices
- This is useful for testing with different variations

### Optional Fields
- Optional fields can be left empty (blank cell)
- The automation will skip empty optional fields
- Required fields marked with ✓ must have values

### Phone Number Format
- Pakistan format: 10 digits (e.g., 3001579090)
- Include country code if needed

### Email Format
- Must be valid email format: name@domain.com
- Can use test emails like: test1@gmail.com, customer@example.com

### Opening Balance
- Must be a number (can be 0 for new customers)
- Positive numbers only

### Tax Rate
- Enter as percentage number without % symbol
- Example: 5 (for 5%), 18 (for 18%)

## Creating Multiple Test Cases

Add multiple rows (starting from row 2) with different data combinations:

**Example:**
```
Row 1: Headers
Row 2: Ali Paint House, Retailor, Ali Asad, ali@gmail.com, 3001579090, ...
Row 3: ABC Electronics, Wholesaler, Ahmed Khan, ahmed@example.com, 3211234567, ...
Row 4: XYZ Trading, Retailor, Sara Ali, sara@example.com, 3451234567, ...
```

Each row will be executed as a separate test case.

## Opening the Excel File

1. Navigate to: `devpos/src/test/resources/testdata/`
2. Open: `customers.xlsx`
3. Go to sheet: **Customers**
4. Row 1: Column headers (already set up)
5. Row 2+: Add your test data

## Running the Tests

After setting up the Excel file:

```bash
# Run all data-driven tests including customers
mvn test -Dsurefire.suiteXmlFiles=src/test/resources/testng-data-driven.xml

# Run only customer tests
mvn test -Dtest=CustomerDataDrivenTest
```

## Troubleshooting

### If dropdown values don't match:
- Use "Random" to let the test select any available option
- Log into the application manually to check exact dropdown values

### If fields are not found:
- Check that you're using the exact column names from the table above
- Ensure there are no extra spaces in headers

### If test data is not picked up:
- Verify the sheet name is exactly "Customers" (case-sensitive)
- Check that the Excel file is in the correct location
- Make sure row 1 contains headers and data starts from row 2

## Field Mapping Summary

The test reads data from Excel and maps it to the web form fields:

**Basic Information Section:**
- Customer Title → Title field
- Customer Type → Type dropdown
- Customer Display Name → Display Name field
- Customer Email → Email field
- Customer Phone Number → Phone field

**Customer Details Section:**
- Currency → Currency dropdown
- Payment Terms → Payment Terms dropdown
- Tax Rate(%) → Tax Rate field
- Price List → Price List dropdown

**Customer Warehouse Address Section:**
- Attention → Attention field
- Address 1 → Address 1 textarea
- Address 2 → Address 2 textarea
- Country/Region → Country dropdown
- State → State dropdown
- City → City dropdown
- Zip Code → Zip Code field
- Phone Number → Warehouse Phone field

**Customer Contact Section:**
- Email → Contact Email field
- Contact Person → Contact Person field
- Contact Phone Number → Contact Phone field
- Remarks → Remarks textarea

**Customer Account Info Section:**
- Account Head → Account Head dropdown
- Opening Balance Type → Opening Balance Type dropdown
- Opening Balance → Opening Balance field
- NTN → NTN field

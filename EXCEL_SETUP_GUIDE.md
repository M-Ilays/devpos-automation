# Quick Start: Create Excel Test Data File

## Step 1: Create the Folder
1. In your project, navigate to: `src/test/resources/`
2. Create a new folder named: `testdata`
3. Full path should be: `src/test/resources/testdata/`

## Step 2: Create Excel File
1. Open Microsoft Excel (or Google Sheets)
2. Create a new workbook
3. Save it as: **`TestData.xlsx`**
4. Place it in: `src/test/resources/testdata/TestData.xlsx`

---

## Step 3: Create Sheet 1 - LoginData

**Sheet Name:** `LoginData`

**Create these columns (Row 1 - Header):**

| A | B | C | D | E | F |
|---|---|---|---|---|---|
| TestCase | Username | Password | ExpectedResult | Run | Result |

**Add test data (starting from Row 2):**

| TestCase | Username | Password | ExpectedResult | Run | Result |
|----------|----------|----------|----------------|-----|--------|
| Valid Login | ilyasqa@devpos.com | dtf123 | Success | Yes | |
| Invalid Password | ilyasqa@devpos.com | wrong123 | Fail | Yes | |
| Invalid Username | invalid@devpos.com | dtf123 | Fail | Yes | |

---

## Step 4: Create Sheet 2 - BrandData

**Sheet Name:** `BrandData`

**Create these columns (Row 1 - Header):**

| A | B | C | D | E | F |
|---|---|---|---|---|---|
| TestCase | BrandName | Description | ExpectedResult | Run | Result |

**Add test data (starting from Row 2):**

| TestCase | BrandName | Description | ExpectedResult | Run | Result |
|----------|-----------|-------------|----------------|-----|--------|
| Create Samsung Brand | Samsung | South Korean electronics | Success | Yes | |
| Create Apple Brand | Apple | American technology | Success | Yes | |
| Create Sony Brand | Sony | Japanese electronics | Success | Yes | |

---

## Step 5: Create Sheet 3 - ProductData

**Sheet Name:** `ProductData`

**Create these columns (Row 1 - Header):**

| A | B | C | D | E | F | G | H | I | J | K | L | M | N |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| TestCase | ProductName | SKU | Model | Category | Subcategory | Brand | Features | Description | BasePrice | RetailPrice | ExpectedResult | Run | Result |

**Add test data (starting from Row 2):**

| TestCase | ProductName | SKU | Model | Category | Subcategory | Brand | Features | Description | BasePrice | RetailPrice | ExpectedResult | Run | Result |
|----------|------------|-----|-------|----------|-------------|-------|----------|-------------|-----------|-------------|----------------|-----|--------|
| Create Gaming Laptop | Gaming Laptop Pro | | GLP-X1 | Electronics | Laptops | Huawei | High-performance processor | Professional gaming laptop | 1299.99 | 1499.99 | Success | Yes | |
| Create Business Laptop | Business Pro | | BP-2025 | Electronics | Laptops | Samsung | Intel i7, 16GB RAM | Business laptop | 999.99 | 1199.99 | Success | Yes | |

**Note:** Leave SKU column empty (column C) - it will be auto-generated with timestamp

---

## Step 6: Save the File
1. Save the Excel file
2. Ensure it's in the correct location: `src/test/resources/testdata/TestData.xlsx`
3. Ensure all 3 sheets are created: `LoginData`, `BrandData`, `ProductData`

---

## Step 7: Run the Tests

### Run Login Tests:
```bash
mvn test -Dtest=LoginDataDrivenTest
```

### Run Brand Tests:
```bash
mvn test -Dtest=BrandDataDrivenTest
```

### Run Product Tests:
```bash
mvn test -Dtest=ProductDataDrivenTest
```

### Run All Data-Driven Tests:
```bash
mvn test -Dtest=*DataDrivenTest
```

---

## Important Notes:

✅ **Column names must match exactly** (case-sensitive)  
✅ **Sheet names must match exactly**  
✅ **Run column:** Use "Yes" to execute, anything else to skip  
✅ **Result column:** Leave empty - will be filled by framework  
✅ **SKU column:** Leave empty for auto-generation  

---

## Checklist:

- [ ] Created `src/test/resources/testdata/` folder
- [ ] Created `TestData.xlsx` file
- [ ] Created `LoginData` sheet with 6 columns
- [ ] Created `BrandData` sheet with 6 columns
- [ ] Created `ProductData` sheet with 14 columns
- [ ] Added sample test data to all sheets
- [ ] Set `Run` column to "Yes" for tests to execute
- [ ] Saved the file
- [ ] File location: `src/test/resources/testdata/TestData.xlsx`

---

## Example Screenshot Guide:

### LoginData Sheet should look like:
```
Row 1: | TestCase | Username | Password | ExpectedResult | Run | Result |
Row 2: | Valid Login | ilyasqa@devpos.com | dtf123 | Success | Yes | |
Row 3: | Invalid Password | ilyasqa@devpos.com | wrong123 | Fail | Yes | |
```

### BrandData Sheet should look like:
```
Row 1: | TestCase | BrandName | Description | ExpectedResult | Run | Result |
Row 2: | Create Samsung Brand | Samsung | South Korean electronics | Success | Yes | |
Row 3: | Create Apple Brand | Apple | American technology | Success | Yes | |
```

### ProductData Sheet should look like:
```
Row 1: | TestCase | ProductName | SKU | Model | Category | Subcategory | Brand | Features | Description | BasePrice | RetailPrice | ExpectedResult | Run | Result |
Row 2: | Create Gaming Laptop | Gaming Laptop Pro | | GLP-X1 | Electronics | Laptops | Huawei | High-performance | Gaming laptop | 1299.99 | 1499.99 | Success | Yes | |
```

---

## Troubleshooting:

**Error: File not found**
- Check the path is exactly: `src/test/resources/testdata/TestData.xlsx`
- Make sure you're running from project root directory

**Error: Sheet not found**
- Check sheet name spelling (case-sensitive)
- Ensure sheets exist in the Excel file

**Error: Column not found**
- Verify column names match exactly
- Check for extra spaces in column names
- First row should be headers

**No tests running**
- Check `Run` column is set to "Yes"
- Verify Excel file is saved

---

🎉 **You're all set! Your data-driven testing framework is ready to use!**

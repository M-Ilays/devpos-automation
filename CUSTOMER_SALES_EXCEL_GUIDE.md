# Customer Sales Excel Structure Guide

## Sheet Name: "Customer Sales"

### Format: Paired-Row Structure
- **Odd rows (0, 2, 4, etc.)**: Field Names
- **Even rows (1, 3, 5, etc.)**: Field Values + "Yes" marker

---

## Fields to Include in Excel

### Section 1: Basic Information (Rows 0-1)
**Row 0 (Field Names):**
- Column A: Customer*
- Column B: Customer Warehouse Address*
- Column C: Reference No
- Column D: Sales Date*
- Column E: Expected Shipment Date
- Column F: Yes/Run (marker column)

**Row 1 (Values):**
- Column A: Ali Paint House (or any customer name)
- Column B: Warehouse 1 (or any warehouse address)
- Column C: REF-001
- Column D: Today (or date like 02/04/2026)
- Column E: 02/10/2026
- Column F: Yes

---

### Section 2: Payment & Delivery (Rows 2-3)
**Row 2 (Field Names):**
- Column A: Payment Terms*
- Column B: Delivery Method*
- Column C: Sales Person*
- Column D: Yes/Run

**Row 3 (Values):**
- Column A: Due on Receipt
- Column B: Delivery Method 1
- Column C: Sales Person 1
- Column D: Yes

---

### Section 3: Description Fields (Rows 4-5)
**Row 4 (Field Names):**
- Column A: Description
- Column B: Customer Note
- Column C: Terms & Conditions
- Column D: Yes/Run

**Row 5 (Values):**
- Column A: Sales order for testing
- Column B: Please deliver on time
- Column C: Standard terms apply
- Column D: Yes

---

### Section 4: Product Information (Rows 6-7)
**Row 6 (Field Names):**
- Column A: Select Price List
- Column B: Product
- Column C: Quantity
- Column D: Sale Rate
- Column E: Discount
- Column F: Tax %
- Column G: Yes/Run

**Row 7 (Values):**
- Column A: price list 7 (or Random)
- Column B: Product 1 (or Random)
- Column C: 10
- Column D: 500
- Column E: 5
- Column F: 5
- Column G: Yes

---

### Section 5: Summary Fields (Rows 8-9)
**Row 8 (Field Names):**
- Column A: Shipping Charges
- Column B: Adjusted Amount
- Column C: Round Off Value
- Column D: Yes/Run

**Row 9 (Values):**
- Column A: 100
- Column B: 50
- Column C: 10
- Column D: Yes

---

## Important Notes:

1. **Asterisk (*) = Mandatory Field**
   - Customer*
   - Customer Warehouse Address*
   - Sales Date*
   - Payment Terms*
   - Delivery Method*
   - Sales Person*

2. **"Yes" Marker**
   - Put "Yes" in ANY cell of the value row
   - The parser checks ALL cells in the row
   - If "Yes" is found, that section's data will be used

3. **Date Format**
   - Use "Today" for current date
   - Or use format: MM/DD/YYYY (e.g., 02/04/2026)

4. **Dropdown Fields**
   - Use "Random" to select first available option
   - Or specify exact value from dropdown

5. **Optional Fields**
   - Leave blank or omit if not needed
   - Test will skip empty fields

---

## Example Excel Layout:

```
Row 0:  | Customer* | Customer Warehouse Address* | Reference No | Sales Date* | Expected Shipment Date | Yes |
Row 1:  | Ali Paint House | Warehouse 1 | REF-001 | Today | 02/10/2026 | Yes |

Row 2:  | Payment Terms* | Delivery Method* | Sales Person* | Yes |
Row 3:  | Due on Receipt | Delivery Method 1 | Sales Person 1 | Yes |

Row 4:  | Description | Customer Note | Terms & Conditions | Yes |
Row 5:  | Sales order test | Deliver on time | Standard terms | Yes |

Row 6:  | Select Price List | Product | Quantity | Sale Rate | Discount | Tax % | Yes |
Row 7:  | price list 7 | Product 1 | 10 | 500 | 5 | 5 | Yes |

Row 8:  | Shipping Charges | Adjusted Amount | Round Off Value | Yes |
Row 9:  | 100 | 50 | 10 | Yes |
```

---

## How to Run the Test:

Once your Excel is ready, run:

```bash
mvn test -Dtest=CustomerSalesDataDrivenTest
```

The test will:
1. Login to application
2. Navigate to Sales → Customer Sales
3. Click "New" button
4. Fill all fields from Excel
5. Submit form
6. Run 7-level validation:
   - Check for error messages
   - Check for red borders
   - Verify required fields filled
   - Check URL changed from /add
   - Look for success message
   - Verify redirect
   - Take screenshot on failure
7. Report PASS/FAIL accurately

---

## Field Mapping from Form Inspection:

| Excel Field Name | Form Field Name | Type |
|-----------------|----------------|------|
| Customer* | react-select-2-input | Dropdown |
| Customer Warehouse Address* | react-select-3-input | Dropdown |
| Sales Order No | distributorSaleOrder.salesOrderNumber | Auto-generated |
| Reference No | distributorSaleOrder.referenceNumber | Text |
| Sales Date* | distributorSaleOrder.salesDate | Date |
| Expected Shipment Date | distributorSaleOrder.expectedShippmentDate | Date |
| Payment Terms* | react-select-4-input | Dropdown |
| Delivery Method* | react-select-5-input | Dropdown |
| Sales Person* | react-select-6-input | Dropdown |
| Description | distributorSaleOrder.description | Textarea |
| Customer Note | distributorSaleOrder.customerNote | Textarea |
| Terms & Conditions | distributorSaleOrder.termsAndCondition | Textarea |
| Select Price List | react-select-7-input | Dropdown |
| Product | react-select-8-input | Dropdown |
| Quantity | distributorSaleOrderLineItem.0.quantity | Number |
| Sale Rate | distributorSaleOrderLineItem.0.saleRate | Text |
| Discount | distributorSaleOrderLineItem.0.discount | Number |
| Tax % | distributorSaleOrderLineItem.0.tax | Number |
| Amount | distributorSaleOrderLineItem.0.totalAmount | Calculated |
| Shipping Charges | distributorSaleOrder.shippingCharges | Number |
| Adjusted Amount | distributorSaleOrder.adjustedAmount | Number |
| Round Off Value | distributorSaleOrder.roundOffValue | Number |
| Total Amount | distributorSaleOrder.total | Calculated |

---

## Validation System (Same as Customer Module):

✅ **7-Level Validation:**
1. Error message detection (text)
2. Red border detection (CSS classes)
3. Empty required field checking
4. URL validation (still on /add = failure)
5. Success message detection
6. Redirect verification
7. Screenshot on failure

---

## Ready to Test!

After creating the Excel sheet with the structure above, you can run the test and it will automatically:
- Read your data
- Fill all fields
- Submit the form
- Verify success/failure accurately
- Report results with detailed logs

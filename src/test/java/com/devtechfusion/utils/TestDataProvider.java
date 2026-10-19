package com.devtechfusion.utils;

import org.testng.annotations.DataProvider;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Data Provider class for TestNG
 * Provides test data from Excel files
 */
public class TestDataProvider {

    /**
     * Data provider for Login tests
     * Reads data from LoginData sheet
     */
    @DataProvider(name = "LoginData")
    public static Object[][] getLoginData() {
        String excelPath = "src/test/resources/testdata/TestData.xlsx";
        ExcelReader excel = new ExcelReader(excelPath);
        excel.setSheet("LoginData");
        
        List<Map<String, String>> testData = excel.getTestCasesToRun();
        Object[][] data = new Object[testData.size()][1];
        
        for (int i = 0; i < testData.size(); i++) {
            data[i][0] = testData.get(i);
        }
        
        excel.close();
        return data;
    }

    /**
     * Data provider for Brand tests
     * Reads data from BrandData sheet
     */
    @DataProvider(name = "BrandData")
    public static Object[][] getBrandData() {
        String excelPath = "src/test/resources/testdata/TestData.xlsx";
        ExcelReader excel = new ExcelReader(excelPath);
        excel.setSheet("BrandData");
        
        List<Map<String, String>> testData = excel.getTestCasesToRun();
        Object[][] data = new Object[testData.size()][1];
        
        for (int i = 0; i < testData.size(); i++) {
            data[i][0] = testData.get(i);
        }
        
        excel.close();
        return data;
    }

    /**
     * Data provider for Product tests
     * Reads data from ProductData sheet
     */
    @DataProvider(name = "ProductData")
    public static Object[][] getProductData() {
        String excelPath = "src/test/resources/testdata/TestData.xlsx";
        ExcelReader excel = new ExcelReader(excelPath);
        excel.setSheet("ProductData");
        
        List<Map<String, String>> testData = excel.getTestCasesToRun();
        Object[][] data = new Object[testData.size()][1];
        
        for (int i = 0; i < testData.size(); i++) {
            data[i][0] = testData.get(i);
        }
        
        excel.close();
        return data;
    }

    /**
     * Data provider for Warehouse tests
     * Reads data from Warehouses sheet
     */
    @DataProvider(name = "WarehouseData")
    public static Object[][] getWarehouseData() {
        String excelPath = "src/test/resources/testdata/TestData.xlsx";
        ExcelReader excel = new ExcelReader(excelPath);
        excel.setSheet("Warehouses");
        
        List<Map<String, String>> testData = excel.getTestCasesToRun();
        Object[][] data = new Object[testData.size()][1];
        
        for (int i = 0; i < testData.size(); i++) {
            data[i][0] = testData.get(i);
        }
        
        excel.close();
        return data;
    }

    /**
     * Data provider for Adjustment tests
     * Reads data from Adjustments sheet
     */
    @DataProvider(name = "AdjustmentData")
    public static Object[][] getAdjustmentData() {
        String excelPath = "src/test/resources/testdata/TestData.xlsx";
        ExcelReader excel = new ExcelReader(excelPath);
        excel.setSheet("Adjustments(Stock-In)");
        
        List<Map<String, String>> testData = excel.getTestCasesToRun();
        Object[][] data = new Object[testData.size()][1];
        
        for (int i = 0; i < testData.size(); i++) {
            data[i][0] = testData.get(i);
        }
        
        excel.close();
        return data;
    }

    /**
     * Data provider for Stock Out Adjustment tests
     * Reads data from Adjustments(Stock-Out) sheet
     */
    @DataProvider(name = "StockOutData")
    public static Object[][] getStockOutData() {
        String excelPath = "src/test/resources/testdata/TestData.xlsx";
        ExcelReader excel = new ExcelReader(excelPath);
        excel.setSheet("Adjustments(Stock-Out)");
        
        List<Map<String, String>> testData = excel.getTestCasesToRun();
        Object[][] data = new Object[testData.size()][1];
        
        for (int i = 0; i < testData.size(); i++) {
            data[i][0] = testData.get(i);
        }
        
        excel.close();
        return data;
    }

    /**
     * Data provider for Stock Transfer tests
     * Reads data from Stock Transfer sheet
     */
    @DataProvider(name = "StockTransferData")
    public static Object[][] getStockTransferData() {
        String excelPath = "src/test/resources/testdata/TestData.xlsx";
        ExcelReader excel = new ExcelReader(excelPath);
        excel.setSheet("Stock Transfer");
        
        List<Map<String, String>> testData = excel.getTestCasesToRun();
        Object[][] data = new Object[testData.size()][1];
        
        for (int i = 0; i < testData.size(); i++) {
            data[i][0] = testData.get(i);
        }
        
        excel.close();
        return data;
    }

    /**
     * Data provider for Customer tests
     * Reads data from Customers sheet
     */
    /**
     * Data provider for Customer tests
     * Reads data from Customers sheet with sectioned format
     */
    @DataProvider(name = "CustomerData")
    public static Object[][] getCustomerData() {
        String excelPath = "src/test/resources/testdata/TestData.xlsx";
        System.out.println("=== Reading Customer data from: " + excelPath);
        
        try {
            org.apache.poi.ss.usermodel.Workbook workbook = org.apache.poi.ss.usermodel.WorkbookFactory.create(new java.io.File(excelPath));
            org.apache.poi.ss.usermodel.Sheet sheet = workbook.getSheet("Customers");
            
            Map<String, String> testData = new HashMap<>();
            int sectionsFound = 0;
            
            System.out.println("=== Reading Excel directly, processing paired rows");
            
            // Read rows in pairs: odd rows = field names, even rows = values
            for (int i = 0; i < 10; i += 2) { // 5 sections, 10 rows total
                org.apache.poi.ss.usermodel.Row nameRow = sheet.getRow(i);
                org.apache.poi.ss.usermodel.Row valueRow = sheet.getRow(i + 1);
                
                if (nameRow == null || valueRow == null) continue;
                
                System.out.println("\n=== Section " + ((i/2) + 1) + ": Row " + (i+1) + " + Row " + (i+2));
                
                // Check if this section has "Yes" in any cell
                boolean hasYes = false;
                for (org.apache.poi.ss.usermodel.Cell cell : valueRow) {
                    if (cell != null && cell.getCellType() == org.apache.poi.ss.usermodel.CellType.STRING) {
                        String val = cell.getStringCellValue();
                        if (val != null && (val.trim().equalsIgnoreCase("Yes") || val.trim().equalsIgnoreCase("Y"))) {
                            hasYes = true;
                            System.out.println("    Found Yes in column " + cell.getColumnIndex());
                            break;
                        }
                    }
                }
                
                if (hasYes) {
                    sectionsFound++;
                    System.out.println("    ✓ Including this section");
                    
                    // Map field names to values by column position
                    int lastColumn = Math.max(nameRow.getLastCellNum(), valueRow.getLastCellNum());
                    for (int col = 0; col < lastColumn; col++) {
                        org.apache.poi.ss.usermodel.Cell nameCell = nameRow.getCell(col);
                        org.apache.poi.ss.usermodel.Cell valueCell = valueRow.getCell(col);
                        
                        String fieldName = (nameCell != null && nameCell.getCellType() == org.apache.poi.ss.usermodel.CellType.STRING) ? nameCell.getStringCellValue() : "";
                        String fieldValue = "";
                        
                        if (valueCell != null) {
                            if (valueCell.getCellType() == org.apache.poi.ss.usermodel.CellType.STRING) {
                                fieldValue = valueCell.getStringCellValue();
                            } else if (valueCell.getCellType() == org.apache.poi.ss.usermodel.CellType.NUMERIC) {
                                fieldValue = String.valueOf((long)valueCell.getNumericCellValue());
                            }
                        }
                        
                        // Skip empty, "Yes", "Run" values
                        if (fieldName != null && !fieldName.trim().isEmpty() 
                            && fieldValue != null && !fieldValue.trim().isEmpty()
                            && !fieldValue.trim().equalsIgnoreCase("Yes")
                            && !fieldValue.trim().equalsIgnoreCase("Y")
                            && !fieldValue.trim().equalsIgnoreCase("Run")) {
                            
                            testData.put(fieldName.trim(), fieldValue.trim());
                            System.out.println("    " + fieldName.trim() + " = " + fieldValue.trim());
                        }
                    }
                } else {
                    System.out.println("    ✗ Skipping (no Yes found)");
                }
            }
            
            System.out.println("\n=== Collected " + sectionsFound + " sections with " + testData.size() + " fields");
            
            try {
                workbook.close();
            } catch (Exception e) {
                // Ignore close errors if file is open in Excel
            }
            
            List<Map<String, String>> testCases = new ArrayList<>();
            if (!testData.isEmpty()) {
                testCases.add(testData);
            }
            
            Object[][] data = new Object[testCases.size()][1];
            for (int i = 0; i < testCases.size(); i++) {
                data[i][0] = testCases.get(i);
            }
            
            return data;
            
        } catch (Exception e) {
            e.printStackTrace();
            return new Object[0][0];
        }
    }
    
    /**
     * Data provider for Customer Sales tests
     * Reads data from Customer Sales sheet with paired-row format
     */
    @DataProvider(name = "customerSalesData")
    public static Object[][] getCustomerSalesData() {
        try {
            String excelPath = "src/test/resources/testdata/TestData.xlsx";
            System.out.println("\n=== Reading Excel directly, processing paired rows");
            
            // Use Apache POI directly
            org.apache.poi.ss.usermodel.Workbook workbook = 
                org.apache.poi.ss.usermodel.WorkbookFactory.create(new java.io.File(excelPath));
            org.apache.poi.ss.usermodel.Sheet sheet = workbook.getSheet("Customer Sales");
            
            if (sheet == null) {
                System.out.println("❌ ERROR: Sheet 'Customer Sales' not found!");
                System.out.println("Available sheets in workbook:");
                for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                    System.out.println("  - " + workbook.getSheetName(i));
                }
                workbook.close();
                return new Object[0][0];
            }
            
            System.out.println("✓ Found 'Customer Sales' sheet with " + (sheet.getLastRowNum() + 1) + " rows");
            
            Map<String, String> testData = new HashMap<>();
            
            // Process rows in pairs (0+1, 2+3, 4+5, etc.)
            for (int i = 0; i < sheet.getLastRowNum(); i += 2) {
                org.apache.poi.ss.usermodel.Row nameRow = sheet.getRow(i);
                org.apache.poi.ss.usermodel.Row valueRow = sheet.getRow(i + 1);
                
                if (nameRow == null || valueRow == null) {
                    System.out.println("=== Row " + i + " or " + (i + 1) + " is null, skipping");
                    continue;
                }
                
                // Check if this row has "Yes" marker
                boolean hasYes = false;
                System.out.println("=== Checking Row " + (i + 1) + " for 'Yes' marker...");
                for (org.apache.poi.ss.usermodel.Cell cell : valueRow) {
                    if (cell == null) continue;
                    
                    String cellValue = "";
                    if (cell.getCellType() == org.apache.poi.ss.usermodel.CellType.STRING) {
                        cellValue = cell.getStringCellValue();
                    } else if (cell.getCellType() == org.apache.poi.ss.usermodel.CellType.NUMERIC) {
                        cellValue = String.valueOf((int) cell.getNumericCellValue());
                    }
                    
                    System.out.println("    Cell " + cell.getColumnIndex() + ": '" + cellValue + "'");
                    
                    if ("Yes".equalsIgnoreCase(cellValue) || "Y".equalsIgnoreCase(cellValue)) {
                        hasYes = true;
                        System.out.println("    ✓ Found 'Yes' marker!");
                        break;
                    }
                }
                
                if (!hasYes) {
                    System.out.println("    ✗ No 'Yes' marker found in this row, skipping section");
                    continue;
                }
                
                System.out.println("=== Section: Row " + i + " + Row " + (i + 1) + " - Found Yes ✓");
                
                // Map columns by position
                for (int col = 0; col < nameRow.getLastCellNum(); col++) {
                    org.apache.poi.ss.usermodel.Cell nameCell = nameRow.getCell(col);
                    org.apache.poi.ss.usermodel.Cell valueCell = valueRow.getCell(col);
                    
                    if (nameCell == null || valueCell == null) {
                        continue;
                    }
                    
                    String fieldName = "";
                    if (nameCell.getCellType() == org.apache.poi.ss.usermodel.CellType.STRING) {
                        fieldName = nameCell.getStringCellValue();
                    }
                    
                    String fieldValue = "";
                    if (valueCell.getCellType() == org.apache.poi.ss.usermodel.CellType.STRING) {
                        fieldValue = valueCell.getStringCellValue();
                    } else if (valueCell.getCellType() == org.apache.poi.ss.usermodel.CellType.NUMERIC) {
                        fieldValue = String.valueOf((int) valueCell.getNumericCellValue());
                    }
                    
                    // Filter out "Yes", "Y", "Run" markers
                    if (fieldName != null && !fieldName.trim().isEmpty() && 
                        !fieldValue.equalsIgnoreCase("Yes") && 
                        !fieldValue.equalsIgnoreCase("Y") &&
                        !fieldValue.equalsIgnoreCase("Run")) {
                        testData.put(fieldName.trim(), fieldValue.trim());
                        System.out.println("    " + fieldName.trim() + " = " + fieldValue.trim());
                    }
                }
            }
            
            workbook.close();
            
            List<Map<String, String>> testCases = new ArrayList<>();
            if (!testData.isEmpty()) {
                testCases.add(testData);
            }
            
            Object[][] data = new Object[testCases.size()][1];
            for (int i = 0; i < testCases.size(); i++) {
                data[i][0] = testCases.get(i);
            }
            
            return data;
            
        } catch (Exception e) {
            e.printStackTrace();
            return new Object[0][0];
        }
    }

    /**
     * Generic data provider - reads from any sheet
     * @param sheetName Name of the sheet to read
     * @return Test data as Object array
     */
    public static Object[][] getDataFromSheet(String sheetName) {
        String excelPath = "src/test/resources/testdata/TestData.xlsx";
        ExcelReader excel = new ExcelReader(excelPath);
        excel.setSheet(sheetName);
        
        List<Map<String, String>> testData = excel.getTestCasesToRun();
        Object[][] data = new Object[testData.size()][1];
        
        for (int i = 0; i < testData.size(); i++) {
            data[i][0] = testData.get(i);
        }
        
        excel.close();
        return data;
    }

    /**
     * Get all data from sheet (without Run filter)
     * @param sheetName Name of the sheet
     * @return All test data
     */
    public static Object[][] getAllDataFromSheet(String sheetName) {
        String excelPath = "src/test/resources/testdata/TestData.xlsx";
        ExcelReader excel = new ExcelReader(excelPath);
        excel.setSheet(sheetName);
        
        List<Map<String, String>> testData = excel.getAllData();
        Object[][] data = new Object[testData.size()][1];
        
        for (int i = 0; i < testData.size(); i++) {
            data[i][0] = testData.get(i);
        }
        
        excel.close();
        return data;
    }
}

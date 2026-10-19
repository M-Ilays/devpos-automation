package com.devtechfusion.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class for reading and writing Excel files
 * Supports .xlsx format
 */
public class ExcelReader {
    
    private String filePath;
    private Workbook workbook;
    private Sheet sheet;
    private FileInputStream fileInputStream;

    /**
     * Constructor to initialize Excel file
     * @param filePath Path to Excel file
     */
    public ExcelReader(String filePath) {
        this.filePath = filePath;
        try {
            fileInputStream = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fileInputStream);
        } catch (IOException e) {
            System.err.println("Error loading Excel file: " + filePath);
            e.printStackTrace();
        }
    }

    /**
     * Set the active sheet by name
     * @param sheetName Name of the sheet
     */
    public void setSheet(String sheetName) {
        sheet = workbook.getSheet(sheetName);
        if (sheet == null) {
            System.err.println("Sheet '" + sheetName + "' not found!");
            System.err.println("Available sheets in Excel file:");
            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                System.err.println("  - " + workbook.getSheetName(i));
            }
        }
    }

    /**
     * Set the active sheet by index
     * @param sheetIndex Index of the sheet (0-based)
     */
    public void setSheet(int sheetIndex) {
        sheet = workbook.getSheetAt(sheetIndex);
    }

    /**
     * Get cell data as String
     * @param rowNum Row number (0-based)
     * @param colNum Column number (0-based)
     * @return Cell value as String
     */
    public String getCellData(int rowNum, int colNum) {
        try {
            Row row = sheet.getRow(rowNum);
            if (row == null) return "";
            
            Cell cell = row.getCell(colNum);
            if (cell == null) return "";
            
            return getCellValueAsString(cell);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Get cell data using column name
     * @param columnName Name of the column (from header row)
     * @param rowNum Row number (0-based, excluding header)
     * @return Cell value as String
     */
    public String getCellData(String columnName, int rowNum) {
        int colNum = getColumnIndex(columnName);
        if (colNum == -1) {
            System.err.println("Column '" + columnName + "' not found!");
            return "";
        }
        return getCellData(rowNum + 1, colNum); // +1 because row 0 is header
    }

    /**
     * Convert cell value to String regardless of cell type
     */
    private String getCellValueAsString(Cell cell) {
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    // Return number as string without decimals if it's a whole number
                    double numValue = cell.getNumericCellValue();
                    if (numValue == (long) numValue) {
                        return String.valueOf((long) numValue);
                    } else {
                        return String.valueOf(numValue);
                    }
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            case BLANK:
                return "";
            default:
                return "";
        }
    }

    /**
     * Get column index by column name
     * @param columnName Name of the column
     * @return Column index (0-based), -1 if not found
     */
    private int getColumnIndex(String columnName) {
        Row headerRow = sheet.getRow(0);
        if (headerRow == null) return -1;
        
        for (Cell cell : headerRow) {
            if (cell.getStringCellValue().trim().equalsIgnoreCase(columnName.trim())) {
                return cell.getColumnIndex();
            }
        }
        return -1;
    }

    /**
     * Get total number of rows (excluding header)
     * @return Row count
     */
    public int getRowCount() {
        return sheet.getLastRowNum(); // Returns last row index
    }

    /**
     * Get total number of columns
     * @return Column count
     */
    public int getColumnCount() {
        Row row = sheet.getRow(0);
        if (row == null) return 0;
        return row.getLastCellNum();
    }

    /**
     * Get all data from sheet as List of Maps
     * Each Map represents a row with column names as keys
     * @return List of row data
     */
    public List<Map<String, String>> getAllData() {
        List<Map<String, String>> data = new ArrayList<>();
        
        Row headerRow = sheet.getRow(0);
        if (headerRow == null) return data;
        
        // Get header names
        List<String> headers = new ArrayList<>();
        for (Cell cell : headerRow) {
            headers.add(cell.getStringCellValue().trim());
        }
        
        // Read each data row
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            if (row == null) continue;
            
            Map<String, String> rowData = new HashMap<>();
            for (int j = 0; j < headers.size(); j++) {
                String header = headers.get(j);
                Cell cell = row.getCell(j);
                String value = cell == null ? "" : getCellValueAsString(cell);
                rowData.put(header, value);
            }
            data.add(rowData);
        }
        
        return data;
    }

    /**
     * Get filtered data based on condition
     * @param columnName Column to filter
     * @param value Value to match
     * @return List of matching rows
     */
    public List<Map<String, String>> getFilteredData(String columnName, String value) {
        List<Map<String, String>> allData = getAllData();
        List<Map<String, String>> filteredData = new ArrayList<>();
        
        for (Map<String, String> row : allData) {
            if (row.get(columnName) != null && row.get(columnName).equals(value)) {
                filteredData.add(row);
            }
        }
        
        return filteredData;
    }

    /**
     * Get data for rows where "Run" column is "Yes" or "RunMode" column is "Y"
     * @return List of rows marked for execution
     */
    public List<Map<String, String>> getTestCasesToRun() {
        List<Map<String, String>> allData = getAllData();
        List<Map<String, String>> testCases = new ArrayList<>();
        
        for (Map<String, String> row : allData) {
            // Support both "Run"="Yes" and "RunMode"="Y" formats
            String runValue = row.get("Run");
            String runModeValue = row.get("RunMode");
            
            boolean shouldRun = false;
            
            // Check "Run" column with "Yes" or "Y"
            if (runValue != null && (runValue.equalsIgnoreCase("Yes") || runValue.equalsIgnoreCase("Y"))) {
                shouldRun = true;
            }
            
            // Check "RunMode" column with "Yes" or "Y"
            if (runModeValue != null && (runModeValue.equalsIgnoreCase("Yes") || runModeValue.equalsIgnoreCase("Y"))) {
                shouldRun = true;
            }
            
            if (shouldRun) {
                testCases.add(row);
            }
        }
        
        return testCases;
    }

    /**
     * Write data to a cell
     * @param rowNum Row number (0-based)
     * @param colNum Column number (0-based)
     * @param data Data to write
     */
    public void setCellData(int rowNum, int colNum, String data) {
        try {
            Row row = sheet.getRow(rowNum);
            if (row == null) {
                row = sheet.createRow(rowNum);
            }
            
            Cell cell = row.getCell(colNum);
            if (cell == null) {
                cell = row.createCell(colNum);
            }
            
            cell.setCellValue(data);
            
            // Write to file
            FileOutputStream fileOutputStream = new FileOutputStream(filePath);
            workbook.write(fileOutputStream);
            fileOutputStream.close();
            
        } catch (IOException e) {
            System.err.println("Error writing to Excel file");
            e.printStackTrace();
        }
    }

    /**
     * Write test result to Excel
     * @param testCaseName Name of test case
     * @param result Result (PASS/FAIL)
     */
    public void writeTestResult(String testCaseName, String result) {
        int testCaseColumn = getColumnIndex("TestCase");
        int resultColumn = getColumnIndex("Result");
        
        if (testCaseColumn == -1 || resultColumn == -1) {
            System.err.println("TestCase or Result column not found!");
            return;
        }
        
        // Find the row with matching test case name
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
            String cellValue = getCellData(i, testCaseColumn);
            if (cellValue.equals(testCaseName)) {
                setCellData(i, resultColumn, result);
                System.out.println("✓ Written result '" + result + "' for test case: " + testCaseName);
                break;
            }
        }
    }

    /**
     * Close workbook and file stream
     */
    public void close() {
        try {
            if (workbook != null) {
                workbook.close();
            }
            if (fileInputStream != null) {
                fileInputStream.close();
            }
        } catch (IOException e) {
            System.err.println("Error closing Excel file");
            e.printStackTrace();
        }
    }

    /**
     * Print all data from current sheet (for debugging)
     */
    public void printAllData() {
        System.out.println("\n========== EXCEL DATA ==========");
        System.out.println("Sheet: " + sheet.getSheetName());
        System.out.println("================================");
        
        List<Map<String, String>> data = getAllData();
        for (int i = 0; i < data.size(); i++) {
            System.out.println("\nRow " + (i + 1) + ":");
            for (Map.Entry<String, String> entry : data.get(i).entrySet()) {
                System.out.println("  " + entry.getKey() + ": " + entry.getValue());
            }
        }
        System.out.println("================================\n");
    }
}

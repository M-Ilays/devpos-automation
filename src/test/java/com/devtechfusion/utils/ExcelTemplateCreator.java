package com.devtechfusion.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Utility to create sample Excel template file
 * Run this once to generate TestData.xlsx template
 */
public class ExcelTemplateCreator {

    public static void main(String[] args) {
        String filePath = "src/test/resources/testdata/TestData.xlsx";
        
        try {
            // Create workbook
            Workbook workbook = new XSSFWorkbook();
            
            // Create sheets
            createLoginDataSheet(workbook);
            createBrandDataSheet(workbook);
            createProductDataSheet(workbook);
            
            // Create directory if not exists
            java.io.File directory = new java.io.File("src/test/resources/testdata");
            if (!directory.exists()) {
                directory.mkdirs();
            }
            
            // Write to file
            FileOutputStream outputStream = new FileOutputStream(filePath);
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
            
            System.out.println("✅ Excel template created successfully!");
            System.out.println("📁 Location: " + filePath);
            System.out.println("\n📝 Sheets created:");
            System.out.println("   1. LoginData");
            System.out.println("   2. BrandData");
            System.out.println("   3. ProductData");
            
        } catch (IOException e) {
            System.err.println("❌ Error creating Excel template: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Create LoginData sheet with sample data
     */
    private static void createLoginDataSheet(Workbook workbook) {
        Sheet sheet = workbook.createSheet("LoginData");
        
        // Create header style
        CellStyle headerStyle = createHeaderStyle(workbook);
        
        // Create header row
        Row headerRow = sheet.createRow(0);
        String[] headers = {"TestCase", "Username", "Password", "ExpectedResult", "Run", "Result"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        
        // Add sample data
        Object[][] data = {
            {"Valid Login", "ilyasqa@devpos.com", "dtf123", "Success", "Yes", ""},
            {"Invalid Password", "ilyasqa@devpos.com", "wrong123", "Fail", "Yes", ""},
            {"Invalid Username", "invalid@devpos.com", "dtf123", "Fail", "Yes", ""},
            {"Empty Username", "", "dtf123", "Fail", "No", ""},
            {"Empty Password", "ilyasqa@devpos.com", "", "Fail", "No", ""}
        };
        
        for (int i = 0; i < data.length; i++) {
            Row row = sheet.createRow(i + 1);
            for (int j = 0; j < data[i].length; j++) {
                Cell cell = row.createCell(j);
                cell.setCellValue(data[i][j].toString());
            }
        }
        
        // Auto-size columns
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
    }

    /**
     * Create BrandData sheet with sample data
     */
    private static void createBrandDataSheet(Workbook workbook) {
        Sheet sheet = workbook.createSheet("BrandData");
        
        // Create header style
        CellStyle headerStyle = createHeaderStyle(workbook);
        
        // Create header row
        Row headerRow = sheet.createRow(0);
        String[] headers = {"TestCase", "BrandName", "Description", "ExpectedResult", "Run", "Result"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        
        // Add sample data
        Object[][] data = {
            {"Create Samsung Brand", "Samsung", "South Korean multinational electronics corporation", "Success", "Yes", ""},
            {"Create Apple Brand", "Apple", "American multinational technology company", "Success", "Yes", ""},
            {"Create Sony Brand", "Sony", "Japanese multinational conglomerate corporation", "Success", "Yes", ""},
            {"Create LG Brand", "LG", "Life's Good - Electronics brand", "Success", "Yes", ""},
            {"Create Xiaomi Brand", "Xiaomi", "Chinese electronics company", "Success", "No", ""},
            {"Duplicate Brand Test", "Samsung", "This should fail as duplicate", "Fail", "No", ""}
        };
        
        for (int i = 0; i < data.length; i++) {
            Row row = sheet.createRow(i + 1);
            for (int j = 0; j < data[i].length; j++) {
                Cell cell = row.createCell(j);
                cell.setCellValue(data[i][j].toString());
            }
        }
        
        // Auto-size columns
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }
    }

    /**
     * Create ProductData sheet with sample data
     */
    private static void createProductDataSheet(Workbook workbook) {
        Sheet sheet = workbook.createSheet("ProductData");
        
        // Create header style
        CellStyle headerStyle = createHeaderStyle(workbook);
        
        // Create header row
        Row headerRow = sheet.createRow(0);
        String[] headers = {"TestCase", "ProductName", "SKU", "Model", "Category", "Subcategory", 
                           "Brand", "Features", "Description", "BasePrice", "RetailPrice", 
                           "ExpectedResult", "Run", "Result"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
        
        // Add sample data
        Object[][] data = {
            {"Create Gaming Laptop", "Gaming Laptop Pro", "", "GLP-X1", "Electronics", "Laptops", 
             "Huawei", "High-performance gaming laptop with latest generation processor", 
             "Professional gaming laptop with advanced cooling system", "1299.99", "1499.99", "Success", "Yes", ""},
            
            {"Create Business Laptop", "Business Pro Elite", "", "BPE-2025", "Electronics", "Laptops", 
             "Samsung", "Intel i7, 16GB RAM, 512GB SSD", 
             "Business productivity laptop with enterprise features", "999.99", "1199.99", "Success", "Yes", ""},
            
            {"Create Budget Laptop", "EconoBook Basic", "", "EB-100", "Electronics", "Laptops", 
             "LG", "Basic specs, affordable price", 
             "Budget-friendly laptop for everyday tasks", "399.99", "499.99", "Success", "Yes", ""},
            
            {"Create Ultrabook", "ThinBook Ultra", "", "TBU-500", "Electronics", "Laptops", 
             "Apple", "Ultra-thin, lightweight design", 
             "Premium ultrabook with retina display", "1599.99", "1899.99", "Success", "No", ""}
        };
        
        for (int i = 0; i < data.length; i++) {
            Row row = sheet.createRow(i + 1);
            for (int j = 0; j < data[i].length; j++) {
                Cell cell = row.createCell(j);
                cell.setCellValue(data[i][j].toString());
            }
        }
        
        // Auto-size columns
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
            // Set minimum width for better readability
            if (sheet.getColumnWidth(i) < 3000) {
                sheet.setColumnWidth(i, 3000);
            }
        }
    }

    /**
     * Create header cell style
     */
    private static CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        
        // Set background color
        style.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        
        // Set border
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        
        // Set font
        Font font = workbook.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 11);
        style.setFont(font);
        
        // Set alignment
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        
        return style;
    }
}

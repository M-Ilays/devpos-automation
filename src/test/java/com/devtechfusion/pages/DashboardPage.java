package com.devtechfusion.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object for Dashboard Page
 * URL: http://119.73.109.209:8081/dashboard
 */
public class DashboardPage extends BasePage {

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Verify dashboard page is loaded
     * @return true if on dashboard
     */
    public boolean isDashboardPage() {
        String currentUrl = getCurrentUrl();
        return currentUrl.toLowerCase().contains("dashboard");
    }

    /**
     * View dashboard for specified duration
     * @param seconds Seconds to view
     */
    public void viewDashboard(int seconds) {
        System.out.println("→ Viewing dashboard page...");
        pause(seconds * 1000);
    }

    /**
     * Click on Inventory menu then Products
     * @return ProductsPage object
     */
    public ProductsPage navigateToProducts() {
        System.out.println("\n→ Starting navigation to Inventory > Products > New");
        
        // Step 1: Click Inventory menu
        System.out.println("→ Looking for Inventory menu...");
        WebElement inventoryMenu = findElement(
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]",
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]//a",
            "a[href*='inventory']",
            "*[href*='inventory']"
        );
        System.out.println("→ Clicking Inventory menu...");
        inventoryMenu.click();
        pause(300);

        // Step 2: Click Products submenu
        System.out.println("→ Looking for Products submenu...");
        WebElement productsMenu = findElement(
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'product')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'product')]",
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'product')]//a",
            "a[href*='product']",
            "*[href*='product']"
        );
        System.out.println("→ Clicking Products submenu...");
        productsMenu.click();
        pause(300);

        return new ProductsPage(driver);
    }

    /**
     * Click on Inventory menu then Brands
     * @return BrandsPage object
     */
    public BrandsPage navigateToBrands() {
        System.out.println("\n→ Starting navigation to Inventory > Brands");
        
        // Step 1: Click Inventory menu
        System.out.println("→ Looking for Inventory menu...");
        WebElement inventoryMenu = findElement(
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]",
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]//a",
            "a[href*='inventory']",
            "*[href*='inventory']"
        );
        System.out.println("→ Clicking Inventory menu...");
        inventoryMenu.click();
        pause(300);

        // Step 2: Click Brands submenu
        System.out.println("→ Looking for Brands submenu...");
        WebElement brandsMenu = findElement(
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'brand')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'brand')]",
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'brand')]//a",
            "a[href*='brand']",
            "*[href*='brand']"
        );
        System.out.println("→ Clicking Brands submenu...");
        brandsMenu.click();
        pause(500); // Wait for Brands page to load

        return new BrandsPage(driver);
    }

    /**
     * Click on Inventory menu then Warehouses
     * @return WarehousesPage object
     */
    public WarehousesPage navigateToWarehouses() {
        System.out.println("\n→ Starting navigation to Inventory > Warehouses");
        
        // Step 1: Click Inventory menu
        System.out.println("→ Looking for Inventory menu...");
        WebElement inventoryMenu = findElement(
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]",
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]//a",
            "a[href*='inventory']",
            "*[href*='inventory']"
        );
        System.out.println("→ Clicking Inventory menu...");
        inventoryMenu.click();
        pause(300);

        // Step 2: Click Warehouses submenu
        System.out.println("→ Looking for Warehouses submenu...");
        WebElement warehousesMenu = findElement(
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'warehouse')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'warehouse')]",
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'warehouse')]//a",
            "a[href*='warehouse']",
            "*[href*='warehouse']"
        );
        System.out.println("→ Clicking Warehouses submenu...");
        warehousesMenu.click();
        pause(500);

        return new WarehousesPage(driver);
    }

    /**
     * Click on Inventory menu then Adjustments
     * @return AdjustmentsPage object
     */
    public AdjustmentsPage navigateToAdjustments() {
        System.out.println("\n→ Starting navigation to Inventory > Adjustments");
        
        // Step 1: Click Inventory menu
        System.out.println("→ Looking for Inventory menu...");
        WebElement inventoryMenu = findElement(
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]",
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]//a",
            "a[href*='inventory']",
            "*[href*='inventory']"
        );
        System.out.println("→ Clicking Inventory menu...");
        inventoryMenu.click();
        pause(300);

        // Step 2: Click Adjustments submenu
        System.out.println("→ Looking for Adjustments submenu...");
        WebElement adjustmentsMenu = findElement(
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'adjustment')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'adjustment')]",
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'adjustment')]//a",
            "a[href*='adjustment']",
            "*[href*='adjustment']"
        );
        System.out.println("→ Clicking Adjustments submenu...");
        adjustmentsMenu.click();
        pause(500);

        return new AdjustmentsPage(driver);
    }

    /**
     * Navigate to Inventory > Stock Transfers page
     * @return StockTransfersPage object
     */
    public StockTransfersPage navigateToStockTransfers() {
        System.out.println("\n→ Starting navigation to Inventory > Stock Transfers");
        
        // Step 1: Click Inventory menu
        System.out.println("→ Looking for Inventory menu...");
        WebElement inventoryMenu = findElement(
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]",
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'inventory')]//a",
            "a[href*='inventory']",
            "*[href*='inventory']"
        );
        System.out.println("→ Clicking Inventory menu...");
        inventoryMenu.click();
        pause(300);

        // Step 2: Click Stock Transfers submenu
        System.out.println("→ Looking for Stock Transfers submenu...");
        WebElement transfersMenu = findElement(
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'transfer')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'transfer')]",
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'transfer')]//a",
            "a[href*='transfer']",
            "*[href*='transfer']"
        );
        System.out.println("→ Clicking Stock Transfers submenu...");
        transfersMenu.click();
        pause(500);

        return new StockTransfersPage(driver);
    }

    /**
     * Navigate to Sales module
     * Clicks the Sales menu item
     * @return CustomersPage object
     */
    public CustomersPage navigateToSales() {
        System.out.println("\n→ Starting navigation to Sales");
        
        // Step 1: Click Sales menu
        System.out.println("→ Looking for Sales menu...");
        WebElement salesMenu = findElement(
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'sales')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'sales')]",
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'sales')]//a",
            "a[href*='sales']",
            "*[href*='sales']"
        );
        System.out.println("→ Clicking Sales menu...");
        salesMenu.click();
        pause(300);

        return new CustomersPage(driver);
    }
    
    /**
     * Click Sales menu to expand submenu
     */
    public void clickSalesMenu() {
        System.out.println("    → Looking for Sales menu...");
        WebElement salesMenu = findElement(
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'sales')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'sales')]",
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'sales')]//a",
            "a[href*='sales']",
            "*[href*='sales']"
        );
        System.out.println("    → Clicking Sales menu...");
        salesMenu.click();
        pause(300);
        System.out.println("    ✓ Sales menu expanded");
    }
    
    /**
     * Click Customer Sales submenu under Sales
     */
    public void clickCustomerSalesSubmenu() {
        System.out.println("    → Looking for Customer Sales submenu...");
        WebElement customerSalesMenu = findElement(
            "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'customer sales') or contains(@href, '/sales')]",
            "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'customer sales')]",
            "//li[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'customer sales')]//a",
            "a[href='/sales']",
            "a[href*='/sales']"
        );
        System.out.println("    → Clicking Customer Sales submenu...");
        customerSalesMenu.click();
        pause(500);
        System.out.println("    ✓ Customer Sales page loaded");
    }

    /**
     * Logout from the application
     * Looks for logout button/link and clicks it
     * @return LoginPage object
     */
    public LoginPage logout() {
        System.out.println("\n→ Attempting to logout...");
        try {
            // Try to find logout button/link (common patterns)
            WebElement logoutButton = findElement(
                "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'logout')]",
                "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'logout')]",
                "//span[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'logout')]",
                "//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'sign out')]",
                "//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'sign out')]",
                "//button[contains(@class, 'logout')]",
                "//a[contains(@class, 'logout')]",
                "//a[contains(@href, 'logout')]",
                "//button[contains(@onclick, 'logout')]"
            );
            System.out.println("✓ Found logout button");
            logoutButton.click();
            pause(500);
            System.out.println("✓ Logged out successfully");
        } catch (Exception e) {
            System.out.println("⚠ Could not find logout button, clearing session manually");
            // Clear cookies to logout without page refresh
            driver.manage().deleteAllCookies();
            pause(200);
        }
        return new LoginPage(driver);
    }
}

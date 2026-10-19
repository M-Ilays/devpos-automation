package com.devtechfusion.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


/**
 * Page Object for Customers List Page
 * URL: http://119.73.109.209:8081/customers
 */
public class CustomersPage extends BasePage {

    public CustomersPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Navigate to Add Customer page
     */
    public AddCustomerPage clickAddCustomerButton() {
        System.out.println("→ Clicking on New button");
        
        String[] addButtonSelectors = {
            "//button[contains(text(), 'New')]",
            "//button[contains(., 'New')]",
            "//*[contains(text(), 'New')]",
            "//a[contains(text(), 'New')]",
            "//button[@class*='MuiButton']//span[contains(text(), 'New')]",
            "//button[contains(text(), 'Add Customer')]",
            "//a[contains(@href, '/customers/add')]"
        };
        
        WebElement addButton = findElement(addButtonSelectors);
        addButton.click();
        pause(1000);
        
        System.out.println("✓ Navigated to Add Customer page");
        return new AddCustomerPage(driver);
    }

    /**
     * Navigate to Customers page from Dashboard
     */
    public CustomersPage navigateToCustomers() {
        System.out.println("→ Navigating to Customers page");
        
        String[] menuSelectors = {
            "//a[contains(@href, '/customers')]",
            "//span[contains(text(), 'Customers')]",
            "//div[contains(text(), 'Customers')]"
        };
        
        WebElement customersMenu = findElement(menuSelectors);
        customersMenu.click();
        pause(1500);
        
        System.out.println("✓ Successfully navigated to Customers page");
        return this;
    }

    /**
     * Wait for page to be ready
     */
    public CustomersPage waitForPageReady() {
        System.out.println("→ Waiting for Customers page to be ready...");
        pause(3000);  // Increased wait for New button to appear
        System.out.println("✓ Customers page is ready");
        return this;
    }
}

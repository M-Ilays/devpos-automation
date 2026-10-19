package com.devtechfusion.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CustomerSalesPage extends BasePage {
    
    // Locators
    private By addSalesOrderButton = By.xpath("//button[contains(text(), 'New') or contains(text(), 'Add')]");
    
    public CustomerSalesPage(WebDriver driver) {
        super(driver);
    }
    
    public void clickAddSalesOrderButton() {
        System.out.println("    → Clicking Add Sales Order button...");
        WebElement button = findElement(
            "//button[contains(text(), 'New')]",
            "//button[contains(text(), 'Add')]",
            "//a[contains(text(), 'New')]",
            "//a[contains(text(), 'Add')]"
        );
        jsClick(button);
        System.out.println("    ✓ Add Sales Order button clicked");
    }
}

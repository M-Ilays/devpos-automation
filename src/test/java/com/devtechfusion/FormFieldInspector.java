package com.devtechfusion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

public class FormFieldInspector {
    
    private WebDriver driver;
    
    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    
    @Test
    public void inspectAddCustomerForm() throws InterruptedException {
        // Login
        System.out.println("=== LOGGING IN ===");
        driver.get("http://119.73.109.209:8081/login");
        Thread.sleep(2000);
        
        driver.findElement(By.cssSelector("input[type='email'], input[name='email']")).sendKeys("ali@gmail.com");
        driver.findElement(By.cssSelector("input[type='password']")).sendKeys("dtf123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(3000);
        
        // Navigate to Add Customer
        System.out.println("=== NAVIGATING TO ADD CUSTOMER ===");
        driver.get("http://119.73.109.209:8081/customers/add");
        Thread.sleep(3000);
        
        System.out.println("\n========================================");
        System.out.println("       FORM FIELD INSPECTION REPORT");
        System.out.println("========================================\n");
        
        // Inspect all INPUT fields
        System.out.println("=== ALL INPUT FIELDS ===\n");
        List<WebElement> inputs = driver.findElements(By.tagName("input"));
        int inputIndex = 1;
        for (WebElement input : inputs) {
            try {
                String type = input.getAttribute("type");
                String name = input.getAttribute("name");
                String id = input.getAttribute("id");
                String placeholder = input.getAttribute("placeholder");
                String ariaLabel = input.getAttribute("aria-label");
                boolean isDisplayed = input.isDisplayed();
                
                if (isDisplayed && !"hidden".equals(type) && !"checkbox".equals(type) && !"radio".equals(type)) {
                    System.out.println("INPUT #" + inputIndex);
                    System.out.println("  Type: " + (type != null ? type : "N/A"));
                    System.out.println("  Name: " + (name != null && !name.isEmpty() ? name : "N/A"));
                    System.out.println("  ID: " + (id != null && !id.isEmpty() ? id : "N/A"));
                    System.out.println("  Placeholder: " + (placeholder != null && !placeholder.isEmpty() ? placeholder : "N/A"));
                    System.out.println("  Aria-Label: " + (ariaLabel != null && !ariaLabel.isEmpty() ? ariaLabel : "N/A"));
                    
                    // Suggest best selector
                    if (name != null && !name.isEmpty()) {
                        System.out.println("  ✅ BEST SELECTOR: //input[@name='" + name + "']");
                    } else if (id != null && !id.isEmpty()) {
                        System.out.println("  ✅ BEST SELECTOR: //input[@id='" + id + "']");
                    } else if (placeholder != null && !placeholder.isEmpty()) {
                        System.out.println("  ✅ BEST SELECTOR: //input[@placeholder='" + placeholder + "']");
                    } else {
                        System.out.println("  ✅ BEST SELECTOR: (//input[@type='" + type + "'])[" + inputIndex + "]");
                    }
                    System.out.println();
                    inputIndex++;
                }
            } catch (Exception e) {
                // Skip problematic elements
            }
        }
        
        // Inspect all TEXTAREA fields
        System.out.println("\n=== ALL TEXTAREA FIELDS ===\n");
        List<WebElement> textareas = driver.findElements(By.tagName("textarea"));
        int textareaIndex = 1;
        for (WebElement ta : textareas) {
            try {
                if (ta.isDisplayed()) {
                    String name = ta.getAttribute("name");
                    String id = ta.getAttribute("id");
                    String placeholder = ta.getAttribute("placeholder");
                    String ariaLabel = ta.getAttribute("aria-label");
                    
                    System.out.println("TEXTAREA #" + textareaIndex);
                    System.out.println("  Name: " + (name != null && !name.isEmpty() ? name : "N/A"));
                    System.out.println("  ID: " + (id != null && !id.isEmpty() ? id : "N/A"));
                    System.out.println("  Placeholder: " + (placeholder != null && !placeholder.isEmpty() ? placeholder : "N/A"));
                    System.out.println("  Aria-Label: " + (ariaLabel != null && !ariaLabel.isEmpty() ? ariaLabel : "N/A"));
                    
                    // Suggest best selector
                    if (name != null && !name.isEmpty()) {
                        System.out.println("  ✅ BEST SELECTOR: //textarea[@name='" + name + "']");
                    } else if (id != null && !id.isEmpty()) {
                        System.out.println("  ✅ BEST SELECTOR: //textarea[@id='" + id + "']");
                    } else if (placeholder != null && !placeholder.isEmpty()) {
                        System.out.println("  ✅ BEST SELECTOR: //textarea[@placeholder='" + placeholder + "']");
                    } else {
                        System.out.println("  ✅ BEST SELECTOR: (//textarea)[" + textareaIndex + "]");
                    }
                    System.out.println();
                    textareaIndex++;
                }
            } catch (Exception e) {
                // Skip problematic elements
            }
        }
        
        // Inspect all DROPDOWN/COMBOBOX fields
        System.out.println("\n=== ALL DROPDOWN FIELDS (role=combobox or role=button) ===\n");
        List<WebElement> dropdowns = driver.findElements(By.xpath("//div[@role='combobox' or (@role='button' and contains(@class, 'MuiSelect'))]"));
        int dropdownIndex = 1;
        for (WebElement dd : dropdowns) {
            try {
                if (dd.isDisplayed()) {
                    String id = dd.getAttribute("id");
                    String ariaLabelledBy = dd.getAttribute("aria-labelledby");
                    String role = dd.getAttribute("role");
                    String text = dd.getText();
                    
                    System.out.println("DROPDOWN #" + dropdownIndex);
                    System.out.println("  Role: " + role);
                    System.out.println("  ID: " + (id != null && !id.isEmpty() ? id : "N/A"));
                    System.out.println("  Aria-LabelledBy: " + (ariaLabelledBy != null && !ariaLabelledBy.isEmpty() ? ariaLabelledBy : "N/A"));
                    System.out.println("  Current Text: " + (text != null && !text.isEmpty() ? text : "N/A"));
                    
                    // Suggest best selector
                    if (id != null && !id.isEmpty()) {
                        System.out.println("  ✅ BEST SELECTOR: //div[@id='" + id + "']");
                    } else {
                        System.out.println("  ✅ BEST SELECTOR: (//div[@role='" + role + "'])[" + dropdownIndex + "]");
                    }
                    System.out.println();
                    dropdownIndex++;
                }
            } catch (Exception e) {
                // Skip problematic elements
            }
        }
        
        System.out.println("\n========================================");
        System.out.println("   INSPECTION COMPLETE - Keeping browser open for 30 seconds");
        System.out.println("========================================\n");
        
        Thread.sleep(30000);
    }
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

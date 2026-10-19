package com.devtechfusion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import java.util.List;

public class InspectDateFields {
    
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        try {
            // Login
            System.out.println("=== LOGGING IN ===");
            driver.get("http://119.73.109.209:8081/login");
            Thread.sleep(2000);
            
            driver.findElement(By.cssSelector("input[type='email'], input[name='email']")).sendKeys("ali@gmail.com");
            driver.findElement(By.cssSelector("input[type='password']")).sendKeys("dtf123");
            driver.findElement(By.cssSelector("button[type='submit']")).click();
            Thread.sleep(3000);
            
            // Navigate to Sales module
            System.out.println("=== NAVIGATING TO CUSTOMER SALES ===");
            WebElement salesMenu = driver.findElement(By.xpath("//a[contains(@href, '#/sales') or text()='Sales']"));
            salesMenu.click();
            Thread.sleep(1000);
            
            WebElement customerSalesLink = driver.findElement(By.xpath("//a[contains(@href, '/sales') and contains(text(), 'Customer Sales')]"));
            customerSalesLink.click();
            Thread.sleep(2000);
            
            // Click Add Sales Order button
            WebElement addButton = driver.findElement(By.xpath("//button[contains(text(), 'Add Sales Order') or contains(text(), 'Add') or contains(text(), 'New')]"));
            addButton.click();
            Thread.sleep(2000);
            
            System.out.println("\n========================================");
            System.out.println("     DATE FIELD STRUCTURE INSPECTION");
            System.out.println("========================================\n");
            
            // Find all inputs on the form
            List<WebElement> allInputs = driver.findElements(By.tagName("input"));
            
            for (int i = 0; i < allInputs.size(); i++) {
                WebElement input = allInputs.get(i);
                try {
                    String id = input.getAttribute("id");
                    String name = input.getAttribute("name");
                    String type = input.getAttribute("type");
                    String placeholder = input.getAttribute("placeholder");
                    
                    // Check if it's a date-related field
                    if ((placeholder != null && (placeholder.toLowerCase().contains("date") || placeholder.toLowerCase().contains("mm/dd/yyyy"))) ||
                        (name != null && name.toLowerCase().contains("date")) ||
                        (type != null && type.equals("date"))) {
                        
                        System.out.println("╔════════════════════════════════════════");
                        System.out.println("║ DATE FIELD #" + (i + 1));
                        System.out.println("╠════════════════════════════════════════");
                        System.out.println("║ ID: " + id);
                        System.out.println("║ Name: " + name);
                        System.out.println("║ Type: " + type);
                        System.out.println("║ Placeholder: " + placeholder);
                        System.out.println("║ Class: " + input.getAttribute("class"));
                        
                        // Get parent element
                        WebElement parent = input.findElement(By.xpath("./parent::*"));
                        System.out.println("║");
                        System.out.println("║ PARENT ELEMENT:");
                        System.out.println("║   Tag: " + parent.getTagName());
                        System.out.println("║   Class: " + parent.getAttribute("class"));
                        
                        // Check for calendar icons/buttons near the input
                        System.out.println("║");
                        System.out.println("║ SEARCHING FOR CALENDAR BUTTON/ICON:");
                        
                        // Try to find calendar button as sibling
                        List<WebElement> siblings = parent.findElements(By.xpath("./*"));
                        for (WebElement sibling : siblings) {
                            String siblingClass = sibling.getAttribute("class");
                            String siblingTag = sibling.getTagName();
                            if (siblingTag.equals("button") || siblingTag.equals("svg") || siblingTag.equals("i") ||
                                (siblingClass != null && (siblingClass.contains("calendar") || siblingClass.contains("icon") || siblingClass.contains("picker")))) {
                                System.out.println("║   Found sibling: " + siblingTag + " - Class: " + siblingClass);
                            }
                        }
                        
                        // Get the outer HTML to see the full structure
                        System.out.println("║");
                        System.out.println("║ FULL HTML STRUCTURE:");
                        WebElement container = input.findElement(By.xpath("./ancestor::div[contains(@class, 'form') or contains(@class, 'field') or contains(@class, 'input')][1]"));
                        String outerHTML = container.getAttribute("outerHTML");
                        // Print first 500 chars
                        System.out.println("║   " + (outerHTML.length() > 500 ? outerHTML.substring(0, 500) + "..." : outerHTML));
                        System.out.println("╚════════════════════════════════════════\n");
                    }
                } catch (Exception e) {
                    // Skip this element
                }
            }
            
            System.out.println("\n=== INSPECTION COMPLETE ===");
            Thread.sleep(5000); // Keep browser open to see the form
            
        } finally {
            driver.quit();
        }
    }
}

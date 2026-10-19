package com.devtechfusion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class DateFieldInspector {
    
    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            // Login
            driver.get("http://119.73.109.209:8081/login");
            driver.findElement(By.name("email")).sendKeys("ali@gmail.com");
            driver.findElement(By.name("password")).sendKeys("12345678");
            driver.findElement(By.xpath("//button[@type='submit']")).click();
            Thread.sleep(5000);
            
            // Navigate to Customer Sales form
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Sales']/parent::a"))).click();
            Thread.sleep(1000);
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Customer Sales']/parent::a"))).click();
            Thread.sleep(2000);
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='New']"))).click();
            Thread.sleep(3000);
            
            System.out.println("\n========== DATE FIELD INSPECTION ==========\n");
            
            // Find Sales Date field
            WebElement salesDateInput = driver.findElement(By.id("salesDate"));
            System.out.println("Sales Date Input Field:");
            System.out.println("  Tag: " + salesDateInput.getTagName());
            System.out.println("  ID: " + salesDateInput.getAttribute("id"));
            System.out.println("  Name: " + salesDateInput.getAttribute("name"));
            System.out.println("  Type: " + salesDateInput.getAttribute("type"));
            System.out.println("  Class: " + salesDateInput.getAttribute("class"));
            System.out.println("  Placeholder: " + salesDateInput.getAttribute("placeholder"));
            
            // Get parent element
            WebElement parent = salesDateInput.findElement(By.xpath("./parent::*"));
            System.out.println("\nParent Container:");
            System.out.println("  Tag: " + parent.getTagName());
            System.out.println("  Class: " + parent.getAttribute("class"));
            System.out.println("  HTML: " + parent.getAttribute("outerHTML").substring(0, Math.min(300, parent.getAttribute("outerHTML").length())));
            
            // Find all siblings
            List<WebElement> siblings = salesDateInput.findElements(By.xpath("./following-sibling::*"));
            System.out.println("\nFollowing Siblings (" + siblings.size() + "):");
            for (int i = 0; i < Math.min(5, siblings.size()); i++) {
                WebElement sib = siblings.get(i);
                System.out.println("  " + (i+1) + ". Tag: " + sib.getTagName() + 
                                 ", Class: " + sib.getAttribute("class") +
                                 ", Text: " + sib.getText());
                                 
                // Check if it's a button or has buttons inside
                if (sib.getTagName().equals("button")) {
                    System.out.println("     -> This is a BUTTON!");
                    System.out.println("     -> Type: " + sib.getAttribute("type"));
                    System.out.println("     -> Aria-label: " + sib.getAttribute("aria-label"));
                    System.out.println("     -> Inner HTML: " + sib.getAttribute("innerHTML"));
                }
                
                List<WebElement> buttons = sib.findElements(By.tagName("button"));
                if (!buttons.isEmpty()) {
                    System.out.println("     -> Contains " + buttons.size() + " button(s)");
                    for (WebElement btn : buttons) {
                        System.out.println("        Button type: " + btn.getAttribute("type"));
                        System.out.println("        Button class: " + btn.getAttribute("class"));
                    }
                }
            }
            
            // Check parent's children
            List<WebElement> parentChildren = parent.findElements(By.xpath("./*"));
            System.out.println("\nParent's All Children (" + parentChildren.size() + "):");
            for (int i = 0; i < parentChildren.size(); i++) {
                WebElement child = parentChildren.get(i);
                System.out.println("  " + (i+1) + ". Tag: " + child.getTagName() + 
                                 ", Class: " + child.getAttribute("class"));
                if (child.getTagName().equals("button")) {
                    System.out.println("     -> BUTTON FOUND!");
                }
            }
            
            Thread.sleep(60000); // Keep browser open for manual inspection
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}

package com.devtechfusion.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Base page class containing common methods used across all page objects
 */
public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(3));
    }

    /**
     * Find element using multiple selector strategies
     * @param selectors Array of selectors to try (XPath or CSS)
     * @return WebElement if found
     */
    protected WebElement findElement(String... selectors) {
        for (String selector : selectors) {
            try {
                // Check if selector is XPath (starts with // or /)
                if (selector.startsWith("//") || selector.startsWith("/")) {
                    return driver.findElement(By.xpath(selector));
                } else {
                    return driver.findElement(By.cssSelector(selector));
                }
            } catch (Exception e) {
                // try next selector
            }
        }
        throw new org.openqa.selenium.NoSuchElementException(
            "Could not find element with any of the provided selectors: " + String.join(", ", selectors)
        );
    }

    /**
     * Click element using JavaScript to bypass overlay issues
     * @param element WebElement to click
     */
    protected void jsClick(WebElement element) {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    /**
     * Fill field using JavaScript to bypass interaction issues
     * Triggers multiple events to ensure validation works
     * @param element WebElement to fill
     * @param value Value to set
     */
    protected void jsFill(WebElement element, String value) {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
            "arguments[0].focus();" +
            "arguments[0].value = arguments[1];" +
            "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
            "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));" +
            "arguments[0].dispatchEvent(new Event('blur', { bubbles: true }));",
            element, value
        );
    }

    /**
     * Fill field using Selenium's sendKeys (alternative to JavaScript)
     * Use this when jsFill doesn't work properly
     * @param element WebElement to fill
     * @param value Value to set
     */
    protected void sendKeysFill(WebElement element, String value) {
        element.clear();
        element.sendKeys(value);
    }

    /**
     * Enhanced fill that tries multiple strategies
     * First tries JavaScript, then falls back to sendKeys if needed
     * @param element WebElement to fill
     * @param value Value to set
     */
    protected void enhancedFill(WebElement element, String value) {
        try {
            // First try: Clear and use sendKeys (most reliable for validation)
            element.clear();
            pause(50);
            element.sendKeys(value);
            pause(50);
            
            // Verify value was set
            String actualValue = element.getAttribute("value");
            if (actualValue != null && actualValue.equals(value)) {
                return; // Success with sendKeys
            }
        } catch (Exception e) {
            // SendKeys failed, try JavaScript
        }
        
        // Fallback: Use JavaScript with all events
        jsFill(element, value);
    }

    /**
     * Pause execution for specified milliseconds
     * @param milliseconds Time to pause
     */
    protected void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Get current page URL
     * @return Current URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Get current page title
     * @return Page title
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Scroll to top of page
     */
    protected void scrollToTop() {
        try {
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
            pause(100);
        } catch (Exception e) {
            // Ignore scroll errors
        }
    }
}

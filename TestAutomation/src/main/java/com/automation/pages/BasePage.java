package com.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.automation.driver.CustomDriver;

public class BasePage {
	
	WebDriverWait wait;
	
    protected WebDriver driver;

    public BasePage() {
        this.driver = CustomDriver.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    protected void type(By locator, String value) {
       // driver.findElement(locator).sendKeys(value);
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
        element.clear();
        element.sendKeys(value);
    }
    

    
//  wrong   protected void type1(By locator, String value) {
//        driver.findElement(locator).sendKeys(value);
//    }
    protected void click(By locator) {
       // driver.findElement(locator).click();
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
       // return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
   

    protected String getText(By locator) {
        return driver.findElement(locator).getText();
    }
}
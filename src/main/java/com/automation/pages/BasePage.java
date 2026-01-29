package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BasePage {

	 protected WebDriver driver;

	    public BasePage() {
	        this.driver = com.automation.driver.CustomDriver.getDriver();
	    }

	    protected void click(By locator) {
	        driver.findElement(locator).click();
	    }

	    protected void type(By locator, String value) {
	        driver.findElement(locator).sendKeys(value);
	    }

	    protected String getText(By locator) {
	        return driver.findElement(locator).getText();
	    }



}

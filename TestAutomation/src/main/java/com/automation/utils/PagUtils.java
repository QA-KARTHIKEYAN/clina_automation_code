package com.automation.utils;

import org.openqa.selenium.By;

import com.automation.driver.CustomDriver;

public class PagUtils {
	
	   public static void click(By locator) {
	        CustomDriver.getDriver().findElement(locator).click();
	    }

	    public static void type(By locator, String value) {
	        CustomDriver.getDriver().findElement(locator).sendKeys(value);
	    }

}

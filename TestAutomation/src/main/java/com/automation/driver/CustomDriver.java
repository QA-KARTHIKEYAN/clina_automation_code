package com.automation.driver;

import org.openqa.selenium.WebDriver;

public class CustomDriver {
	
	
   	 private static ThreadLocal<WebDriver> driver = new ThreadLocal<>(); // With Parallel Execution
    
  //  private static WebDriver driver; - Without Parallel Execution

    public static void setDriver(WebDriver webDriver) {
        driver.set(webDriver);
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quit() {
        driver.get().quit();
        driver.remove();
    }
}
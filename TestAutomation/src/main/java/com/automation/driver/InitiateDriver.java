package com.automation.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.automation.utils.PropertyFileRead;

public class InitiateDriver {
	
	
	
	
	   public static WebDriver driver;

	    public static WebDriver startDriver() {
	        String browser = PropertyFileRead.get("browser");

	        if (browser.equalsIgnoreCase("chrome")) {
	            driver = new ChromeDriver();
	        } else if (browser.equalsIgnoreCase("edge")) {
	            driver = new EdgeDriver();
	        }
	        driver.manage().window().maximize();
	        return driver;
	    }
}
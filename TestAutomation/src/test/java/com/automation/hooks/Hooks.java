package com.automation.hooks;

import java.io.File;
import java.nio.file.Files;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.automation.driver.CustomDriver;
import com.automation.driver.InitiateDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
	
	
    @Before
    public void beforeScenario() {
        WebDriver driver = InitiateDriver.startDriver();
        CustomDriver.setDriver(driver);
    }

    @After
    public void afterScenario(Scenario scenario) {
    	
    	 if (scenario.isFailed()) {
             try {
                 File src = ((TakesScreenshot) CustomDriver.getDriver())
                         .getScreenshotAs(OutputType.FILE);

                 File dest = new File(
                     "target/screenshots/" + scenario.getName() + ".png"
                 );
                 Files.createDirectories(dest.getParentFile().toPath());
                 Files.copy(src.toPath(), dest.toPath());
             } catch (Exception e) {
                 e.printStackTrace();
             }
         }
    	
       // CustomDriver.quit();
    }
}
package com.automation.hooks;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void beforeScenario() {
        WebDriver driver = com.automation.driver.InitiateDriver.startDriver();
        com.automation.driver.CustomDriver.setDriver(driver);
    }

    @After
    public void afterScenario() {
        com.automation.driver.CustomDriver.quit();
    }

}

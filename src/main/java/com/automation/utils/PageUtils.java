package com.automation.utils;

import org.openqa.selenium.By;

public class PageUtils {

    public static void click(By locator) {
        com.automation.driver.CustomDriver.getDriver().findElement(locator).click();
    }

    public static void type(By locator, String value) {
        com.automation.driver.CustomDriver.getDriver().findElement(locator).sendKeys(value);
    }

}

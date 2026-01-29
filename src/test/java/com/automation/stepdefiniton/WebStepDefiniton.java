package com.automation.stepdefiniton;

import com.automation.driver.CustomDriver;
import com.automation.utils.PropertyFileRead;

import io.cucumber.java.en.Given;

public class WebStepDefiniton {

    @Given("user is on login page")
    public void openLoginPage() {
        CustomDriver.getDriver().get(PropertyFileRead.get("app.url"));
    }

}

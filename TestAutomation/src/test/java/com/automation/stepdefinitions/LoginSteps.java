package com.automation.stepdefinitions;

import com.automation.driver.CustomDriver;
import com.automation.pages.LoginPage;
import com.automation.utils.PropertyFileRead;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class LoginSteps {
	
	 LoginPage loginPage = new LoginPage();
	
    @Given("user navigates to login page")
    public void openLoginPage() {
        CustomDriver.getDriver().get(PropertyFileRead.get("api.base.url"));
        
    }
    
    @When("user logs in with valid credentials")
    public void login() {
        loginPage.login(
            PropertyFileRead.get("user"),
            PropertyFileRead.get("pass")
        );
    }
	
	
}
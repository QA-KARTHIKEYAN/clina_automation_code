package com.automation.stepdefiniton;

import com.automation.pages.LoginPage;
import com.automation.utils.PropertyFileRead;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class LoginSteps {

	LoginPage loginPage = new LoginPage();

    @Given("user navigates to login page")
    public void openLoginPage() {
        loginPage.openLoginPage(PropertyFileRead.get("app.url"));
    }

    @When("user logs in with valid credentials")
    public void login() {
        loginPage.login(
            PropertyFileRead.get("username"),
            PropertyFileRead.get("password")
        );
    }

}

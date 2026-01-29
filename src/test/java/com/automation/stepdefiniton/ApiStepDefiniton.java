package com.automation.stepdefiniton;

import org.junit.Assert;
import org.openqa.selenium.remote.Response;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ApiStepDefiniton {

	Response response;


    @When("user calls get api")
    public void callGetApi() {
        response = com.automation.api.ApiUtils.getRequest("/users");
    }

    @Then("status code should be {int}")
    public void verifyStatus(int code) {
        Assert.assertEquals(response.statusCode(), code);
    }


}

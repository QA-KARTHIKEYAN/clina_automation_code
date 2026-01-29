package com.automation.api;

import org.openqa.selenium.remote.Response;


public class ApiUtils {

    public static Response getRequest(String endpoint) {
        return RestAssured
                .given()
                .baseUri(com.automation.utils.PropertyFileRead.get("api.base.url"))
                .get(endpoint);
    }

}

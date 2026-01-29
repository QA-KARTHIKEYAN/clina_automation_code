package com.automation.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage{

	 private final By username = By.id("username");
	    private final By password = By.id("password");
	    private final By loginBtn = By.id("login");

	    public void openLoginPage(String url) {
	        driver.get(url);
	    }

	    public void login(String user, String pass) {
	        type(username, user);
	        type(password, pass);
	        click(loginBtn);
	    }

}

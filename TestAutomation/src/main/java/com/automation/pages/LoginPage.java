package com.automation.pages;

import com.automation.locators.*;
public class LoginPage extends BasePage {
	
	
	
	
    public void openLoginPage(String url) {
        driver.get(url);
    }

    public void login(String user, String pass) {
        type(LoginPageLocator.USERNAME, user);
        type(LoginPageLocator.PASSWORD, pass);
        click(LoginPageLocator.LOGIN_BTN);
    }
}	
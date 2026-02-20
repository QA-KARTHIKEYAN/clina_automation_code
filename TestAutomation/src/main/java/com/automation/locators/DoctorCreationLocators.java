package com.automation.locators;

import org.openqa.selenium.By;

public class DoctorCreationLocators {
	
	private static String value;

	public static final By CREATEBUTTON = By.xpath("//button[.//span[normalize-space()='Create New Doctor']]");

	public static final By FIRSTNAME = By.xpath("//input[@formcontrolname='firstname']");
	public static final By LASTNAME = By.xpath("//input[@formcontrolname='lastname']");	
	public static final By SPECIALITY = By.xpath("//mat-select[@formcontrolname='speciality']");
	public static final	By specialityOption(String value){
        return By.xpath("//mat-option//span[normalize-space()='" + value + "']");
    }
	public static final By SALUTATION = By.xpath("//mat-select[@formcontrolname='salutation']");
	
	public static final By SALUTATIONLIST = By.xpath("//span[@class='mdc-list-item__primary-text']");
	
	public static final	By SALUTATIONNAME(String value){
        return By.xpath("//mat-option//span[normalize-space()='" + value + "']");
        
	}
	
	
	
	
	public static final By SPECIALITYCLICK = By.xpath ("//span[@class=\"mat-mdc-select-min-line ng-tns-c1711764913-14 ng-star-inserted\"]");
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public static final By MOBILENUMBER = By.xpath("//input[@formcontrolname='firstname']");
	public static final By CONSULTATION = By.xpath("//input[@formcontrolname='firstname']");
	public static final By EMAIL = By.xpath("//input[@formcontrolname='firstname']");
	public static final By PASSWORD = By.xpath("//input[@formcontrolname='firstname']");

}

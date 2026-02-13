package com.automation.locators;

import org.openqa.selenium.By;

public class DoctorCreationLocators {

	public static final By CREATEBUTTON = By.xpath("//button[.//span[normalize-space()='Create New Doctor']]");

	public static final By FIRSTNAME = By.xpath("//input[@formcontrolname='firstname']");
	public static final By LASTNAME = By.xpath("//input[@formcontrolname='lastname']");
	public static final By SPECIALITY = By.xpath("//mat-select[@formcontrolname='speciality']");
	public static final By SALUTATION = By.xpath("//input[@formcontrolname='firstname']");
	public static final By SPECIALITYDROPDOWNLIST = By
			.xpath("(//mat-option//span[@class='mdc-list-item__primary-text'])");
	public static final By MOBILENUMBER = By.xpath("//input[@formcontrolname='firstname']");
	public static final By CONSULTATION = By.xpath("//input[@formcontrolname='firstname']");
	public static final By EMAIL = By.xpath("//input[@formcontrolname='firstname']");
	public static final By PASSWORD = By.xpath("//input[@formcontrolname='firstname']");

}

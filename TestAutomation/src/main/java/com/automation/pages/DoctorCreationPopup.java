package com.automation.pages;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;

import com.automation.locators.AdminMenuListLocators;
import com.automation.locators.DoctorCreationLocators;
import com.automation.utils.PropertyFileRead;

public class DoctorCreationPopup extends BasePage {

	public void doctorpage() {

		click(AdminMenuListLocators.clinicadmin_doctor);
	}

	public void clickcreatebutton() {

		click(DoctorCreationLocators.CREATEBUTTON);
	}

	public void enterdoctordteails(String doctor_firstname, String doctor_Lastname, String specialitylist) {

		type(DoctorCreationLocators.FIRSTNAME, doctor_firstname);
		type(DoctorCreationLocators.LASTNAME, doctor_Lastname);
		click(DoctorCreationLocators.SPECIALITY);
		// clickanddisplay(DoctorCreationLocators.SPECIALITYDROPDOWNLIST);

		List<String> options = getTextList(DoctorCreationLocators.SPECIALITYDROPDOWNLIST);
		options.forEach(System.out::println);

	}

}

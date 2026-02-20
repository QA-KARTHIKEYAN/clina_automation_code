package com.automation.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import com.automation.locators.*;
import com.automation.pages.BasePage;
import com.automation.pages.DoctorCreationPopup;
import com.automation.utils.PropertyFileRead;

public class DoctorCreation{
//	Then user navigates to doctor module page
//    Then user login after naviagte to doctor module
//    And Click register a new doctor for this clinic
//    Then Enter new doctor details
	DoctorCreationPopup doctorcreationpopup = new DoctorCreationPopup();
	
	                     
	// BasePage basepage = BasePage();
	
	@Then("user navigates to doctor module page")
	public void doctorpage() {
		doctorcreationpopup.doctorpage();
	}

	@And("Click register a new doctor button for this clinic")
	public void clickcreatebutton() {

		doctorcreationpopup.clickcreatebutton();
	}

	@Then("Enter new doctor details")
	public void enterdoctordteails() {
		
       
		doctorcreationpopup.enterdoctordteails(PropertyFileRead.get("doctor_firstname"),
				PropertyFileRead.get("doctor_Lastname"),PropertyFileRead.get("specialitylist"));

				//, true
				
				;
	}
	@And ("Select the dropdown in list")
	public void selectdropdown() {
		
		
		
		
	}

}

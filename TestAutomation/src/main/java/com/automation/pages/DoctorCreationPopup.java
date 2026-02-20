package com.automation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.automation.locators.AdminMenuListLocators;
import com.automation.locators.DoctorCreationLocators;

public class DoctorCreationPopup extends BasePage {

//	public String expected;

	public void doctorpage() {

		click(AdminMenuListLocators.clinicadmin_doctor);
	}

	public void clickcreatebutton() {

		click(DoctorCreationLocators.CREATEBUTTON);
	}

	public void enterdoctordteails(String doctor_firstname, String doctor_Lastname, String specialitylist) {
//, boolean selectSalutation
		type(DoctorCreationLocators.FIRSTNAME, doctor_firstname);
		type(DoctorCreationLocators.LASTNAME, doctor_Lastname);
		click(DoctorCreationLocators.SPECIALITY); 
		visibleAll(DoctorCreationLocators.specialityOption(specialitylist));
	   // click(DoctorCreationLocators.SALUTATION);
	   // click(DoctorCreationLocators.SALUTATIONNAME(Salutation));
//	    List < String > Salutationlists = getTextdropdown(DoctorCreationLocators.SALUTATIONLIST);
//	    System.out.println("Salutationlists: "+ Salutationlists);
//	    Salutationlists.forEach(System.out::println);
//	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
//	    if(selectSalutation){
//	        click(DoctorCreationLocators.SALUTATION);
//	    }
//		
//		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		//clickanddisplay1(DoctorCreationLocators.SPECIALITYDROPDOWNLIST, specialitylist);
		
		
	//click(DoctorCreationLocators.SPECIALITY, doctor_Lastname);
		
		
		//clickanddisplay1();
//		clickanddisplay1(DoctorCreationLocators.SPECIALITYCLICK);
//		System.out.println("clickanddisplay1");
//		
		
		
	//	clickanddisplay1(DoctorCreationLocators.SPECIALITYDROPDOWNLIST);

//		List<String> options = getTextList(DoctorCreationLocators.SPECIALITYDROPDOWNLIST);
//		options.forEach(System.out::println);
//	
		
		//String expected = "Cardiologist";
		
		
		
//		String expected = getProperty("speciality");//"Cardiologist";
//		if (options.contains(expected)) {
//		    System.out.println("Speciality available in dropdown");
//		} else {
//		    throw new RuntimeException("Speciality not found in dropdown: " + expected);
//		}
		
		
		

		
		
		
		
		
	}

	private List<String> getTextdropdown(By salutationlist) {
		// TODO Auto-generated method stub
		return null;
	}



//	private void dropdownclickable(By specialityOption) {
//		// TODO Auto-generated method stub
//		
//	}


}

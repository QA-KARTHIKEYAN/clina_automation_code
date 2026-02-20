package com.automation.pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.automation.driver.CustomDriver;
import com.automation.locators.DoctorCreationLocators;

public class BasePage  {

	WebDriverWait wait;

	protected WebDriver driver;
	
	public String expected;

	public BasePage() {
		this.driver = CustomDriver.getDriver();
		wait = new WebDriverWait(driver, Duration.ofSeconds(50));
	}

	protected void type(By locator, String value) {
		// driver.findElement(locator).sendKeys(value);
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		element.clear();
		element.sendKeys(value);
	}

	protected void click(By locator) {
		// driver.findElement(locator).click();
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
		// return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

	}
	
	 protected WebElement visible(By locator) {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	    }

	    protected List<WebElement> visibleAll(By locator) {
	        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	    }

	    protected String getText(By locator) {
	        return visible(locator).getText();
	    }
	
	
	
	    public List<String> getValues(By locator) {

	     //   driver.findElement(dropdown).click();

	        List<String> values = new ArrayList<>();

	        for (WebElement e :
	                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator))) {
	            values.add(e.getText());
	        }
	        return values;
	    }
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	
	
	
	
	protected WebElement clickanddisplay(By locator) {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
		element.click();
		return element;
	}

	protected List<String> getDropdownTexts(By locator){

	    List<WebElement> elements =
	            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));

	    List<String> values = new ArrayList<>();

	    for(WebElement el : elements){
	        values.add(el.getText().trim());
	    }

	    return values;
	
	}
	
	
	protected WebElement dropdownclickable (By locator) {
	  WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(locator));
		    dropdown.click();
			return dropdown;

	}
	
	
	
	
	
	
//	protected List<String> getTextList(By locator) {
//
//		List<WebElement> elements =     wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
//		List<String> actualList = elements.stream().map(e -> e.getText().trim()).collect(Collectors.toList());
//		List<String> textValues = new ArrayList<>();
//
//		for (WebElement element : elements) {
//			textValues.add(element.getText());
//		}
//		return textValues;
//
//		
//	}

//	protected String getText(By locator) {
//		return driver.findElement(locator).getText();
//	}
//	
//	  protected WebElement clickanddisplay1 (By locator) {
//		  WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
//			element.click();
//			
//		  for (WebElement option : driver.findElements(DoctorCreationLocators.SPECIALITYDROPDOWNLIST)) {
//			    if (option.getText().equalsIgnoreCase(expected)) {
//			        option.click();
//			        break;
//			    }
//			}
//		//  return null;
//		  return element;
//	}
}
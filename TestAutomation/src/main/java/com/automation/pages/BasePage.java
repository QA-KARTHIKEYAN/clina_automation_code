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

public class BasePage {

	WebDriverWait wait;

	protected WebDriver driver;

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

//  wrong   protected void type1(By locator, String value) {
//        driver.findElement(locator).sendKeys(value);
//    }
	protected void click(By locator) {
		// driver.findElement(locator).click();
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
		// return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

	}

//    protected WebElement clickanddisplay(By locator) {
//    	WebElement element = wait.until(null
//    			return wait.until(  ExpectedConditions.visibilityOfElementLocated(locator)
//        );
//     }
	protected WebElement clickanddisplay(By locator) {
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
		element.click();
		return element;
	}
	// Explicit Wait Condition list:

	// visibilityOfElementLocated
	// elementToBeClickable
	// presenceOfElementLocated
	// invisibilityOfElementLocated
	// textToBePresentInElement

	protected String getTextdropdown(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
	}

	protected List<String> getTextList(By locator) {

		List<WebElement> elements = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
		List<String> actualList = elements.stream().map(e -> e.getText().trim()).collect(Collectors.toList());
		List<String> textValues = new ArrayList<>();

		for (WebElement element : elements) {
			textValues.add(element.getText());
		}
		return textValues;

		// return textValues;
	}

	protected String getText(By locator) {
		return driver.findElement(locator).getText();
	}
}
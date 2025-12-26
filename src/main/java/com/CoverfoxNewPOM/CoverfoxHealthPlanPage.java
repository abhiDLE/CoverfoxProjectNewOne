package com.CoverfoxNewPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class CoverfoxHealthPlanPage {
	
	//variable
	
	
	//@FindBy(className = "next-btn") private WebElement NextButton;
	@FindBy(xpath = "//div[text()=' Next ']") private WebElement NextButton;
	
	
	
	//constructor
	
	
	public CoverfoxHealthPlanPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	//methods
	
	public void ClickOnNextButtonOnHealthPlanPage()
	{
		
		Reporter.log("click on nextButton on Health Plan Page", true);
		NextButton.click();
	}

}

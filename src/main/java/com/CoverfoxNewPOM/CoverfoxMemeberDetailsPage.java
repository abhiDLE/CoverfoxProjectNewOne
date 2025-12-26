package com.CoverfoxNewPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;

public class CoverfoxMemeberDetailsPage {

	
	//variable
	
	
	@FindBy(id = "Age-You")   private WebElement ageDropDown;
	
	@FindBy(xpath = "//div[text()='Next']")   private WebElement NextButton;
	
	
	//constructor
	
	public CoverfoxMemeberDetailsPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	//methods
	
	public void selectAgeDropDown(String age )
	{
		Select s = new Select(ageDropDown);
		
		s.selectByValue(age+"y");
	}
	public void clickOnNextButtonOnMemberDetailsPage()
	{
		
		Reporter.log("click on nextButton member Details Page", true);
		NextButton.click();
	}
	
	
}

package com.CoverfoxNewPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class CoverfoxAddressDetailsPage {
	
	//variable
	
	@FindBy(xpath = "//input[@class='mp-input-text']") private WebElement pincodeField;
	
	@FindBy(xpath = "//input[@id='want-expert']") private WebElement mobileNumberField;
	
	@FindBy(xpath = "//div[text()='Continue']")private WebElement continueButton;
	
	//constructor
	public CoverfoxAddressDetailsPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	//methods
	public void EnterPincode(String pincode)
	{
		Reporter.log("Enter Pincode", true);
		pincodeField.sendKeys(pincode);
	}
	public void EntermobileNumber(String mobileNumber)
	{
		
		Reporter.log("Enter mobileNumber", true);
		mobileNumberField.sendKeys(mobileNumber);
	}
	 public void clickOnContinueButtonOnAddressDetailsPage()
	 {
		 Reporter.log("click on continue button addressDetailsPage", true);
		 continueButton.click();
	 }
	
	
	
	

}

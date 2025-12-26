package com.CoverfoxNewPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class CoverfoxHomePage {
	
	
	//variable
	
	@FindBy(xpath = "//div[text()='Male']") private WebElement gender;
	
	
	
	//constructor
	
	public CoverfoxHomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	//methods

	public void clickOngenderOFHomePage()
	{
		
		gender.click();
		
		Reporter.log("Click on gender ", true);
	}
	
}
			
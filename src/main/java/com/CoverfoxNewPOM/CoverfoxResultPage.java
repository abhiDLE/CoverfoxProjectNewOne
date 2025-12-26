package com.CoverfoxNewPOM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoverfoxResultPage {
	
	//variable
	
	@FindBy(xpath = "//div[contains(text(),'matching')]")private WebElement planResult;
	
	@FindBy(className = "pcc-main") private List<WebElement> planCards;
	
	//constructor
	
	
	public CoverfoxResultPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	//methods
	
	public void validatePlan()
	{
		String result = planResult.getText();
		String[] result1 = result.split(" ");
		
		int resultInNumber = Integer.parseInt(result1[0]);
		
		
		int totalPlan = planCards.size();
		
		if(totalPlan==resultInNumber)
		{
			System.out.println("TC is passed");
		}
		else
		{
			System.out.println("TC is failed");
		}
	}
		public int getPlanNumberfromTest()
		{
			  String result = planResult.getText();
			  
			  String[] result1 = result.split(" ");
			  
			  int planNumber = Integer.parseInt(result1[0]);
			  
			  return planNumber;
		}
		
		public int getPlanNumberFromCards()
		{
			int PlanNumberFromCards = planCards.size();
			
			return PlanNumberFromCards;
		}
	}
	
	
	
	
	



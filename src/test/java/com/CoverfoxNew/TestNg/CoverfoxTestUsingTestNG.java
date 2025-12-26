package com.CoverfoxNew.TestNg;


import java.io.IOException;
import java.time.Duration;

import org.apache.log4j.PropertyConfigurator;
import org.apache.logging.log4j.Logger;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.CoverfoxNew.Base.Base;
import com.CoverfoxNew.Utility.Utility;
import com.CoverfoxNewPOM.CoverfoxAddressDetailsPage;
import com.CoverfoxNewPOM.CoverfoxHealthPlanPage;
import com.CoverfoxNewPOM.CoverfoxHomePage;
import com.CoverfoxNewPOM.CoverfoxMemeberDetailsPage;
import com.CoverfoxNewPOM.CoverfoxResultPage;


public class CoverfoxTestUsingTestNG extends Base{

	
	public static org.apache.log4j.Logger logger;
	
	CoverfoxHomePage Homepage;
	CoverfoxHealthPlanPage HealthPlanPage;
	CoverfoxMemeberDetailsPage MemeberDetailsPage;
	CoverfoxAddressDetailsPage AddressDetailsPage;
	CoverfoxResultPage ResultPage;

	@BeforeClass
	public void launchBrowser() throws EncryptedDocumentException, IOException {

		logger=org.apache.log4j.Logger.getLogger("VelocityMaven");
		
		
	    PropertyConfigurator.configure("log4j.properties");
       logger.info("Welcome to coverfox testing");
		
		OpenBrowser();
		logger.warn("launching browser");
		Homepage=new CoverfoxHomePage(driver);
		HealthPlanPage=new CoverfoxHealthPlanPage(driver);
		MemeberDetailsPage =new CoverfoxMemeberDetailsPage(driver);
		AddressDetailsPage=new CoverfoxAddressDetailsPage(driver);
		ResultPage=new CoverfoxResultPage(driver);

	}

	@BeforeMethod
	public void CoverfoxPreCondition() throws InterruptedException, EncryptedDocumentException, IOException {
		
		Homepage.clickOngenderOFHomePage();
		logger.info("click on gender button ");
		
		HealthPlanPage.ClickOnNextButtonOnHealthPlanPage();
		logger.info("click on nextButtonOnHealthPlanPage button ");
		
		MemeberDetailsPage.selectAgeDropDown(Utility.readDataFromExcel("Sheet4", 0, 0));
		logger.info("selecting drop down ");
		
		MemeberDetailsPage.clickOnNextButtonOnMemberDetailsPage();
		logger.info("click on nextButtonOnMemberDetailsPage button ");
		
		AddressDetailsPage.EnterPincode(Utility.readDataFromExcel("Sheet4", 0, 1));
		logger.info("Enter pinCode ");
		
		AddressDetailsPage.EntermobileNumber(Utility.readDataFromExcel("Sheet4", 0, 2));
		logger.info("Enter mobileNumber ");
		
		AddressDetailsPage.clickOnContinueButtonOnAddressDetailsPage();
		logger.info("click on nextButtonOnAddressDetailsPage button ");
		
		Thread.sleep(4000);

	}
	@Test
	public void ValidateCoverfoxPlan() throws IOException
	{
		
		//Assert.fail();
		int PlanNumberfromTest = ResultPage.getPlanNumberfromTest();
		
		int PlanNumberfromCards = ResultPage.getPlanNumberFromCards();
		
		Assert.assertEquals(PlanNumberfromTest,PlanNumberfromCards);
		
		Reporter.log("Plans are matching TC Passed",true);
		
		
	}
	
	@AfterClass
	public void CloseBrowser()
	{
		
		logger.warn("closing the browser");
		CloseBrowserWindow();
	}
	
}

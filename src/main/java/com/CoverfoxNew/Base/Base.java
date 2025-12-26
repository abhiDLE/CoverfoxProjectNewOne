	package com.CoverfoxNew.Base;


import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;

import com.CoverfoxNew.Utility.Utility;

public class Base {
	
  protected static WebDriver driver;
	
	public void OpenBrowser() throws IOException
	{
		
		 driver=new ChromeDriver();
		 driver.get(Utility.readDataFromPropertiesFile("url"));
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));
		 Reporter.log("launching browser", true);
		 
		 
	}
	
	public void CloseBrowserWindow()
	{
		Reporter.log("closing browser", true);
		driver.quit();
	}
	
	

}

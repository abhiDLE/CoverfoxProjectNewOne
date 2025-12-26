package com.CoverfoxNew.Utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Driver;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.testng.Reporter;


public class Utility {
	
	//read data from excel
	//Screenshot
	//scroll into view 
	
	
	//read Data From Excel
	public static String readDataFromExcel(String SheetName,int row,int cell) throws EncryptedDocumentException, IOException
	{
		
		FileInputStream myfile=new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\resources\\testData\\ExcelSheet.xlsx");
		Sheet mysheet = WorkbookFactory.create(myfile).getSheet(SheetName);
		String data = mysheet.getRow(row).getCell(cell).getStringCellValue();
		Reporter.log("reading data from excel", true);
		return data;
	}

	
	//screenshot
	
	public static void takesScreenshot(WebDriver driver,String screenshotName) throws IOException
	{
		
		File source = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		 
		File dest=new File(System.getProperty("user.dir")+screenshotName+".png");
		
		
		FileHandler.copy(source, dest);
		
		Reporter.log("Taking screenshot", true);
		
	}
	
	//scroll into view 
	
	public static void scrollIntoView(WebDriver driver,WebElement element)
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeAsyncScript("arguments[0].scrollIntoView(true)", element);
		
		Reporter.log("scrolling into view  page ", true);
		
		
	}
	//read data from PropertiesFile
	
	public static  String readDataFromPropertiesFile(String key) throws IOException
	{
		
		Properties prop=new Properties();
		FileInputStream myfile=new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\resources\\testData\\coverfox.properties");
				
		prop.load(myfile);
		
		String value = prop.getProperty(key);
		
		Reporter.log("reading data " +key+ " from properties file", true);
		
		return value;
		
		
		
	}
	
	
	
	}
	
	
	


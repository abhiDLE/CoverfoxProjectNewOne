package com.CoverfoxNew.Listener;

import java.io.IOException;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.CoverfoxNew.Base.Base;
import com.CoverfoxNew.Utility.Utility;

public class Listener extends Base  implements  ITestListener {
	
	@Override
	public void onTestSuccess(ITestResult result) {
		
		Reporter.log("Test"+result.getName()+" is sucess", true);
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		
		Reporter.log("Test"+result.getName()+"is failure", true);
		
		try {
			Utility.takesScreenshot(driver,result.getName()+"Failed");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	
}

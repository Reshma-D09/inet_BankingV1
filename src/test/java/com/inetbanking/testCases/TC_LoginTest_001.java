package com.inetbanking.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.inetbanking.pageObjects.LoginPage;

public class TC_LoginTest_001 extends BaseClass 
{
	@Test
	public void loginTest()
	{
		
    	logger.info("URL is opened");
		//creating object
	LoginPage lp=new LoginPage(driver);
		//using this object, we can call these methods
		lp.setUserName(username);
		logger.info("Entered username");
		
		lp.setPassword(password);
		logger.info("Entered password");
		
		lp.clickSubmit();
		
		if(driver.getTitle().equals(" Guru99 Bank Manager HomePage"))
		{
			Assert.assertTrue(true);
			logger.info("Login Test Passed");
		}else
		{
			Assert.assertTrue(false);
			logger.info("Login Test Failed");
		}
	}
	
	

}

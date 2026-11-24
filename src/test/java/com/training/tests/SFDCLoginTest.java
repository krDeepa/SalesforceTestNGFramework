package com.training.tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.training.base.BaseTest;
import com.training.pages.SFDCLoginPage;

public class SFDCLoginTest extends BaseTest {
	SFDCLoginPage loginPage;	
	
	@BeforeMethod (alwaysRun=true)
	public void loadApplication() {			
		launchApplicationWithoutStoredProfile();
		loginPage=new SFDCLoginPage(driver);
	}		
	@Test (groups= {"errorMsg"})
	public void TC1_LoginErrorMessage() throws InterruptedException {
		//loginPage.clickLoginWithUsername();
		String user=propFile.readPropertiesFile("user");
		loginPage.enterUsername(user);
		loginPage.clickLoginButton();	
		loginPage.clickLoginButton();		
		loginPage.waitTillPageLoads(2);
		String expectedErrorMsg="Error: Please enter your password.";
		String actualErrorMsg=loginPage.getError();	
		Assert.assertTrue(actualErrorMsg.equals(expectedErrorMsg),"Password error message is not displayed");
		System.out.println("TC1 is passed");		
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}
	@Test (groups= {"smoke","regression"})
 	public void TC2_ValidLogin() {		
		String user=propFile.readPropertiesFile("user");
		loginPage.enterUsername(user);
		loginPage.clickLoginButton();
		String pwd=propFile.readPropertiesFile("password");
		loginPage.enterPassword(pwd);
		loginPage.checkRememberMe();
		loginPage.clickLoginButton();
		try {
			Thread.sleep(16000);
		} catch (InterruptedException e) {			
			e.printStackTrace();
		}
		loginPage.authenticateUser();
		String expectedUser="Deepa";
		String username=loginPage.validateDisplayedUserName();		
		Assert.assertTrue(username.contains(expectedUser),"Username is not as expected");
		System.out.println("TC2 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);				
	}

	@Test(groups= {"errorMsg"})
	public void TC3_CheckWithRemMe() throws InterruptedException {
		String user=propFile.readPropertiesFile("user");
		loginPage.enterUsername(user);
		loginPage.clickLoginButton();
		String pwd=propFile.readPropertiesFile("password");
		loginPage.enterPassword(pwd);
		loginPage.checkRememberMe();
		loginPage.clickLoginButton();
		try {
			Thread.sleep(16000);
		} catch (InterruptedException e) {			
			e.printStackTrace();
		}
		loginPage.authenticateUser();
		loginPage.clickOnUserMenuDropdown();
		loginPage.clickLogout();		
		String userName=propFile.readPropertiesFile("user");		
		String savedUser=loginPage.validateSavedUser(userName);
		loginPage.checkRememberMe();
		Assert.assertTrue(savedUser.equals(user),"Incorrect user name");
		System.out.println("TC3 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
		
	}
	@Test(groups= {"errorMsg"})
	public void TC4_forgotPwdA() {
		loginPage.clickOnForgotPwdlink();
		String userName=propFile.readPropertiesFile("user");
		loginPage.enterUserID(userName);
		loginPage.clickContinue();
		String expectedPwdResetMsg="Check Your Email";
		String actualPwdResetMsg=loginPage.verifyPwdResetEmailPage();	
		Assert.assertTrue(expectedPwdResetMsg.equals(actualPwdResetMsg), "Password reset email has not been sent");
		loginPage.returnToLogin();
		System.out.println("TC 4A is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}
	@Test(groups= {"errorMsg","regression"})
	public void TC4B_forgotPwdB() {
		String user=propFile.readPropertiesFile("user");
		loginPage.enterUsername(user);
		loginPage.clickLoginButton();
		loginPage.enterPassword("user123");
		loginPage.clickLoginButton();
		String expectedErrorMsg="Error: Please check your username and password. If you still can't log in, contact your Salesforce administrator.";
		String actualErrorMsg=loginPage.validateForgotPwdError();	
		Assert.assertTrue(expectedErrorMsg.equals(actualErrorMsg), "Login Error message is not displayed");
		System.out.println("TC 4B is passed");		
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	
	}
	@AfterMethod(alwaysRun=true)
	public void teardown() {
		closeApplication();
	}

}

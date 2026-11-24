package com.training.tests;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.training.base.BaseTest;
import com.training.pages.CreateAccountPage;

public class CreateAccountTest extends BaseTest {
	
	CreateAccountPage accountPage;
	
	@BeforeMethod(alwaysRun=true)
	public void loadAndLoginApplication() {
		driver=launchApplication();					
		login();		
		accountPage=new CreateAccountPage(driver);
	}
	
	@Test (groups= {"regression","smoke"})
	public void TC10_createAccount() {
		accountPage.gotoAccountsTab();
		String ExpectedAccntName="AutoAccount"+System.currentTimeMillis();
		String actualAccntName=accountPage.createNewAccount(ExpectedAccntName);
		Assert.assertTrue(ExpectedAccntName.equals(actualAccntName),"Account names do not match");	
		System.out.println("TC10 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);		
	}
	
	@Test (groups= {"regression"})
	public void TC_11createView() {
		accountPage.gotoAccountsTab();
		String ExpectedviewName="AutoView"+ System.currentTimeMillis();
		String ActualviewName=accountPage.createAccountView(ExpectedviewName);
		Assert.assertTrue(ExpectedviewName.equals(ActualviewName),"Created view name is not as expected") ;
		System.out.println("TC11 is passed");	
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);	
	}
	
	@Test
	public void TC12_editView() {
		accountPage.gotoAccountsTab();
		String ExpectedviewName="AutoView"+ System.currentTimeMillis();	
		String actualViewName=accountPage.editView(ExpectedviewName);
		assertTrue(ExpectedviewName.equals(actualViewName), "View name does not match");
		Boolean columnIsDisplayed=accountPage.validateLastActivityColumn();
		Assert.assertTrue(columnIsDisplayed);
		Boolean accountsContainA=accountPage.validateAccounts();
		Assert.assertTrue(accountsContainA);
		System.out.println("TC12 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);	
		
	}
	
	@Test (groups= {"regression"})
	public void TC13_mergeAccounts() {
		accountPage.gotoAccountsTab();
		String accntName="AutoAccount"+System.currentTimeMillis();
		String actualAccntName=accountPage.createNewAccount(accntName);
		accountPage.gotoAccountsTab();
		accntName="AutoAccount"+System.currentTimeMillis();
		actualAccntName=accountPage.createNewAccount(accntName);
		accountPage.gotoAccountsTab();
		String toBeMergedAccntName=accountPage.mergeAccounts();
		String actualMergedAccntName=accountPage.validateMergedAccnt();		
		System.out.println(toBeMergedAccntName);
		System.out.println(actualMergedAccntName);
		assertTrue(toBeMergedAccntName.equals(actualMergedAccntName), "Account names do not match!");	
		System.out.println("TC 13 is Passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}
	
	@Test (groups= {"regression"})
	public void TC14_accountReport() {
		accountPage.gotoAccountsTab();
		String expectedName=accountPage.createAccountReport();	
		String actualName=accountPage.validateReport();
		assertTrue(expectedName.equals(actualName), "Report names do not match");
		System.out.println("TC14 is passed");	
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}
	
	
	@AfterMethod(alwaysRun =true)
	public void teardown() {
		closeApplication();
	}
	

}

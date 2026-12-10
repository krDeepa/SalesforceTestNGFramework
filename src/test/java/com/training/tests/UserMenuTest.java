package com.training.tests;

import static org.testng.Assert.assertTrue;

import java.util.Arrays;
import java.util.LinkedList;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.training.base.BaseTest;
import com.training.pages.UserMenuPage;

public class UserMenuTest extends BaseTest {
	UserMenuPage userMenuPage;
	SoftAssert softAssert=new SoftAssert();
	
	@BeforeMethod(alwaysRun=true)
	public void loadAndLoginApplication() {
		driver=launchApplication();					
		login();		
		userMenuPage=new UserMenuPage(driver);
	}
	
	@Test (groups= {"regression"})
	public void TC5_userMenu() {	
		LinkedList<String> expectedMenu=new LinkedList<String>(Arrays.asList("My Profile","My Settings","Developer Console","Switch to Lightning Experience","Logout"));
		userMenuPage.clickOnUserMenuDropdown();
		LinkedList<String> userMenuItems=userMenuPage.validateUserMenuItems();	
		Assert.assertTrue(expectedMenu.equals(userMenuItems),"User Menu items are not as expected");
		System.out.println("TC 05 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}
	@Test
	public void TC6_myProfile() {
		userMenuPage.clickOnUserMenuDropdown();
		userMenuPage.validateDisplayedUserName();
		userMenuPage.validateUserMenuItems();
		userMenuPage.clickOnMyProfile();		
		userMenuPage.clickOnEditProfile();
		String lastname="QA";
		String actualEditedName=userMenuPage.editAboutTab(lastname);
		String expectedUserName=userMenuPage.getUserProfileName();
		softAssert.assertTrue(actualEditedName.equals(expectedUserName),"User name is not as excpected" );
		String postedContent=userMenuPage.clickOnPostComment();
		softAssert.assertTrue(postedContent.equals("Posting text through TestNG automation framework."), "Post is not successful");
		Boolean uploaded=userMenuPage.uploadFile();
		softAssert.assertTrue(uploaded, "File is not uploaded");
		userMenuPage.uploadPhoto();
		softAssert.assertAll("TC06 is Failed");		
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}
	
	@Test
	public void TC7_mySettings() {	
		String tabName=null;
		userMenuPage.clickOnUserMenuDropdown();
		userMenuPage.validateDisplayedUserName();
		userMenuPage.validateUserMenuItems();
		userMenuPage.clickOnMySettings();
		userMenuPage.downloadLoginHistory();
		tabName=userMenuPage.displayAndLayout();
		softAssert.assertTrue(tabName.equalsIgnoreCase("Report"), "Reports is not added in Selected Tabs list");
		tabName=userMenuPage.verifySalesChatter();
		softAssert.assertTrue(tabName.equals("Reports"), "Reports tab is not present in SalesforceChatter page");
		tabName=userMenuPage.verifySales();
		softAssert.assertTrue(tabName.equals("Reports"), "Reports tab is not present in Sales page");
		tabName=userMenuPage.verifyMarketing();
		softAssert.assertTrue(tabName.equals("Reports"), "Reports tab is not present in Marketing page");
		tabName=userMenuPage.verifyContent();
		//Assert.assertTrue(tabName.equals("Reports"), "Reports tab is not present in Content page");
		userMenuPage.clickOnUserMenuDropdown();
		userMenuPage.clickOnMySettings();
		userMenuPage.clickOnEmailSettings();
		userMenuPage.clickOnCalendersAndReminders();
		softAssert.assertAll();		
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}	
	
	@Test
	public void TC8_developersConsole() {
		userMenuPage.clickOnUserMenuDropdown();
		userMenuPage.clickOnDevelopersConsole();
		System.out.println("TC08 is Passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}
	
	@Test (groups= {"smoke", "regression"})
	public void TC9_logout() {
		userMenuPage.clickOnUserMenuDropdown();
		userMenuPage.clickLogout();
		String expectedText="Salesforce login";
		String actualText=userMenuPage.validateLogout();
		Assert.assertTrue(actualText.equals(expectedText), "Login page is not displayed");
		System.out.println("TC09 is Passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}
	
	@Test (groups= {"smoke", "regression"})
	public void TC33_verifyLoggedInUser() {
		userMenuPage.gotoHomeTab();
		String expectedUserName=userMenuPage.validateDisplayedUserName();		
		String actualUserName=userMenuPage.usernameLink();
		assertTrue(expectedUserName.equals(actualUserName),"Username is incorrect");
		userMenuPage.clickUserName();
		String actualURL=userMenuPage.validateUrl();
		//System.out.println(actualURL);
		assertTrue(actualURL.contains("UserProfile"), "User Profile page is not displayed");
		System.out.println("TC33 is Passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}		
	@Test (groups= {"smoke", "regression"})
	public void TC34_editLastName() {
		userMenuPage.gotoHomeTab();		
		userMenuPage.clickUserName();
		userMenuPage.clickOnEditProfile();
		String lastname="K.R.";
		String actualEditedName=userMenuPage.editAboutTab(lastname);
		String expectedUserName=userMenuPage.getUserProfileName();
		Assert.assertTrue(actualEditedName.equals(expectedUserName),"User Profile name is not as excpected" );
		String expectedUserMenuName=userMenuPage.validateDisplayedUserName();
		Assert.assertTrue(actualEditedName.equals(expectedUserMenuName),"User Menu name is not as excpected" );
		userMenuPage.gotoHomeTab();	
		String expectedCurrentUserNameHome=userMenuPage.usernameLink();
		Assert.assertTrue(actualEditedName.equals(expectedCurrentUserNameHome),"Current user name is not as excpected" );
		System.out.println("TC34 is Passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}	
	
	public void TC35_customizeTab() {
		userMenuPage.gotoHomeTab();		
		userMenuPage.customizeTabs();
		String tabname=userMenuPage.removeTab("Chatter");
		Boolean isDisplayed=userMenuPage.validateRemovedTab(tabname);
		Assert.assertTrue(isDisplayed, "Removed tab should not be displayed");
		userMenuPage.clickOnUserMenuDropdown();
		userMenuPage.clickLogout();
		try 
		{ 
			Thread.sleep(1000); 
		} 
		catch (InterruptedException e)
		{
		 
		 e.printStackTrace(); 
		 }	
		login();
		UserMenuPage userMenuPage=new UserMenuPage(driver);
		isDisplayed=userMenuPage.validateRemovedTab(tabname);
		Assert.assertTrue(isDisplayed, "Removed tab should not be displayed");
		System.out.println("TC35 is Passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}
	@AfterMethod(alwaysRun =true)
	public void teardown() {
		closeApplication();
	}
	

}

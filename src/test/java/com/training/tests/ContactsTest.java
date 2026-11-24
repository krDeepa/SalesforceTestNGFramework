package com.training.tests;

import static org.testng.Assert.assertTrue;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.training.base.BaseTest;
import com.training.pages.ContactsPage;
import com.training.utilities.Screenshots;

public class ContactsTest extends BaseTest{
	
	ContactsPage contactsPage;	
	String contactLastName="dkr"+System.currentTimeMillis();
	@BeforeMethod(alwaysRun=true)
	public void loadAndLoginApplication() {
		driver=launchApplication();						
		login();
		contactsPage=new ContactsPage(driver);		
	}	
	
	@Test (groups= {"regression","smoke"})
	public void TC25_createNewContact() {		
		contactsPage.gotoContactsTab();
		contactsPage.clickNewContact();	
		contactsPage.createNewContact(contactLastName);
		String actualName=contactsPage.saveContact();	
		String expectedName=contactLastName;
		Assert.assertTrue(actualName.equals(expectedName), "Contact name is incorrect");
		System.out.println("TC 25 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);		
	}
	@Test (groups= {"regression","smoke"})
	public void TC26_createNewView() {
		
		contactsPage.gotoContactsTab();
		contactsPage.clickNewView();
		String expectedName="View"+System.currentTimeMillis();		
		String actualName=contactsPage.createNewView(expectedName);		
		Assert.assertTrue(actualName.equals(expectedName), "Contact name is incorrect");
		System.out.println("TC 26 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);		
	}
	@Test (groups= {"regression","smoke"})
	public void TC27_recentlyCreated() {
		
		contactsPage.gotoContactsTab();		
		String expectedName=contactLastName;		
		String actualName=contactsPage.selectRecentlyViewed();	
		Assert.assertTrue(actualName.equals(expectedName), "Contact name is incorrect");
		System.out.println("TC 27 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);		
	}
	
	@Test (groups= {"regression","smoke"})	
	public void TC28_myContacts() {
		
		contactsPage.gotoContactsTab();						
		String actualName=contactsPage.selectMyContacts();		
		Assert.assertTrue(actualName.contains("dkr"), "Contact name is incorrect");
		System.out.println("TC 28 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);		
	}	
	
	@Test (groups= {"regression","smoke"})	
	public void TC29_contactPage() {
		
		contactsPage.gotoContactsTab();
		String expectedName=contactsPage.clickOnContactName();			
		String actualName=contactsPage.contactDetails();		
		Assert.assertTrue(actualName.equals(expectedName), "Contact name is incorrect");
		System.out.println("TC 29 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);		
	}	
	@Test (groups= {"regression","smoke"})	
	public void TC30_contactViewError() {
		
		contactsPage.gotoContactsTab();
		contactsPage.clickNewView();			
		String errorMsgActual=contactsPage.enterBlankViewName();		
		String errorMsgExpected="Error: You must enter a value";
		Assert.assertTrue(errorMsgExpected.equals(errorMsgActual), "Error message is not displayed");
		System.out.println("TC30 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);	
	}
	
	@Test (groups= {"regression","smoke"})
	public void TC31_cancelContactView() {		
		contactsPage.gotoContactsTab();
		contactsPage.clickNewView();			
		String expectedViewName="ABCD";
		String actualViewName=contactsPage.cancelNewView();			
		Assert.assertFalse(actualViewName.equals(expectedViewName),"View is created!!");
		System.out.println("TC31 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);	
	}
	
	@Test (groups= {"regression","smoke"})
	public void TC32_saveAndNewContact() {		
		contactsPage.gotoContactsTab();
		contactsPage.clickNewContact();
		String expectedContactLastName="dkr"+System.currentTimeMillis();
		contactsPage.createNewContact(expectedContactLastName);
		String expectedHeader="New Contact";
		String actualHeader=contactsPage.saveAndNewContact();
		assertTrue(expectedHeader.equals(actualHeader), "New contact page did not open");		
		String actualRecentContact=contactsPage.validateRecentContact();
		assertTrue(actualRecentContact.equals(expectedContactLastName), "New contact is not created");
		System.out.println("TC 32 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);	
	}
	
	@AfterMethod(alwaysRun =true)
	public void teardown() {		
		closeApplication();
	}
	

}

package com.training.tests;

import static org.testng.Assert.assertTrue;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.training.base.BaseTest;
import com.training.pages.LeadsPage;

public class LeadsTest extends BaseTest{
	LeadsPage leadsPage;
	
	
	@BeforeMethod(alwaysRun=true)
	public void loadAndLoginApplication(Method method) {		
		driver=launchApplication();						
		login();
		leadsPage=new LeadsPage(driver);		
	}
	
	@Test (groups= {"smoke"})
	public void TC20_goToLeadsTab() {
		leadsPage.goToLeadsTab();	
		System.out.println("TC20 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);		
	}
	
	@Test (groups= {"regression","smoke"})
	public void TC21_leadsViewDropdown() {
		leadsPage.goToLeadsTab();	
		List<String> actualList=leadsPage.leadsViewDropdown();
		List<String> expectedList=new LinkedList<String>(Arrays.asList("All Open Leads","My Unread Leads","Recently Viewed Leads","Today's Leads","View - Custom 1","View - Custom 2"));
		assertTrue(expectedList.equals(actualList), "Dropdown values are not as expected");
		System.out.println("TC21 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);		
	}
	@Test (groups= {"regression","smoke"})
	public void TC22_leadsDefaultView() {
		leadsPage.goToLeadsTab();	
		leadsPage.selectTodaysLeads();
		leadsPage.clickOnUserMenuDropdown();
		leadsPage.clickLogout();			
		try 
		{ 
			Thread.sleep(1000); 
		} 
		catch (InterruptedException e)
		{
		 
		 e.printStackTrace(); 
		 }	
		//leadsPage.waitTillPageLoads(4);
		login();
		leadsPage=new LeadsPage(driver);
		leadsPage.goToLeadsTab();
		String actualName=leadsPage.verifyView();
		String expectedName="Today's Leads";
		assertTrue(actualName.equals(expectedName),"View is not as expected");
		System.out.println("TC22 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);		
	}
	
	@Test (groups= {"regression","smoke"})
	public void TC23_todaysLeadsView() {
		leadsPage.goToLeadsTab();	
		leadsPage.selectTodaysLeads();			
		String actualName=leadsPage.verifyView();
		String expectedName="Today's Leads";
		assertTrue(actualName.equals(expectedName),"View is not as expected");
		System.out.println("TC23 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);		
	}
	@Test (groups= {"regression","smoke"})
	public void TC24_newLead() {
		leadsPage.goToLeadsTab();			
		String actualName=leadsPage.createNewLead();	
		String expectedName="ABCD";
		assertTrue(actualName.equals(expectedName),"Lead name not as expected");
		System.out.println("TC24 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);		
	}
	
	
	@AfterMethod(alwaysRun =true)
	public void teardown() {
		closeApplication();
	}
		
}

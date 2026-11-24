package com.training.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.training.base.BaseTest;
import com.training.pages.RandomScenariosPage;


public class RandomScenariosTest extends BaseTest{
	
	RandomScenariosPage randomScenariosPage;
	
	@BeforeMethod(alwaysRun=true)
	public void loadAndLoginApplication() {
		
		driver=launchApplication();					
		login();		
		randomScenariosPage=new RandomScenariosPage(driver);
	}
	
	@Test (groups= {"regression"})
	public void TC36_blockEvent() {		
		randomScenariosPage.gotoHomeTab();		
		randomScenariosPage.clickCurrentDateLink();
		randomScenariosPage.clickOnTime8();
		randomScenariosPage.selectSubject();
		String text=randomScenariosPage.enterDatesAndSave();			
		assertTrue(text.equals("Other"),"Event does not match");
		System.out.println("TC36 is Passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}
	@Test (groups= {"regression"})
	public void TC37_blockRecurringEvent() {		
		randomScenariosPage.gotoHomeTab();		
		randomScenariosPage.clickCurrentDateLink();
		randomScenariosPage.clickOnTime4();
		randomScenariosPage.selectSubject();
		String event=randomScenariosPage.enterDetailsAndSave();			
		assertTrue(event.equals("Recurring Event"),"Event does not match");
		String eventMonth=randomScenariosPage.validateMonthView();
		assertTrue(eventMonth.equals("Recurring Event"),"Recurring Event is not created");
		System.out.println("TC37 is Passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}	
	
	@AfterMethod(alwaysRun =true)
	public void teardown() {
		closeApplication();
	}
 
}

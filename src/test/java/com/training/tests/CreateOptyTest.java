package com.training.tests;

import static org.testng.Assert.assertTrue;

import java.util.Arrays;
import java.util.LinkedList;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.training.base.BaseTest;
import com.training.pages.CreateOptyPage;


public class CreateOptyTest extends BaseTest{
	
	CreateOptyPage optyPage;
	
	@BeforeMethod(alwaysRun=true)
	public void loadAndLoginApplication() {
		driver=launchApplication();
		login();		
		optyPage=new CreateOptyPage(driver);
	}
	
	@Test (groups= {"regression","smoke"})
	public void TC15_OptyDropdown() {	
		
		optyPage.gotoOpportunityTab();
		LinkedList<String> actualList=optyPage.verifyViewDropdown();	
		LinkedList<String> ExpectedList=new LinkedList<String>(Arrays.asList("All Opportunities", "Closing Next Month", "Closing This Month", "My Opportunities","New Last Week", "New This Week","Opportunity Pipeline","Private", "Recently Viewed Opportunities", "Won"));
		assertTrue(ExpectedList.equals(actualList),"Dropdown list is not as expected");		
		System.out.println("TC15 is passed");	
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}
	
	@Test (groups= {"regression","smoke"})
	public void TC16_createNewOpty() {	
		
		optyPage.gotoOpportunityTab();
		String optyName=optyPage.createNewOpty();
		assertTrue(optyName.equals("SampleOpportunity"), "Opportunity name does not match");		
		System.out.println("TC16 is passed");	
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}
	@Test (groups= {"regression"})
	public void TC17_optyPipelineReport() {	
		
		optyPage.gotoOpportunityTab();
		String actualReportName=optyPage.clickOnOptyPipelineReport();	
		String expectedReportName="Opportunity Pipeline";
		assertTrue(expectedReportName.equals(actualReportName), "Report name is not as expected");		
		System.out.println("TC17 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}
	
	@Test (groups= {"regression"})
	public void TC18_stuckOptyReport() {	
		
		optyPage.gotoOpportunityTab();
		String actualReportName=optyPage.clickOnstuckOptyReport();
		String expectedReportName="Stuck Opportunities";
		assertTrue(expectedReportName.equals(actualReportName), "Report name is not as expected");		
		System.out.println("TC18 is passed");
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}
	@Test (groups= {"regression"})
	public void TC19_qtrlySummaryReport() {	
		
		optyPage.gotoOpportunityTab();
		String actualReportName=optyPage.clickOnQtrlySummaryReport();	
		String expectedReportName="Opportunity Report";	
		assertTrue(expectedReportName.equals(actualReportName), "Report name is not as expected");		
		System.out.println("TC19 is passed");		
		methodName=Thread.currentThread().getStackTrace()[1].getMethodName();
		screenshot.captureScreenshots(driver, methodName);
	}
	
	
	@AfterMethod(alwaysRun =true)
	public void teardown() {
		closeApplication();
	}

}
	
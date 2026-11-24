package com.training.pages;

import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.training.base.BasePage;

public class CreateOptyPage extends BasePage {

	public CreateOptyPage(WebDriver driver) {
		super(driver);		
	}
	
	@FindBy(linkText="Opportunities")
	WebElement OptyTab;
	
	@FindBy(xpath="//select[@name='fcf']")
	WebElement viewDropdown;
	
	@FindBy(xpath="//input[@title='New']")
	WebElement newOpty;
	
	@FindBy(id="opp3")
	WebElement optyName;
	
	@FindBy(id="opp4")
	WebElement accntName;
	
	@FindBy(xpath="//span[@class='dateFormat']/a")
	WebElement closeDateToday;

	@FindBy(id="opp11")
	WebElement stage;
	
	@FindBy(id="opp12")
	WebElement probability;
	
	@FindBy(id="opp6")
	WebElement lead;
	
	@FindBy(id="opp17")
	WebElement campaignSource;
	
	@FindBy(xpath="//img[@title='Primary Campaign Source Lookup (New Window)']")
	WebElement lookupIconCampaign;
	
	@FindBy(id="resultsFrame")
	WebElement resultsFrame;
	
	@FindBy(xpath="//tr[@class='dataRow even last first']//a")
	WebElement firstRowAccount;
	
	@FindBy(name="save")
	WebElement saveOpty;
	
	@FindBy(xpath="//div[@class='content']/h2")
	WebElement optyHeader;
	
	@FindBy(linkText="Opportunity Pipeline")
	WebElement OptyPipelineReport;
	
	@FindBy(xpath="//div[@class='content']/h1")
	WebElement reportHeader;
	
	@FindBy(linkText="Stuck Opportunities")
	WebElement stuckOptyReport;
	
	@FindBy(id="quarter_q")
	WebElement interval;
	
	@FindBy(id="open")
	WebElement include;
	
	@FindBy(xpath="//input[@title='Run Report']")
	WebElement runReport;
	
	
	
 
	public void gotoOpportunityTab() {			
		
		buttonClick(OptyTab);
	}

	public LinkedList<String> verifyViewDropdown() {
		
		Select selectDropdown=new Select(viewDropdown);
		List<WebElement> dropdownValues=selectDropdown.getOptions();
		LinkedList<String> actualList=new LinkedList<String>();
		for(WebElement element:dropdownValues) {
			actualList.add(element.getText());				
		}
		buttonClick(viewDropdown);
		return actualList;
	}

	public String createNewOpty() {		
		buttonClick(newOpty);
		enterText(optyName, "SampleOpportunity");
		enterText(accntName, "sample");
		buttonClick(closeDateToday);				
		Select stageDropdown=new Select(stage);
		stageDropdown.selectByIndex(2);
		enterText(probability, "30");		
		Select leadDropdown=new Select(lead);
		leadDropdown.selectByIndex(2);
		enterText(campaignSource, "user");
		buttonClick(lookupIconCampaign);
		String parentWindow=getCurrentWindowHandle();
		Set<String> handles=getAllWindowHandles();
		for(String handle:handles) {
			switchToWindow(handle);
		}		
		switchToFrame(resultsFrame);
		buttonClick(firstRowAccount);
		switchToWindow(parentWindow);
		buttonClick(saveOpty);	
		switchToDefaultWindow();		
		String optyName=optyHeader.getText();	
		return optyName;
			
	}

	public String  clickOnOptyPipelineReport() {
		
		buttonClick(OptyPipelineReport);
		String actualReportName=reportHeader.getText();
		return actualReportName;	
	}

	public String clickOnstuckOptyReport() {
			
		buttonClick(stuckOptyReport);
		String actualReportName=reportHeader.getText();
		return actualReportName;
	}

	public String clickOnQtrlySummaryReport() {		
		Select intervalDropdown=new Select(interval);
		intervalDropdown.selectByValue("curnext1");		
		Select includeDropdown=new Select(include);
		includeDropdown.selectByIndex(3);
		buttonClick(runReport);		
		String actualReportName=reportHeader.getText();
		return actualReportName;
	}

}

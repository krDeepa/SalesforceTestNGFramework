package com.training.pages;

import static org.testng.Assert.assertTrue;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.training.base.BasePage;

public class LeadsPage extends BasePage{

	public LeadsPage(WebDriver driver) {
		super(driver);		
	}
	
	@FindBy(linkText="Leads")
	WebElement leadsTab;
	
	@FindBy(id="fcf")
	WebElement view;
	
	@FindBy(name="go")
	WebElement goButton;
	
	@FindBy(name="fcf")
	WebElement view1;
	
	@FindBy(name="new")
	WebElement newLead;
	
	@FindBy(id="name_lastlea2")
	WebElement lastName;
	
	@FindBy(id="lea3")
	WebElement company;
	
	@FindBy(xpath="(//input[@name='save'])[1]")
	WebElement save;
	
	@FindBy(xpath="//div[@class='content']/h2")
	WebElement headerLead;
	
	public void goToLeadsTab() {
		buttonClick(leadsTab);		
	}
	
	public List<String> leadsViewDropdown() {		
		Select viewDropdown=new Select(view);
		List<WebElement> listOptions=viewDropdown.getOptions();
		List<String> actualList=new LinkedList<String>();		
		for(WebElement element:listOptions) {
			actualList.add(element.getText());			
		}	
		buttonClick(view);
		return actualList;				
	}
	public void selectTodaysLeads() {		
		Select viewDropdown=new Select(view);
		viewDropdown.selectByVisibleText("Today's Leads");
	}
	public String verifyView() {
		buttonClick(goButton);	
		Select viewDropdown=new Select(view1);
		String selectedOption=viewDropdown.getFirstSelectedOption().getText();
		return selectedOption;		
	}

	public String createNewLead() {
		buttonClick(newLead);
		enterText(lastName,"ABCD");	
		enterText(company,"ABCD");	
		buttonClick(save);		
		String leadName=headerLead.getText();
		return leadName;		
	}
	
		
		
	
		
	



}

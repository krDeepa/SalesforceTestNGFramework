package com.training.pages;


import static org.testng.Assert.assertTrue;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import com.training.base.BasePage;

public class RandomScenariosPage extends BasePage {

	public RandomScenariosPage(WebDriver driver) {
		super(driver);		
	}
	@FindBy(linkText="Home")
	WebElement homeTab;
	
	@FindBy(xpath="//span[@class='pageDescription']/a")
	WebElement currentDate;
	
	@FindBy(xpath="//div[@id='p:f:j_id25:j_id61:28:j_id64']/a")
	WebElement timeLink8;
	
	@FindBy(xpath="//div[@id='p:f:j_id25:j_id61:20:j_id64']/a")
	WebElement timeLink4;
	
	@FindBy(className="comboboxIcon")
	WebElement subjectCombobox;
	
	@FindBy(xpath="//li[@class='listItem4']/a")
	WebElement otherOption;
	
	@FindBy(id="EndDateTime_time")
	WebElement endDateTime;
	
	@FindBy(id="timePickerItem_42")
	WebElement timePicker9;
	
	@FindBy(id="timePickerItem_38")
	WebElement timePicker7;
	
	@FindBy(name="save")
	WebElement saveButton;
	
	@FindBy(xpath="//a[@title='Busy - Other']/span")
	WebElement otherReminder;
	
	@FindBy(id="IsRecurrence")
	WebElement recurrence;
	
	@FindBy(id="rectypeftw")
	WebElement weekly;	

	@FindBy(id="RecurrenceEndDateOnly")
	WebElement recEndDate;
	
	@FindBy(xpath="(//div[@class='multiLineEventBlock dragContentPointer']/span/img)[1]")
	WebElement eventBlock;
	
	@FindBy(xpath="//a[@title='Month View']/img")
	WebElement monthView;
	
	@FindBy(xpath="//span[@class='eventIcon']/img")
	WebElement eventIcon;
		
	public void gotoHomeTab() {
		buttonClick(homeTab);		
	}

	public void clickCurrentDateLink() {
		buttonClick(currentDate);		
	}

	public void clickOnTime8() {
		buttonClick(timeLink8);		
	}

	public void selectSubject() {
		
		buttonClick(subjectCombobox);
		String parentWindow=getCurrentWindowHandle();
		Set<String> handles=getAllWindowHandles();
		for(String handle:handles) {
			switchToWindow(handle);
		}
		buttonClick(otherOption);		
		switchToWindow(parentWindow);		
	}

	public String enterDatesAndSave() {
		buttonClick(endDateTime);
		buttonClick(timePicker9);
		buttonClick(saveButton);
		scrollToBottom();
		explicitWait(otherReminder, 2);		
		String text=otherReminder.getText();
		return text;		
	}

	public void clickOnTime4() {
		buttonClick(timeLink4);
	}

	public String enterDetailsAndSave() {
		buttonClick(endDateTime);
		buttonClick(timePicker7);
		buttonClick(recurrence);
		buttonClick(weekly);
		LocalDate date=LocalDate.now();
		LocalDate endDate=date.plusDays(14);
		DateTimeFormatter formatter=DateTimeFormatter.ofPattern("MM/dd/yyyy");
		String formattedEndDate=endDate.format(formatter);
		enterText(recEndDate, formattedEndDate);
		buttonClick(saveButton);
		switchToDefaultWindow();
		String text=eventBlock.getAttribute("alt");
		return text;
	}
	public String validateMonthView() {
		
		buttonClick(monthView);								
		String event=eventIcon.getAttribute("title");			
		Actions mouseEvent =new Actions(driver);
		mouseEvent.moveToElement(eventIcon);
		return event;
	}

}

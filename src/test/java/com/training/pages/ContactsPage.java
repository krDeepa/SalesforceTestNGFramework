package com.training.pages;
import java.util.Set;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import com.training.base.BasePage;

public class ContactsPage extends BasePage {
	
	public ContactsPage(WebDriver driver) {
		super(driver);		
	}
	
	@FindBy(linkText="Contacts")
	WebElement contactsTab;
	
	@FindBy(name="new")
	WebElement newContacts;
	
	@FindBy(name="name_lastcon2")
	WebElement lastName;
	
	@FindBy(name="con4")
	WebElement accountName;
	
	@FindBy(className="lookupIcon")
	WebElement lookupIcon;
	
	@FindBy(name="resultsFrame")
	WebElement resultsFrame;
	
	@FindBy(xpath="//tr[@class='dataRow even first']//a")
	WebElement firstRowAccount;
	
	@FindBy(xpath="(//input[@title='Save'])[1]")
	WebElement save;
	
	@FindBy(xpath="(//input[@title='Save & New'])[1]")
	WebElement saveAndNew;
	
	@FindBy(xpath="//div[@class='content']/h2")
	WebElement headerContact;
	
	@FindBy(linkText="Create New View")
	WebElement newView;
	
	@FindBy(id="fname")
	WebElement viewNameElement;	
	
	@FindBy(xpath="(//td[@class='pbButtonb']/input[@title='Save'])[1]")
	WebElement saveView;
	
	@FindBy(className="title")
	WebElement contact;	
	
	@FindBy(id="hotlist_mode")
	WebElement recent;	
	
	@FindBy(name="fcf")
	WebElement view;
	
	@FindBy(xpath="//tr[contains(@class,'first')]/th/a")
	WebElement recentContact;
	
	@FindBy(xpath="(//div[@class='x-grid3-cell-inner x-grid3-col-FULL_NAME']/a/span)[1]")
	WebElement myContact;
	
	@FindBy(name="go")
	WebElement goButton;
	
	@FindBy(xpath="//td[@class='pbTitle']/h2[text()='Contact Detail']")	
	WebElement contactDetail;
	
	@FindBy(xpath="//tr[contains(@class,'first')]/th/a")
	WebElement contactName;
	
	@FindBy(id="con2_ileinner")
	WebElement name;
	
	@FindBy(id="devname")
	WebElement viewUniqueName;
	
	@FindBy(xpath="(//div[@class='requiredInput']/div[@class='errorMsg'])[1]")
	WebElement errorMsgView;	

	@FindBy(xpath="(//td[@class='pbButtonb']/input[@title='Cancel'])[1]")
	WebElement cancelView;
	
	@FindBy(xpath="(//span[@class='mruText'])[1]")
	WebElement recentContactItem;
	
	
	public void gotoContactsTab() {
		
		buttonClick(contactsTab);
	}
	public void clickNewContact() {
		
		buttonClick(newContacts);		
	}
	public void clickNewView() {
		
		buttonClick(newView);		
	}		
	
	public void createNewContact(String contactLastName) {		
		enterText(lastName,contactLastName);
		enterText(accountName,"Auto");
		buttonClick(lookupIcon);	
		String parentWindow=getCurrentWindowHandle();
		Set<String> handles=getAllWindowHandles();
		for(String handle:handles) {
			switchToWindow(handle);
		}		
		switchToFrame(resultsFrame);
		buttonClick(firstRowAccount);		
		switchToWindow(parentWindow);	
	}
	public String saveContact() {
		buttonClick(save);	
		switchToDefaultWindow();			
		String contactName=headerContact.getText();
		return contactName;
	}	
	public String saveAndNewContact() {
		buttonClick(saveAndNew);				
		String contactName=headerContact.getText();
		return contactName;
	}
	public String validateRecentContact() {
		return recentContactItem.getText();
	}
		
	public String createNewView(String viewName) {
		
		enterText(viewNameElement, viewName);		
		buttonClick(saveView);			
		Select contactDropdown=new Select(contact);
		WebElement selectedView=contactDropdown.getFirstSelectedOption();			
		return selectedView.getText();
	}
	public String selectRecentlyViewed() {
		
		Select recentDropdown=new Select(recent);
		recentDropdown.selectByIndex(0);
		return recentContact.getText();
		
	}
	public String selectMyContacts()  {
		Select viewDropdown=new Select(view);
		viewDropdown.selectByIndex(2);		
		viewDropdown.selectByVisibleText("My Contacts");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		//explicitWaitTillVisible(view, 5);
		//implicitWait(10);
		return myContact.getText();
	}
	public String clickOnContactName() {
		
		String selectedContact=contactName.getText();		
		buttonClick(contactName);		
		return selectedContact;	
		
	}
	public String contactDetails() {
		
		if(contactDetail.isDisplayed()) {			
			return name.getText();
		}
		else
			return null;		
		
	}
	public String enterBlankViewName() {
		
		enterText(viewUniqueName, "EFGH");
		buttonClick(saveView);
		return errorMsgView.getText();		
		
	}
	public String cancelNewView() {		
		enterText(viewNameElement,"ABCD");		
		enterText(viewUniqueName, "EFGH");
		buttonClick(cancelView);					
		Select viewDropdown=new Select(view);
		String selectedView=viewDropdown.getFirstSelectedOption().getText();
		return selectedView;		
	}
	

	
	
	
		
		
		
		
		
		
	


}

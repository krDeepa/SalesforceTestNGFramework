package com.training.pages;

import static org.testng.Assert.assertTrue;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import com.training.base.BasePage;

public class CreateAccountPage extends BasePage {	

	public CreateAccountPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(linkText="Accounts")
	WebElement accountsTab;
	
	@FindBy(id="createNew")
	WebElement newAccountButton;
	
	@FindBy(linkText="Account")
	WebElement accountLink;	
	
	@FindBy(id="acc2")
	WebElement accntNameElement;
	
	@FindBy(id="acc6")
	WebElement typeDropdown;
	
	@FindBy(id="00Nbm00003QKyFe")
	WebElement priorityDropdown;
	
	@FindBy(xpath="//td[@id='topButtonRow']/input[@title='Save']")
	WebElement saveNewAccount;
	
	@FindBy(xpath="//div[@class='content']/h2")
	WebElement newAccntHeader;
	
	@FindBy(linkText="Create New View")
	WebElement createNewView;
	
	@FindBy(id="fname")
	WebElement fname;
	
	@FindBy(name="save")
	WebElement saveView;
	
	@FindBy(xpath="//select[@title='View:']")
	WebElement view;
	
	@FindBy(linkText="Edit")
	WebElement editView;
	
	@FindBy(id="fname")
	WebElement viewNameBox;
	
	@FindBy(id="fcol1")
	WebElement field;
	
	@FindBy(id="fop1")
	WebElement operator;
	
	@FindBy(id="fval1")
	WebElement value;
	
	@FindBy(id="colselector_select_0")
	WebElement fieldsToDisplay;
	
	@FindBy(xpath="//a[@id='colselector_select_0_right']/img[@class='rightArrowIcon']")
	WebElement righArrowIcon;
	
	@FindBy(xpath="(//input[@value=' Save '])[2]")
	WebElement saveEditView;

	@FindBy(xpath="//div[@title='Last Activity']")
	WebElement lastActivity;
	
	@FindBy(xpath="//div[@class='x-grid3-cell-inner x-grid3-col-Name']/a/span")	
	List<WebElement> accountNames;
	
	@FindBy(linkText="Merge Accounts")
	WebElement mergeAccountsLink;
	
	@FindBy(id="srch")
	WebElement searchAccount;
	
	@FindBy(xpath="//input[@value='Find Accounts']")
	WebElement findAccountsButton;
	
	@FindBy(id="cid0")
	WebElement accountToMerge1;
	
	@FindBy(id="cid1")
	WebElement accountToMerge2;
	
	@FindBy(xpath="(//tr[@class='dataRow even first']/td)[1]")
	WebElement tobeMerged;
	
	@FindBy(xpath="(//input[@title='Next'])[2]")
	WebElement nextButton;
	
	@FindBy(xpath="(//input[@title='Merge'])[1]")
	WebElement mergeButton;
	
	@FindBy(xpath="(//table[@class='list']//th[@scope='row']/a)[1]")
	WebElement merAccountName;
	
	@FindBy(linkText="Accounts with last activity > 30 days")
	WebElement lastActivityGreaterThan30;
	
	@FindBy(xpath="(//div[@class='x-combo-list-inner']//div[@class='x-combo-list-item'])[1]")
	WebElement createdDate;
	
	@FindBy(name="startDate")
	WebElement startDate;
	
	@FindBy(name="endDate")
	WebElement endDate;
	
	@FindBy(xpath="(//button[text()='Save'])[1]")
	WebElement saveReport;
	
	@FindBy(id="saveReportDlg_reportNameField")
	WebElement reportNameField;
	
	@FindBy(id="saveReportDlg_DeveloperName")
	WebElement reportDevField;
	
	@FindBy(xpath="//button[text()='Save and Run Report']")
	WebElement saveRunReport;	
	
	@FindBy(xpath="//input[@id='buttonNever']")
	WebElement warningButton;
	
	@FindBy(xpath="//div[@class='content']/h1")
	WebElement accountHeader;
	
	@FindBy(id="ext-gen149")
	WebElement dateFieldIcon;

	
	public void gotoAccountsTab() {
		buttonClick(accountsTab);		
	}	
	public String createNewAccount(String expectedAccntName) {		
		
		buttonClick(newAccountButton);
		buttonClick(accountLink);
		enterText(accntNameElement, expectedAccntName);		
		Select type=new Select(typeDropdown);
		type.selectByVisibleText("Technology Partner");
		Select priority=new Select(priorityDropdown);
		priority.selectByValue("High");
		buttonClick(saveNewAccount);
		return newAccntHeader.getText();
	}
	public String createAccountView(String expectedviewName) {	
		
		String AccountWindow=getCurrentWindowHandle();
		buttonClick(createNewView);	
		enterText(fname, expectedviewName);
		buttonClick(saveView);	
		switchToWindow(AccountWindow);							
		Select viewDropdown=new Select(view);
		String displayedView=viewDropdown.getFirstSelectedOption().getText();
		return displayedView;		
	}
	public String editView(String expectedviewName) {		
		String AccountWindow=getCurrentWindowHandle();
		Select viewDropdown=new Select(view);
		viewDropdown.selectByIndex(4);		
		buttonClick(editView);		
		enterText(viewNameBox, expectedviewName);					
		Select fieldDropdown=new Select(field);
		fieldDropdown.selectByVisibleText("Account Name");		
		Select operatorDropdown=new Select(operator);
		operatorDropdown.selectByVisibleText("contains");
		enterText(value, "a");			
		Select fieldsToDisplayDropdown=new Select(fieldsToDisplay);
		fieldsToDisplayDropdown.selectByVisibleText("Last Activity");
		buttonClick(righArrowIcon);
		buttonClick(saveEditView);
		switchToWindow(AccountWindow);			
		String displayedView=viewDropdown.getFirstSelectedOption().getText();
		return displayedView;
	 }
		
	public boolean validateLastActivityColumn() {			
		boolean isDisplayed=lastActivity.isDisplayed();
		return	isDisplayed;
			
	}
	public boolean validateAccounts() {		
			boolean flag=true;
			for(WebElement element:accountNames) {				
				if(!(element.getText().contains("a") || element.getText().contains("A"))) {
					System.out.println(element.getText());
					System.out.println("Account name does not contain a!!");
					flag=false;
				}			
			}
			return flag;			
	}
		
		
	
	public String mergeAccounts() {
		String AccountWindow=getCurrentWindowHandle();
		buttonClick(mergeAccountsLink);
		enterText(searchAccount, "Auto");
		buttonClick(findAccountsButton);
		buttonClick(accountToMerge1);	
		buttonClick(accountToMerge2);		
		String toBeMergedAccntName=tobeMerged.getText();		
		buttonClick(nextButton);
		buttonClick(mergeButton);
		acceptAlertPopup();
		switchToWindow(AccountWindow);	
		return toBeMergedAccntName;
	}	
	public String validateMergedAccnt() {
		
		String mergedAccount=merAccountName.getText();		
		//String mergedAccount=driver.findElement(By.xpath("//a[@accesskey='1']/span")).getText(); //recent items
		return mergedAccount;		
	}
	
	public String createAccountReport() {		
		buttonClick(lastActivityGreaterThan30);		
		buttonClick(dateFieldIcon);
		explicitWait(createdDate, 4);
		buttonClick(createdDate);	
		LocalDate today=LocalDate.now();		
		//dd (Lowercase): Represents the day of the month (01–31)
		//DD(Uppercase): Represents the day of the year (001–366, often called the Julian day).
		DateTimeFormatter formatter=DateTimeFormatter.ofPattern("MM/dd/yyyy");
		String formattedDate=today.format(formatter);			
		startDate.sendKeys(formattedDate);
		startDate.sendKeys(Keys.TAB);		
		endDate.sendKeys(formattedDate);
		endDate.sendKeys(Keys.TAB);
		buttonClick(saveReport);			
		//String ParentWindow=getCurrentWindowHandle();
		Set <String> handles=getAllWindowHandles();
		for(String str:handles) {
			switchToWindow(str);			
		}	
		explicitWait(reportNameField, 2);
		String reportNameExpected="LastActivity"+System.currentTimeMillis();
		enterText(reportNameField, reportNameExpected);
		enterText(reportDevField, reportNameExpected);				
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		//waitTillPageLoads(5);
		buttonClick(saveRunReport);		
		explicitWait(warningButton, 8);
		buttonClick(warningButton);
		switchToDefaultWindow();
		return reportNameExpected;
	}
	public String validateReport() {		
		
		String reportNameActual=accountHeader.getText();
		return reportNameActual;	
	
	}
	
	

	
	
	
	
	



	
	
}

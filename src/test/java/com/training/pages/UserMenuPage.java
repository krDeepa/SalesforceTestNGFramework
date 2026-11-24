package com.training.pages;

import java.io.File;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import com.training.base.BasePage;

public class UserMenuPage extends BasePage{
	
	String fName,lName,fullName;

	public UserMenuPage(WebDriver driver) {
		super(driver);		
	}	
	
	 @FindBy(xpath="//a[text()='My Profile']")
	WebElement myProfile;
	 
	 @FindBy(xpath="//img[@title='Edit Profile']")
	 WebElement editProfile;
	
	@FindBy(xpath="//a[text()='My Settings']")
	WebElement mySettings;
	
	@FindBy(xpath="//a[text()='Developer Console']")
	WebElement console;
	
	@FindBy(xpath="//a[text()='Switch to Lightning Experience']")
	WebElement mode;
	
	@FindBy(xpath="//a[text()='Logout']")
	WebElement logout;	
	
	@FindBy(xpath="//div[@id='userNav-menuItems']/a")
	List<WebElement> userMenuElements;
	
	@FindBy(xpath="//div[@id='contactInfoInner']/iframe[@id='contactInfoContentId']")
	WebElement editProfileFrame;
	
	@FindBy(xpath="//a[contains(text(),'About')]")
	WebElement aboutTab;
	
	@FindBy(id="firstName")
	WebElement firstName;
	
	@FindBy(id="lastName")
	WebElement lastName;
	
	@FindBy(xpath="//input[@value='Save All']")
	WebElement saveAllAbout;
	
	@FindBy(xpath="//div[@class='chatterBreadcrumbs']/span[3]")
	WebElement nameElement;
	
	@FindBy(xpath="//span[text()='Post']")
	WebElement postButton;
	
	@FindBy(xpath="//iframe[@class='cke_wysiwyg_frame cke_reset']")
	WebElement iframePost;
	
	@FindBy(xpath="//body[@role='textbox']")
	WebElement postShareBox;
	
	@FindBy(id="publishersharebutton")
	WebElement shareButton;
	
	@FindBy(xpath="(//div[@class='cxfeeditemtextwrapper']/div[1]/span/p)[1]")
	WebElement postedElement;
	
	@FindBy(xpath="//span[text()='File']")
	WebElement fileIcon;
	
	@FindBy(linkText = "Upload a file from your computer")
	WebElement uploadFileIcon;
	
	@FindBy(xpath="//div[@class='requiredInput']/input[@type='file']")
	WebElement chooseFile;	
	
	@FindBy(id="publishersharebutton")
	WebElement fileShareButton;
	
	@FindBy(xpath="//div[@class='preamblecontainer displayblock']/span[contains(text(),'posted a file.')]")
	WebElement fileUploadActivity;
	
	@FindBy(xpath="//div[@id='photoSection']/span[@id='displayBadge']")
	WebElement profilePhoto;
	
	@FindBy(xpath="//a[text()='Update']")
	WebElement update;
	
	@FindBy(id="uploadPhotoContentId")
	WebElement chooseFileFrame;
	
	@FindBy(xpath="//form[@method='post']/input[@class='fileInput']")
	WebElement choosePhoto;	
	
	@FindBy(xpath="(//div[@class='uploadButtonPanel']/input[@value='Save'])[2]")
	WebElement saveButton;
	
	@FindBy(xpath="(//div[@class='uploadButtonPanel']/input[@value='Save'])[1]")
	WebElement saveAgain;
	
	@FindBy(id="PersonalInfo_font")
	WebElement personalInfo;
	
	@FindBy(id="LoginHistory_font")
	WebElement loginHistory;
	
	@FindBy(xpath="//a[contains(text(),'login history')]")
	WebElement loginHistorydownloadlink;
	
	@FindBy(id="DisplayAndLayout_font")
	WebElement displayAndLayout;
	
	@FindBy(id="CustomizeTabs_font")
	WebElement customizeTabs;
	
	@FindBy(id="p4")
	WebElement customAppDropdown;
	
	@FindBy(id="duel_select_0")
	WebElement availableTabs;

	@FindBy(xpath="//a[@id='duel_select_0_right']/img")
	WebElement rightArrow;
	
	@FindBy(id="duel_select_1")
	WebElement selectTabs;
	
	@FindBy(xpath="//a[@id='duel_select_0_left']/img")
	WebElement leftArrow;	
	
	
	@FindBy(xpath="//select[@id='duel_select_1']/option[text()='Reports']")
	WebElement optionsReport;
	
	@FindBy(xpath="//select[@id='duel_select_0']/option[text()='Chatter']")
	WebElement optionsChatter;
	
	@FindBy(xpath="//td[@id='bottomButtonRow']/input[@name='save']")
	WebElement saveCustomTab;
	
	@FindBy(id="tsidButton")
	WebElement appMenu;
	
	@FindBy(xpath="//a[text()='Salesforce Chatter']")
	WebElement salesforceChatter;
	
	@FindBy(xpath="//a[text()='Reports']")
	WebElement reportsTab;
	
	@FindBy(xpath="//a[text()='Sales']")
	WebElement sales;
	
	@FindBy(xpath="//a[text()='Marketing CRM Classic']")
	WebElement marketing;
	
	@FindBy(xpath="//a[text()='Content']")
	WebElement content;	
	
	@FindBy(id="EmailSetup_font")
	WebElement emailSetup;
	
	@FindBy(id="EmailSettings_font")
	WebElement emailSetting;
	
	@FindBy(id="sender_name")
	WebElement senderName;
	
	@FindBy(id="sender_email")
	WebElement senderEmail;
	
	@FindBy(id="auto_bcc1")
	WebElement autoBcc;
	
	@FindBy(xpath="//td[@id='bottomButtonRow']/input[@name='save']")
	WebElement SaveEmailSetting;
	
	@FindBy(id="CalendarAndReminders_font")
	WebElement calenderAndReminders;
	
	@FindBy(id="Reminders_font")
	WebElement reminders;
	
	@FindBy(id="testbtn")
	WebElement testButton;
	
	@FindBy(id="dismiss_all")
	WebElement dismissAllReminders;
	
	@FindBy(xpath="//td[@id='bottomButtonRow']/input[@name='save']")
	WebElement SaveReminder;
	
	@FindBy(xpath="//span[text()='Progress']")
	WebElement progressTab;
	
	@FindBy(xpath="//h1[text()='Salesforce login']")
	WebElement loginText;
	
	@FindBy(linkText="Home")
	WebElement homeTab;
	
	@FindBy(xpath="//h1[@class='currentStatusUserName']/a")
	WebElement currentUser;
	
	@FindBy(className="allTabsArrow")
	WebElement allTabsIcon;
	
	@FindBy(name="customize")
	WebElement customize;
	
	@FindBy(xpath="//ul[@id='tabBar']/li")
	List<WebElement> tabList;
	
		
	public LinkedList<String> validateUserMenuItems() {
		
		LinkedList<String> userMenuItems=new LinkedList<String>();
		for(WebElement element:userMenuElements) {
			userMenuItems.add(element.getText());
		}
		return userMenuItems;
				
	}

	public void clickOnMyProfile() {
		
		buttonClick(myProfile);	
		
	}
	
	public void clickOnEditProfile() {
		
		explicitWait(editProfile, 2);
		buttonClick(editProfile);	
	}	
	public String editAboutTab(String str) {
		explicitWait(editProfileFrame, 3);
		switchToFrame(editProfileFrame);
		buttonClick(aboutTab);				
		fName=firstName.getAttribute("value");
		enterText(lastName, str);		
		lName=lastName.getAttribute("value");
		buttonClick(saveAllAbout);
		switchToDefaultWindow();		
		return (fName+' '+lName);
	}
	public String getUserProfileName() {
		fullName=nameElement.getText();
		return fullName.trim();
	}

	public String clickOnPostComment()  {

		buttonClick(postButton);		
		//String myProfilePage=driver.getWindowHandle();
		explicitWait(iframePost, 3);
		switchToFrame(iframePost);				
		explicitWait(postShareBox, 4);	
		buttonClick(postShareBox);
		enterText(postShareBox, "Posting text through TestNG automation framework.");	
		switchToDefaultWindow();		
		explicitWait(shareButton, 3);
		buttonClick(shareButton);	
		explicitWait(postedElement, 5);		
		String postedContent=postedElement.getText();
		return postedContent;			
	}

	public Boolean uploadFile() {
		try {
			Thread.sleep(8000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		buttonClick(fileIcon);
		buttonClick(uploadFileIcon);		
		File fileToUpload=new File("src/test/resources/testfile.txt");
		String fileAbsPath=fileToUpload.getAbsolutePath();
		enterText(chooseFile, fileAbsPath);
		buttonClick(fileShareButton);	
		try {
			Thread.sleep(8000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		explicitWait(fileUploadActivity, 10);
		Boolean flag=fileUploadActivity.isDisplayed();
		return flag;					
	}
	
	public void uploadPhoto() {		
		
		try {
			Thread.sleep(8000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		Actions action=new Actions(driver);	
		action.moveToElement(profilePhoto).build().perform();			
		explicitWait(update, 5);			
		action.moveToElement(update).click().build().perform();	
		explicitWaitTillVisible(chooseFileFrame, 5);
		//wait.until(ExpectedConditions.visibilityOf(chooseFileFrame));	
		switchToFrame(chooseFileFrame);				
		File picToUpload=new File("src/test/resources/DKR.png");
		String photoAbsPath=picToUpload.getAbsolutePath();
		enterText(choosePhoto, photoAbsPath);				
		explicitWait(saveButton, 8);	
		buttonClick(saveButton);			
		explicitWait(saveAgain, 6);
		buttonClick(saveAgain);
		switchToDefaultWindow();		
		explicitWait(nameElement, 8);
		
	}

	public void clickOnMySettings() {
		buttonClick(mySettings);		
	}
	public void downloadLoginHistory() {
		explicitWait(personalInfo, 2);
		buttonClick(personalInfo);
		buttonClick(loginHistory);
		buttonClick(loginHistorydownloadlink);
		buttonClick(personalInfo);
	
	}
	public String displayAndLayout() {
		buttonClick(displayAndLayout);
		buttonClick(customizeTabs);		
		Select dropdownOptions=new Select(customAppDropdown);
		dropdownOptions.selectByVisibleText("Salesforce Chatter");
		Select availableTabsOptions=new Select(availableTabs);
		availableTabsOptions.selectByVisibleText("Reports");
		buttonClick(rightArrow);		
		explicitWait(optionsReport, 5);
		String tabName=optionsReport.getAttribute("value");
		buttonClick(saveCustomTab);	
		return tabName;
	}

	public String verifySalesChatter() {
		buttonClick(appMenu);
		buttonClick(salesforceChatter);		
		String reportTabSC=reportsTab.getText();
		return reportTabSC;
	}
	public String verifySales() {
		buttonClick(appMenu);
		buttonClick(sales);		
		String reportTabSales=reportsTab.getText();
		return reportTabSales;	
	}	
	public String verifyMarketing() {
		buttonClick(appMenu);
		buttonClick(marketing);		
		String reportTabMarketing=reportsTab.getText();
		return	reportTabMarketing;	
	}
	public String verifyContent() {
		buttonClick(appMenu);
		buttonClick(content);	
		String reportTabContent=reportsTab.getText();
		return reportTabContent;	
	}

	public void clickOnEmailSettings() {
		buttonClick(emailSetup);
		buttonClick(emailSetting);
		enterText(senderName,"Deepa");
		enterText(senderEmail,"deepa@gmail.com");
		buttonClick(autoBcc);
		buttonClick(SaveEmailSetting);
		acceptAlertPopup();
		buttonClick(emailSetup);				
	}

	public void clickOnCalendersAndReminders() {
		buttonClick(calenderAndReminders);
		buttonClick(reminders);
		buttonClick(testButton);						
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		String parentWindow=getCurrentWindowHandle();
		Set <String> handles=getAllWindowHandles();
		for(String handle:handles) {
			switchToWindow(handle);;
		}	
		buttonClick(dismissAllReminders);		
		switchToWindow(parentWindow);
		buttonClick(SaveReminder);			
	}

	public void clickOnDevelopersConsole() {
		buttonClick(console);		
		String parentWindow=getCurrentWindowHandle();
		Set<String> handles= getAllWindowHandles();
		for(String handle:handles) {
			switchToWindow(handle);;
		}
		explicitWait(progressTab, 10);
		buttonClick(progressTab);		
		closeCurrentWindow();
		switchToWindow(parentWindow);		
	}
	
	public String validateLogout() {
		
		explicitWait(loginText, 5);		
		return loginText.getText();
	}

	public void gotoHomeTab() {
		buttonClick(homeTab);		
	}

	public String usernameLink() {
		
		String username=currentUser.getText();
		return username;
	}
	public void clickUserName() {
		buttonClick(currentUser);		
	}	
	public String validateUrl() {		
		String currentUrl=getUrl();
		return currentUrl;
	}

	public void customizeTabs() {
		buttonClick(allTabsIcon);
		buttonClick(customize);		
	}

	public String removeTab(String tabname) {		
		Select availableTabsOptions=new Select(selectTabs);
		availableTabsOptions.selectByVisibleText(tabname);
		buttonClick(leftArrow);		
		explicitWait(optionsChatter, 5);
		String tabName1=optionsChatter.getAttribute("value");		
		saveCustomTab.click();
		return tabName1;		
	}

	public Boolean validateRemovedTab(String tabname) {
		Boolean flag=true;
		for(WebElement element:tabList) {
			if(element.getText().equals(tabname)) {				
				flag=false;
				break;
			}
		}		
		return flag;
	}
	
	



	
	
	
	


		
		

		

		
	
	
	
}

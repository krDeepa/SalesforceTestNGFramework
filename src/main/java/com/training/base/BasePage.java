package com.training.base;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.training.utilities.Screenshots;

public class BasePage {
	
	protected WebDriver driver;
	protected WebDriverWait wait;
	
	public BasePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[text()='Log In with Username']")
	WebElement logInwithUserName;		
	
	@FindBy(id="username")
	WebElement username;
	
	@FindBy(id="Login")
	WebElement loginButton;
	
	@FindBy(id="password")
	WebElement password;
	
	@FindBy(name="rememberUn")
	WebElement rememberMe;
	
	@FindBy(id="userNavLabel")
	WebElement userMenuName;
	
	@FindBy(xpath="//a[text()='Logout']")
	WebElement logOut;	
	

	public void clickLoginWithUsername() {		
		logInwithUserName.click();
	}
	
	public void enterUsername(String userName) {
		username.clear();
		username.sendKeys(userName);
	}
	
	public void clickLoginButton() {
		loginButton.click();
		
	}
	public void enterPassword(String pwd) {
		password.sendKeys(pwd);
	}
	
	public void checkRememberMe() {
		rememberMe.click();
	}
	public void clickOnUserMenuDropdown() {
		explicitWait(userMenuName,10);
		buttonClick(userMenuName);
		
	}
	 public void clickLogout() {
		 buttonClick(logOut);		 
	 }
	
	 public String validateDisplayedUserName() {
		 explicitWait(userMenuName,10);
		 return userMenuName.getText();		 	 
		 
	 }
	 
	public void enterText(WebElement element, String text) {
		element.clear();
		element.sendKeys(text);
	}
	
	public void buttonClick(WebElement element) {
		element.click();
	}
	
	public void explicitWait(WebElement element, int time) {
		wait=new WebDriverWait(driver,time);
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public void explicitWaitTillVisible(WebElement element, int time) {
		wait=new WebDriverWait(driver,time);
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void implicitWait(int time) {
		driver.manage().timeouts().implicitlyWait(time,TimeUnit.SECONDS);
	}
	
	public void waitTillPageLoads(int time) {
		wait=new WebDriverWait(driver, time);
		//Selenium built-in condition for checking JavaScript return values, which removes the need for casting (JavascriptExecutor)
		wait.until(ExpectedConditions.jsReturnsValue("return document.readyState == 'complete'"));
		
		/*ExpectedCondition<Boolean> pageLoadCondition = webDriver -> ((JavascriptExecutor) webDriver)
														.executeScript("return document.readyState").equals("complete");
        wait.until(pageLoadCondition);*/
		
		
	}
	
	public String getCurrentWindowHandle() {
		String currenthandle=driver.getWindowHandle();
		return currenthandle;
	}
	public Set<String> getAllWindowHandles() {
		Set<String> handles=driver.getWindowHandles();
		return handles;
	}
	
	public void switchToFrame(WebElement iframeName) {
		driver.switchTo().frame(iframeName);
	}
	
	public void switchToWindow(String windowHandle)
	{
		driver.switchTo().window(windowHandle);
	}
	
	public void switchToDefaultWindow()
	{
		driver.switchTo().defaultContent();
	}
	public void acceptAlertPopup(){
		driver.switchTo().alert().accept();
	}
	public void closeCurrentWindow() {
		driver.close();
	}
	public String getUrl() {
		String currentUrl=driver.getCurrentUrl();
		return currentUrl;
	}
	public void scrollToBottom() {
        JavascriptExecutor js = (JavascriptExecutor) driver;        
        // Scrolls to the bottom of the page
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }
	
	
	
			
	
	

}

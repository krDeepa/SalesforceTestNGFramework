package com.training.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.training.base.BasePage;

public class SFDCLoginPage extends BasePage {

	public SFDCLoginPage(WebDriver driver) {
		super(driver);		
	}
	@FindBy(id="error")
	WebElement errorMsg;	
	
	@FindBy(xpath="//span[@id='idcard-identity']")
	WebElement savedUser;
		
	@FindBy(id="RememberDeviceCheckbox")
	WebElement rememberDevice;
	
	@FindBy(id="save")
	WebElement otpSave;
	
	@FindBy(linkText="Forgot Your Password?")
	WebElement forgotPwd;
	
	@FindBy(id="un")
	WebElement userID;
	
	@FindBy(id="continue")
	WebElement conti;
	
	@FindBy(id="header")
	WebElement header;			
	
	@FindBy(xpath="//a[contains(text(),'Return to Login')]")
	WebElement returnToLogin;
	
	@FindBy(id="error")
	WebElement errorMsgForgotPwd;
	
	public String getError() {
		
		return errorMsg.getText();
	}
	public String validateSavedUser(String user) {
		explicitWait(savedUser, 10);
		return savedUser.getText();			
	}
	public void authenticateUser() {
		rememberDevice.click();
		otpSave.click();
	}
	public void clickOnForgotPwdlink() {
		forgotPwd.click();
		
	}
	public void enterUserID(String user) {
		explicitWait(userID, 5);
		userID.sendKeys(user);		
	}
	public void clickContinue() {
		conti.click();		
	}
	public String verifyPwdResetEmailPage() {
		explicitWait(returnToLogin, 5);
		return header.getText();
		
	}
	public void returnToLogin() {
		returnToLogin.click();		
	}		
	public String validateForgotPwdError() {
		explicitWait(errorMsgForgotPwd, 3);
		return errorMsgForgotPwd.getText();			
	}

		
}

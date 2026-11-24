package com.training.base;


import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.training.utilities.PropertiesFile;
import com.training.utilities.Screenshots;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	protected static WebDriver driver;
	protected PropertiesFile propFile=new PropertiesFile();
	protected Screenshots screenshot=new Screenshots() ;
	protected String methodName;	
	BasePage basePage;
	WebDriverWait wait;
	
	public WebDriver launchApplication() {
		if(driver==null) {
			WebDriverManager.chromedriver().setup();
			ChromeOptions options=new ChromeOptions();
			options.addArguments("--user-data-dir=C:\\SeleniumChromeProfile");
			options.addArguments("profile-directory=Profile 1");
			driver=new ChromeDriver(options);
			String applicationurl=propFile.readPropertiesFile("url");
			driver.get(applicationurl);
			driver.manage().window().maximize();
			basePage=new BasePage(driver);		
		}
		return driver;
	}
	
	public void launchApplicationWithoutStoredProfile() {
		WebDriverManager.chromedriver().setup();		
		driver=new ChromeDriver();		
		String applicationurl=propFile.readPropertiesFile("url");
		driver.get(applicationurl);
		driver.manage().window().maximize();
				
	}
	
	public void login()  {		
		//basePage.clickLoginWithUsername();
		String user=propFile.readPropertiesFile("user");
		basePage.enterUsername(user);
		basePage.clickLoginButton();
		String pwd=propFile.readPropertiesFile("password");
		basePage.enterPassword(pwd);
		//basePage.checkRememberMe();
		basePage.clickLoginButton();		
		basePage.waitTillPageLoads(4);
		//return driver;		
	}	
	
	

	/*public void closeApplication(ITestResult result) {
		try{
			//Thread.sleep(2000);
			if (result.getStatus() == ITestResult.FAILURE) {
	            // 1. Capture Base64 screenshot
	       String base64Screenshot = screenshot.getBase64Screenshot(driver);
	            // 2. Log failure and attach screenshot to Extent Report
	       test.log(Status.FAIL, "Test Failed: " + result.getThrowable(),
	                MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
	        } 
			else if (result.getStatus() == ITestResult.SUCCESS) {
	            test.log(Status.PASS, "Test Passed");
	        	}
			//Thread.sleep(5000);
			
		} catch (Exception e) {
			
			System.out.println("Failed to capture screenshot: " + e.getMessage());
	        e.printStackTrace();
		}		
		finally {
			driver.quit();
			driver=null;
		}
	}	*/
	public void closeApplication() {
		try{
			Thread.sleep(2000);			
			
		} catch (Exception e) {			
			
	        e.printStackTrace();
		}		
		finally {
			driver.quit();
			driver=null;
		}
	}

	public WebDriver getDriver() {
		
		return driver;
	}

}

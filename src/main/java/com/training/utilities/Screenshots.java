package com.training.utilities;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshots {
	
	public void captureScreenshots(WebDriver driver,String method) {
		
		TakesScreenshot screenshot=(TakesScreenshot)driver;
		File srcFile=screenshot.getScreenshotAs(OutputType.FILE);
		
		String dateTime=LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
		String screenshotPath="Screenshots\\screenshot_"+dateTime+"_"+method+".jpg";
		File destFile=new File(screenshotPath);
		
		try {
			FileUtils.copyFile(srcFile, destFile);
		} catch (IOException e) {
			
			e.printStackTrace();
		}	
		
	}
	
	 public static String getBase64Screenshot(WebDriver driver) {
		 	String extentScreenshot=((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
	        return extentScreenshot;
	    }

}

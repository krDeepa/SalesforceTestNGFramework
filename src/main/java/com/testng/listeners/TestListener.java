package com.testng.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.training.base.BaseTest;
import org.openqa.selenium.OutputType;
import java.io.IOException;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test Passed");
        attachScreenshot(result, Status.PASS, "Screenshot on Success");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().log(Status.FAIL, "Test Failed: " + result.getThrowable());
        attachScreenshot(result, Status.FAIL, "Screenshot on Failure");
    }
    public void onTestSkipped(ITestResult result) {
        // Handle cases where a test skips before onTestStart runs (e.g., configuration failure)
        if (test.get() == null) {
            ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
            test.set(extentTest);
        }
        test.get().log(Status.SKIP, "Test Skipped: " + result.getThrowable());
        attachScreenshot(result, Status.SKIP, "Screenshot on Skip");
    }

    // Helper method to handle screenshot capture for both pass and fail
    private void attachScreenshot(ITestResult result, Status status, String message) {
        Object currentClass = result.getInstance();
        WebDriver driver = ((BaseTest) currentClass).getDriver();

        if (driver != null) {
            String base64Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
          try { 
        	  if (status == Status.PASS) {
           
					test.get().pass(message, MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
				
        	  } else if (status == Status.SKIP) {
            	
					test.get().pass(message, MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());				
				}            
            
        	  else {
              
					test.get().fail(message, MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
				} 
            }
          	catch (IOException e) {
				
				e.printStackTrace();
			}
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush(); // Writes everything to the HTML file
    }
}
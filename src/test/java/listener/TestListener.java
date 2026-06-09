package listener;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utils.ExtentManager;
import utils.ScreenshotUtil;

public class TestListener implements ITestListener {

	
	ExtentReports extent = ExtentManager.getReport();
	
	ExtentTest test;
	
	public void onTestStart(ITestResult result) {
		
		test = extent.createTest(result.getName());
	}
	
	public void onTestSuccess(ITestResult result) {
		
		test.pass("Test Passed");
	}
	
	public void onTestFailure(ITestResult result) {
		
		String path = ScreenshotUtil.Captures(result.getName());
		System.out.println("Screenshot captured for : " +result.getName());
		System.out.println(path);
		test.fail(result.getThrowable());
		test.addScreenCaptureFromPath(path);
	}
	
	public void onFinish(ITestContext context) {
		
		extent.flush();
	}
}

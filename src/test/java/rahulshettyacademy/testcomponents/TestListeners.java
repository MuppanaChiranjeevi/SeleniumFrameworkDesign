package rahulshettyacademy.testcomponents;

import java.lang.reflect.Field;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import rahulshettyacademy.utilities.ExtentManager;
import rahulshettyacademy.utilities.ScreenshotUtil;

public class TestListeners implements ITestListener {

	ExtentReports extent = ExtentManager.getReportObject();
	
	 // Thread-safe ExtentTest
    ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

	WebDriver driver = null;

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Test Suite Started");
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
		System.out.println("Test Suite Finished");
	}

	@Override
	public void onTestStart(ITestResult result) {

		ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test);   // Assign test to current thread
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		extentTest.get().log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		 extentTest.get().log(Status.FAIL, "Test Failed");
	     extentTest.get().fail(result.getThrowable());

		// Get driver from test class using reflection
		// this works only when you extend BaseTest
//	        try {
//	            driver = (WebDriver) result.getTestClass()
//	                    .getRealClass()
//	                    .getField("driver")
//	                    .get(result.getInstance());
//
//	        } catch (Exception e) {
//	            e.printStackTrace();
//	        }
	     try {

	    	    Field field = result.getTestClass()
	    	            .getRealClass()
	    	            .getSuperclass()
	    	            .getDeclaredField("driver");

	    	    field.setAccessible(true);

	    	    driver = (WebDriver) field.get(result.getInstance());

	    	} catch (Exception e) {
	    	    e.printStackTrace();
	    	}

		String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getMethod().getMethodName());

		extentTest.get().addScreenCaptureFromPath(screenshotPath);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		extentTest.get().log(Status.SKIP, "Test Skipped");
	}
}

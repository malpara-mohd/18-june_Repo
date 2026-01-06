package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import base.BaseClass;
import utilities.ExtentManager;
import utilities.ScreenshotUtils;

public class TestListener extends BaseClass implements ITestListener {
	
	 private static ExtentReports extent = ExtentManager.getExtentReports();
	    private static ThreadLocal<ExtentTest> test = new ThreadLocal<ExtentTest>();
	    
	public void onTestSuccess(ITestResult result) {
		 String path =  ScreenshotUtils.takeScreenshot(driver,
                result.getMethod().getMethodName() + "_PASS");
        test.get().log(Status.PASS, "Test Passed");
        test.get().addScreenCaptureFromPath(path);
    }
	
    public void onTestFailure(ITestResult result) {
    	String path = result.getMethod().getMethodName();
        ScreenshotUtils.takeScreenshot(driver, path);
        test.get().log(Status.FAIL, result.getThrowable());
        test.get().addScreenCaptureFromPath(path);
    }
    public void onFinish(ITestContext context) {
        extent.flush();   // ✅ REPORT GENERATE YAHAN HOTI HAI
    }
}

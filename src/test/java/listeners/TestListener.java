package listeners;

import base.BaseTest;
import com.aventstack.extentreports.*;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentManager;
import utils.ScreenshotUtil;

public class TestListener implements ITestListener {

    ExtentReports extent = ExtentManager.getExtentReports();
    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        Object testClass = result.getInstance();
        BaseTest base = (BaseTest) testClass;

        String testName = result.getName();

        test.log(Status.FAIL, result.getThrowable());

        if (base.driver != null) {

            ScreenshotUtil.takeScreenshot(base.driver, testName);

            String path = "screenshots/" + testName + ".png";

            try {
                test.addScreenCaptureFromPath(path);
            } catch (Exception e) {
                e.printStackTrace();
            }

            System.out.println(" Screenshot saved: " + path);
        }
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        extent.flush();
        System.out.println(" Extent Report Generated Successfully!");
    }
}
package listeners;

import com.aventstack.extentreports.*;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentManager;
import utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;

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

        test.log(Status.FAIL, result.getThrowable());

        String testName = result.getName();

        try {
            Object testInstance = result.getInstance();

            // SAFE WAY: try to get driver using reflection
            WebDriver driver = (WebDriver) testInstance
                    .getClass()
                    .getSuperclass()
                    .getDeclaredField("driver")
                    .get(testInstance);

            if (driver != null) {

                ScreenshotUtil.takeScreenshot(driver, testName);

                String path = "screenshots/" + testName + ".png";

                test.addScreenCaptureFromPath(path);

                System.out.println("📸 Screenshot saved: " + path);
            }

        } catch (Exception e) {
            System.out.println("⚠️ Screenshot failed: " + e.getMessage());
        }
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        extent.flush();
        System.out.println("✅ Extent Report Generated Successfully!");
    }
}
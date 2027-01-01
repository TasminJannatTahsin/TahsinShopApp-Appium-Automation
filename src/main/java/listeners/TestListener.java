package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import Base.base;

public class TestListener implements ITestListener {
    ExtentSparkReporter sparkReporter;
    ExtentReports extent;
    ExtentTest test;

    @Override
    public void onStart(ITestContext context) {
        // Saved in a "Report" folder inside your project
        String reportPath = System.getProperty("user.dir") + "/Report/ExtentReport.html";
       // String reportPath = "C:\My_Projects\Eclipse\Mobile_App_Automation_with_Appium\Report\\ExtentReport.html";
        sparkReporter = new ExtentSparkReporter(reportPath);
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Project", "TahsinShopApp");
        extent.setSystemInfo("Tester", "Tasmin Tahsin");
        extent.setSystemInfo("Platform", "Android");
        extent.setSystemInfo("Device", "Pixel_4 emulator");
        extent.setSystemInfo("Automation", "Appium (UiAutomator2)");
        extent.setSystemInfo("Environment", "QA");
    }

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.fail("Test Failed");
        test.fail(result.getThrowable());
        base base = (base) result.getInstance();
        String screenshotPath = base.captureScreenshot(result.getMethod().getMethodName());
        test.addScreenCaptureFromPath(screenshotPath);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}

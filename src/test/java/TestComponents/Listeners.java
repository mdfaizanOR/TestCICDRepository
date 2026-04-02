package TestComponents;

import ExtentReport.Resources.ExtentReporterNG;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;

import java.io.IOException;

public class Listeners extends BaseTest implements ITestListener {

    ExtentTest test;
    ExtentReports extentReports = ExtentReporterNG.Config();
    ThreadLocal<ExtentTest> extenttest = new ThreadLocal<ExtentTest>();
    @Override
    public void onTestStart(ITestResult result) {

        test = extentReports.createTest(result.getMethod().getMethodName());
        extenttest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        extenttest.get().log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        extenttest.get().fail(result.getThrowable());

        try {
            String filepath = getScreenshot(result.getMethod().getMethodName());
            test.addScreenCaptureFromPath(filepath, result.getMethod().getMethodName());
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(ITestContext context){
        extentReports.flush();
    }

}
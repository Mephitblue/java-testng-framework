package com.saucedemo.qa.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG listener for test lifecycle logging.
 * Extend this class to hook in ExtentReports, screenshots on failure,
 * or any other reporting integration.
 */
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("[START]  " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("[PASS]   " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("[FAIL]   " + result.getMethod().getMethodName());
        System.out.println("         Reason: " + result.getThrowable().getMessage());

        // TODO: Add screenshot capture here
        // TipHint: DriverManager.getDriver() is still available at this point
        // File screenshot = ((TakesScreenshot) DriverManager.getDriver())
        //     .getScreenshotAs(OutputType.FILE);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("[SKIP]   " + result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("\n========== SUITE COMPLETE ==========");
        System.out.println("Passed:  " + context.getPassedTests().size());
        System.out.println("Failed:  " + context.getFailedTests().size());
        System.out.println("Skipped: " + context.getSkippedTests().size());
        System.out.println("=====================================\n");
    }
}

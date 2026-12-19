package utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {

        ExtentManager.createTest(result.getMethod().getMethodName());

        ExtentManager.getTest().info("Test execution started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentManager.getTest().pass("Test passed successfully");

        System.out.println(
                "REPORT: " + result.getMethod().getMethodName() + " PASSED"
        );
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentManager.getTest().fail("Test failed");

        ExtentManager.getTest().fail(result.getThrowable());

        System.out.println(
                "REPORT: " + result.getMethod().getMethodName() + " FAILED"
        );
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentManager.getTest().skip("Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentManager.getInstance().flush();

        System.out.println("HTML REPORT GENERATED SUCCESSFULLY!");

    }
}
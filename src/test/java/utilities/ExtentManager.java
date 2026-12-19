package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static ExtentReports getInstance() {

        if (extent == null) {

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter("reports/ExtentReport.html");

            sparkReporter.config().setDocumentTitle(
                    "Selenium Automation Report"
            );

            sparkReporter.config().setReportName(
                    "SauceDemo Test Execution Results"
            );

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Automation Tool", "Selenium WebDriver");
            extent.setSystemInfo("Programming Language", "Java");
            extent.setSystemInfo("Build Tool", "Maven");
            extent.setSystemInfo("Testing Framework", "TestNG");
        }

        return extent;
    }

    public static void createTest(String testName) {
        test.set(getInstance().createTest(testName));
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    public static void removeTest() {
        test.remove();
    }
}
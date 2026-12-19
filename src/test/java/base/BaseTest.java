package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utilities.ExtentManager;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {

        ChromeOptions options = new ChromeOptions();

        // Run Chrome in headless mode on GitHub Actions
        if ("true".equalsIgnoreCase(System.getenv("CI"))) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        }

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));

        System.out.println("Chrome browser opened successfully!");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        try {

            if (result.getStatus() == ITestResult.FAILURE
                    && driver != null) {

                File screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

                Path screenshotDirectory =
                        Paths.get("screenshots");

                Files.createDirectories(screenshotDirectory);

                String fileName = result.getMethod().getMethodName()
                        + "_" + System.currentTimeMillis() + ".png";

                Path destination =
                        screenshotDirectory.resolve(fileName);

                Files.copy(
                        screenshot.toPath(),
                        destination,
                        StandardCopyOption.REPLACE_EXISTING
                );

                ExtentManager.getTest()
                        .addScreenCaptureFromPath(destination.toString());

                System.out.println(
                        "Screenshot saved: " + destination
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Screenshot capture failed: " + e.getMessage()
            );

        } finally {

            if (driver != null) {
                driver.quit();

                System.out.println(
                        "Chrome browser closed successfully!"
                );
            }
        }
    }
}
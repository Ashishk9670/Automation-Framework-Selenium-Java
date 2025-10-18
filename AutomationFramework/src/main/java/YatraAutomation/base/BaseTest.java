package YatraAutomation.base;

import YatraAutomation.utils.ExtentReportManager;
import YatraAutomation.utils.ScreenshotManager;
import YatraAutomation.utils.DriverManager;
import com.aventstack.extentreports.ExtentTest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected WebDriver driver;
    protected ExtentTest extentTest;

    @BeforeSuite
    public void setUpSuite() {
        logger.info("Setting up test suite");
        ExtentReportManager.initReport();
    }

    @BeforeMethod
    public void setUp() {
        logger.info("Setting up test method");
        driver = DriverManager.getDriver();
        extentTest = ExtentReportManager.createTest(this.getClass().getSimpleName());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        logger.info("Tearing down test method");
        
        // Capture screenshot on failure
        if (result.getStatus() == ITestResult.FAILURE) {
            try {
                String screenshotPath = ScreenshotManager.captureScreenshotOnFailure(driver, result.getName());
                if (screenshotPath != null) {
                    ExtentReportManager.logFail("Test failed. Screenshot captured: " + screenshotPath);
                } else {
                    ExtentReportManager.logFail("Test failed. Screenshot capture failed.");
                }
            } catch (Exception e) {
                logger.error("Error capturing screenshot on failure: " + e.getMessage());
                ExtentReportManager.logFail("Test failed. Screenshot capture error: " + e.getMessage());
            }
        }
        
        try {
            if (driver != null) {
                DriverManager.quitDriver();
            }
        } catch (Exception e) {
            logger.error("Error quitting driver: " + e.getMessage());
        }
        
        ExtentReportManager.flushReport();
    }

    @AfterSuite
    public void tearDownSuite() {
        logger.info("Tearing down test suite");
        ExtentReportManager.flushReport();
    }
}

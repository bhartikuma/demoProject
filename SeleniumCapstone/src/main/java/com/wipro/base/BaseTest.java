package com.wipro.base;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.wipro.constants.Constants;
import com.wipro.utils.ScreenshotUtils;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

import org.apache.logging.log4j.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class BaseTest {

    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;
    private static final Logger logger = LogManager.getLogger(BaseTest.class);

    @BeforeSuite
    public void setupReport() {
        ExtentSparkReporter spark = new ExtentSparkReporter(Constants.REPORTS_PATH);
        spark.config().setReportName("Wipro Capstone - GUI Automation");
        spark.config().setDocumentTitle("Test Execution Report");
        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Tester", "Your Name");
        extent.setSystemInfo("Environment", "Test");
        extent.setSystemInfo("Browser", "Chrome");
        logger.info("ExtentReports initialized");
    }

    @BeforeMethod
    public void setupDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        // ADD THIS LINE — slows down so you can watch:
        options.addArguments("--slow-mo=500");   
        driver = new ChromeDriver(options);
        driver.manage().deleteAllCookies();
        // ADD implicit wait so elements load:
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(Constants.URL);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            String screenshotPath = ScreenshotUtils.captureScreenshot(driver, result.getName());
            test.fail("Test FAILED: " + result.getThrowable());
            test.addScreenCaptureFromPath(screenshotPath);
            logger.error("Test FAILED: " + result.getName());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test PASSED ✅");
            logger.info("Test PASSED: " + result.getName());
        }
        driver.quit();
    }

    @AfterSuite
    public void flushReport() {
        extent.flush();
        logger.info("Report generated at: " + Constants.REPORTS_PATH);
    }
}
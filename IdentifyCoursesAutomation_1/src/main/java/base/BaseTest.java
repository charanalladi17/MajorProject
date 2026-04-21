package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utils.ConfigReader;
import utils.DriverFactory;
import utils.ExtentReportManager;

public class BaseTest {

    protected WebDriver driver;

    protected static ExtentReports extent;
    protected ExtentTest test;

    @BeforeClass
    public void setup() {

        // Initialize Extent Report
        extent = ExtentReportManager.getExtentReport();
        test = extent.createTest(this.getClass().getSimpleName());

        String browser = ConfigReader.getProperty("browser");
        String url = ConfigReader.getProperty("baseUrl");

        driver = DriverFactory.getDriver(browser);
        driver.manage().window().maximize();
        driver.get(url);

        test.info("Browser launched: " + browser);
        test.info("Navigated to URL: " + url);
    }

    @AfterClass
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            test.info("Browser closed");
        }

        extent.flush();
    }
}

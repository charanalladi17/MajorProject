package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static ExtentReports getExtentReport() {

        if (extent == null) {

            ExtentSparkReporter spark =
                    new ExtentSparkReporter("reports/ExtentReport.html");

            spark.config().setDocumentTitle("Automation Test Report");
            spark.config().setReportName("Coursera Automation Suite");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Browser", ConfigReader.getProperty("browser"));
            extent.setSystemInfo("Execution", ConfigReader.getProperty("execution"));
        }

        return extent;
    }
}

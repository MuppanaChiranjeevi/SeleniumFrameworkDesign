package rahulshettyacademy.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getReportObject() {

        if (extent == null) {
        	String path = System.getProperty("user.dir")+"//reports//ExtentReport.html";

            ExtentSparkReporter spark = new ExtentSparkReporter(path);
            spark.config().setReportName("Web Automation Test Report");
            spark.config().setDocumentTitle("Selenium Test Results");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Tester", "Chiranjeevi");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Framework", "Selenium + TestNG");
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));

        }

        return extent;
    }
}
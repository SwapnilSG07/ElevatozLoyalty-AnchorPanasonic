package com.assetz.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentManager {

    private static ExtentReports extent;

    // Get ExtentReports instance
    public static ExtentReports getExtentReports() {
        if (extent == null) {
            // Generate dynamic report name with timestamp
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport_" + timeStamp + ".html";

            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setDocumentTitle("Assetz Automation Report");
            sparkReporter.config().setReportName("Assetz Test Results");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            // Optional: Add system info
            extent.setSystemInfo("Application", "Assetz");
            extent.setSystemInfo("Platform", "Android");
        }
        return extent;
    }
}

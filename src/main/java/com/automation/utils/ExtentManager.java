
package com.automation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getReport() {

        if (extent == null) {

            new File("reports").mkdirs();

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter("reports/TestReports.html");

            reporter.config().setReportName("Selenium_ExtentReport");
            reporter.config().setDocumentTitle("Selenium_ExtentTitle");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }

        return extent;
    }
}

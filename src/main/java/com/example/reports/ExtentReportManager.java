package com.example.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.example.constants.AppConfig;

public class ExtentReportManager {
    private static final ExtentReports extentReports = new ExtentReports();

    public synchronized static ExtentReports getExtentReports() {
        ExtentSparkReporter reporter = new ExtentSparkReporter(AppConfig.EXTENT_REPORT_PATH);
        reporter.config().setReportName("Extent Report | Simple Tester");
        extentReports.attachReporter(reporter);
        extentReports.setSystemInfo("Framework Name", "Playwright Java | Simple Tester");
        extentReports.setSystemInfo("Author", "Simple Tester");

        return extentReports;
    }
}

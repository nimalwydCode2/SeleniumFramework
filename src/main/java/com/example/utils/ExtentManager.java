package com.example.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import java.nio.file.Paths;

public class ExtentManager {
    private static ExtentReports extent;

    public synchronized static ExtentReports getExtentReports() {
        if (extent == null) {
            String reportPath = Paths.get("reports", "extent-report.html").toString();
            ExtentHtmlReporter html = new ExtentHtmlReporter(reportPath);
            html.config().setDocumentTitle("Automation Report");
            html.config().setReportName("Automation Report");
            html.config().setTheme(Theme.STANDARD);
            extent = new ExtentReports();
            extent.attachReporter(html);
        }
        return extent;
    }
}

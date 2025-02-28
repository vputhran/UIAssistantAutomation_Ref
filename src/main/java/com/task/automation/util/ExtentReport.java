package com.task.automation.util;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


//import io.restassured.response.Response;

public class ExtentReport {

    public static ExtentReports extentreport = null;
    public static ExtentTest extentlog;

    public static void initialize(String path) {
        if (extentreport == null) {
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(path);
            extentreport = new ExtentReports();
            extentreport.attachReporter(sparkReporter);

            extentreport.setSystemInfo("Host Name", System.getProperty("user.name"));
            extentreport.setSystemInfo("Environment", "QA");
            //extentReport.loadConfig(new File(System.getProperty("user.dir") + "/resources/extent-config.xml"));
        }
    }
    public static void setInstanceNull() {
        extentreport = null;
    }

    // Log messages in extent report
    public static void logInfo(String message) {
        if (extentlog != null) {
            extentlog.log(Status.INFO, message);
        }
    }

    public static void logError(String message) {
        if (extentlog != null) {
            extentlog.log(Status.FAIL, message);
        }
    }


}

package com.task.automation.util;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

import com.task.automation.core.BaseTestCase;


public class ScreenshotUtility extends BaseTestCase {

    public static void captureScreenshot(WebDriver driver, String screenshotName) throws IOException, InterruptedException {
        Thread.sleep(10000);
        TakesScreenshot ts = (TakesScreenshot) driver;
        //getScreenshotAs to capture and save the ss
        File source = ts.getScreenshotAs(OutputType.FILE);
        System.setProperty("org.uncommons.reportng.escape-output", "true");
        File destinationPath = new File(".//target//surefire-reports//screenshots/" + screenshotName + ".png");
        FileUtils.copyFile(source, destinationPath);
    }
}

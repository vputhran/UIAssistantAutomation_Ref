package com.task.automation.util;

import com.task.automation.core.BaseTestCase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.concurrent.TimeUnit;

import static com.task.automation.core.BaseTestCase.driver;

public class CodingStandardsDemo extends BaseTestCase {

    // Use Explanatory Variables
    // Bad:
    int d; // total execution time in seconds
    // Good:
    int totalExecutionTimeInSeconds;
    int elapsedTimeSinceTestStart;
    int pageLoadTimeInSeconds;

    //Use Pronounceable Names
    //Bad:
    class LgnPg {
        private WebElement usrnmFld;
        private WebElement pswFld;

    }

    //Good:
    class LoginPage {
        private WebElement usernameField;
        private WebElement passwordField;
    }

    //Code Formatting


    public void magicNumbers() {
        //Replace Magic Numbers with Named Constants
        //Bad:
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
        // Good:
        final int IMPLICIT_WAIT_TIME = 30;
        driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT_TIME, TimeUnit.SECONDS);
    }


    //Do One Thing
    //Bad:
    public void testLoginAndNavigate() {
        driver.findElement(By.id("username")).sendKeys("user");
        driver.findElement(By.id("password")).sendKeys("password");
        driver.findElement(By.id("loginButton")).click();
        driver.findElement(By.linkText("Dashboard")).click();
    }

    //Good:
    public void testLoginAndNavigateCS() {
        login("user", "password");
        navigateToDashboard();
    }

    private void login(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("loginButton")).click();
    }

    private void navigateToDashboard() {
        driver.findElement(By.linkText("Dashboard")).click();
    }

    //Bad:
    public void avoidComments() {
        // driver.findElement(By.id("username")).sendKeys("user");
        // driver.findElement(By.id("password")).sendKeys("password");
        driver.findElement(By.id("loginButton"));

        //Good: Remove the commented-out code if it’s no longer necessary.
    }

    //Prefer Fewer Arguments
    //Bad:
    public void setupDriver(WebDriver driver, int waitTime, String url) {
        driver.manage().timeouts().implicitlyWait(waitTime, TimeUnit.SECONDS);
        driver.get(url);
    }
    //Good:

//    public void setupDriver(DriverConfig config) {
//        driver.manage().timeouts().implicitlyWait(config.getWaitTime(), TimeUnit.SECONDS);
//        driver.get(config.getUrl());
//    }


}

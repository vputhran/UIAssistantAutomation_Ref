package com.task.automation.test;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestTry {

    //write a test in selenium java to open a url and validate the title
    public static void main(String[] args) {
        // Initialize the WebDriver instance
        WebDriver driver = new ChromeDriver();

        // Navigate to the specified URL
        driver.get("https://www.example.com");

        // Get the current page title
        String pageTitle = driver.getTitle();

        // Define the expected title
        String expectedTitle = "Example Domain";

        // Validate the title
        if (pageTitle.equals(expectedTitle)) {
            System.out.println("Page title is correct: " + pageTitle);
        } else {
            System.out.println("Page title is incorrect. Expected: " + expectedTitle + ", Actual: " + pageTitle);
        }

        // Close the browser
        driver.quit();
    }


}

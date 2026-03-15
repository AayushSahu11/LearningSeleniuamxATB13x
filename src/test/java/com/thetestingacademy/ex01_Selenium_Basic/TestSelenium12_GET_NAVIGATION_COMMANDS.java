package com.thetestingacademy.ex01_Selenium_Basic;

import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class TestSelenium10_GET_NAVIGATION_COMMANDS {

        @Description("Open the URL")
        @Test
        public void test_selenium01() {

            WebDriver driver = new FirefoxDriver();
            driver.get("https://www.google.com"); // 95%

            // Use Navigation Commands
            // driver.get("url") -> Navigate to a URL

            // navigate.to()
            // Use Navigation methods
            driver.navigate().to("https://www.google.com");
            driver.navigate().back();
            driver.navigate().refresh();
            driver.navigate().forward();


        }




    }


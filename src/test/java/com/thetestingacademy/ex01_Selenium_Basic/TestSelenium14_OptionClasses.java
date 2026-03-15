package com.thetestingacademy.ex01_Selenium_Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TestSelenium10_OptionClasses {
    public static void main(String[] args) {

        // Previously we ussed to do Like this
        //WebDriver driver = new ChromeDriver();

        //  For Option Class we will write like this
        ChromeOptions chromeOptions = new ChromeOptions();
        // we will add argument
        //chromeOptions.addArguments("--headless");

        // Window Size
        chromeOptions.addArguments("--window-size=800,600");
        // than need to pass ochromeOptions name as parameter
        WebDriver driver = new ChromeDriver(chromeOptions);
        driver.get("https://app.vwo.com");
        System.out.println(driver.getTitle());

        // Firefoxoptions, ChromeOptions, SafariOptions

        // EdgeOptions -> It will help you set the browser
        // Option to browsers
        // Window Size
        // Headless mode - there is no UI -> advantage - Fast Execution
        // Full UI mode - default - UI browser
        // incognito mode - switch
        // start Max
        ///  add extensions - browsers
        // 100 + other, https, http
        // localstorage, download



        driver.quit();






    }

}

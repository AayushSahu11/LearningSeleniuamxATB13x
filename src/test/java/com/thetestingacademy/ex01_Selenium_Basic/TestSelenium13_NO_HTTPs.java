package com.thetestingacademy.ex01_Selenium_Basic;

import org.openqa.selenium.firefox.FirefoxDriver;

public class TestSelenium10_NO_HTTPs {
    public static  void main(String[] args){
        FirefoxDriver driver = new FirefoxDriver();
        // Without Https If we put URL it wont Work at all.
        driver.get("bing.com"); // HTTPs is Important
        driver.quit();



    }


}

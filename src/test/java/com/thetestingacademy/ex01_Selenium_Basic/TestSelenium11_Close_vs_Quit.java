package com.thetestingacademy.ex01_Selenium_Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestSelenium10_Close_vs_Quit {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");

        // write code or function
        // wait - it will wait then close or quit 1000 means 1 sec.
        // Its a Java wait - we are telling compailor to wait
        try{
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // Close - will Always Close the Current tab, Not the sesion(not the all tabs)
        // session id !=null
        driver.close();

        // quit - It will close all the tabs,  Also the Session also
        // session id == null
        driver.quit();






    }
}

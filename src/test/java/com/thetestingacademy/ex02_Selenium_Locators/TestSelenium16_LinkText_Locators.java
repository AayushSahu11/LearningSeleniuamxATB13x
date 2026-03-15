package com.thetestingacademy.ex02_Selenium_Locators;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestSelenium16_LinkText_Partial_Text_TagName_Locators {

    // Here we will Use Link Text, Partial Text, Tagname Locators

@Description("Verify vwo")
    @Test
    public void test_login_vwo(){

    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://app.vwo.com/#/login");

    // <a
    // href= "https://vwo.com/free-trial/?utm_medium=website&utm_source=login-page&utm_campaign=mof_eg_loginpage"
    // class= "text-link"
    // data-qa= "ericafeqo">
    // Start a fre trial
    //
    //</a>

    // className We Use Yes -> but look kind of, you can say, Most Unique
    // Link Text - Any link which they have Text - >Full Text Match
    // We can match this.

    // we will Create WebElement
    // for now we commented this
    //WebElement a_Tag_free_trail_full_match= driver.findElement(By.linkText("Start a free trial"));
    //a_Tag_free_trail_full_match.click();

    ////      // If the element locator is invalid - no such element: Unable to locate element: {"method":"link text","selector":"Start a free tria"}

    // Start a free trial
    // Start a free
    // Start a
    // Start , Trail, free, a, Star...





}



}

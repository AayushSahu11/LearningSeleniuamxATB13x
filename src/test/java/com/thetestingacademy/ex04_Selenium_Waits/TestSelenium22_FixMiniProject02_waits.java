package com.thetestingacademy.ex04_Selenium_Waits;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestSelenium21_FixMiniProject02_waits {

    public class TestSelenium15_MiniProject02_Locators_Selenium {

        @Description("TC#1 - Verify That with invalid login, Error Message is Displayed")
        @Owner("Aayush Sahu")
        @Severity(SeverityLevel.BLOCKER)
        @Test
        public void test_vwo_login_invalid_login() {

            // Using Chrome Option to Maximie the window size.
            ChromeOptions chromeoptions = new ChromeOptions();
            chromeoptions.addArguments("--start-maximized");

            ChromeDriver driver = new ChromeDriver();
            driver.get("https://app.vwo.com/#/login");

            // To Maximize the window
            // driver.manage().window().maximize();

            // Step 1 - Find the EMAIL ID and enter the admin@admin.com.
            // Step 2 - Find the Password  and enter the 1234.
            // Step 3 - Find the Submit  and click on the button.
            // Step 4 - Wait some time.
            // Step 5 - Verify the message error message.

            // Step 1 - Find the EMAIL ID and enter the admin@admin.com.

            // Step 1 - Find the EMAIL ID and enter the admin@admin.com.
            // <input open Tag
            // type="email"
            // class="text-input W(100%)"
            // name="username"
            // id="login-username"
            // data-qa="hocewoqisi"
            // data-gtm-form-interact-field-id="0"
            // > close Tag

            // To find Element- Storing Elements Like HTML tags and Tags.
            // Find Element Always Return a Web Element Type
            WebElement email_inputbox = driver.findElement(By.id("login-username"));
            // We need to click on Input Box.
            // We will Use .sendkeys means Enter soemthing into input box.
            // using .sendkeys we will enter the user name
            email_inputbox.sendKeys("admin@admin.com");

            // Step 2 - Find the Password  and enter the 1234.

            // 2. Find the password inputbox and enter the password

            // <input
            // type="password"
            // class="text-input W(100%)"
            // name="password"
            // id="login-password"
            // data-qa="jobodapuxe">

            WebElement password_input_box = driver.findElement(By.name("password"));
            password_input_box.sendKeys("12345");

            // 3. Find the submit button and click on it.
            // <button
            // type="submit"
            // id="js-login-btn"
            // class="btn btn--positive btn--inverted W(80%) H(48px) Fz(16px)"
            // onclick="login.login(event)"
            // data-qa="sibequkica"
            // >

            WebElement button_submit = driver.findElement(By.id("js-login-btn"));
            // we will click the button using .click
            button_submit.click();

            // Step 4 - Wait some time.
            // whenver we will use Thread.sleep we will add try Catch as well
            // We are telling Java Compailor to wait.
            // We will replace this with explicit Wait.
//            try {
//                Thread.sleep(3000);
//            } catch (InterruptedException e) {
//                System.out.println(e.getMessage());
//            }

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            // MAx Time - 3 seconds.
            // Condition ? - Below
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("notification-box-description")));

            // By using explicit wait we will wait for the Notification Box element.
            // Step 5 - Verify the message error message.
            // <div
            // class="notification-box-description"
            // data-qa="rixawilomi">
            // Your email, password, IP address or location did not match</div>

            WebElement error_message = driver.findElement(By.className("notification-box-description"));
            // I can get the Error Message using .getText Function
            System.out.println(error_message.getText());

            // Step 6, we have added the TestNG assertion to verify.
            // To Verify error Message.
            Assert.assertEquals(error_message.getText(), "Your email, password, IP address or location did not match");

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }

            driver.quit();

        }


    }

}

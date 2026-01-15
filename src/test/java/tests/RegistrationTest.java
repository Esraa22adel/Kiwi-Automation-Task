package tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegistrationPage;

import java.time.Duration;

public class RegistrationTest extends BaseTest {

    @Test(description = "Scenario 1: Full Registration Flow with OTP")
    public void testSuccessfulRegistration() {
        driver.get("https://staging-web.mykiwi.vip/en/sign-up");
        RegistrationPage regPage = new RegistrationPage(driver);
//فانكشن بتعمل ارقام عشواءيه
        String phoneNum = "522" + (long)(Math.random() * 1000000);
        String uniqueEmail = "test" + System.currentTimeMillis() + "@gmail.com";

        regPage.fillRegistrationData("Esraa", "Adel", phoneNum, uniqueEmail);
        regPage.enterOTP("9999");

        WebDriverWait waitLong = new WebDriverWait(driver, Duration.ofSeconds(30));

        // انتظار لحد ما الURL يتغير
        waitLong.until(ExpectedConditions.urlContains("verify-sign-up-otp"));

        // الـ Assert الصح:
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("verify-sign-up-otp") ,
                "Registration failed! Current URL is: " + currentUrl);

        System.out.println("Success! Registration completed, current page: " + currentUrl);
    }
}
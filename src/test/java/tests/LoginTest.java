package tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(description = "Scenario 2: Successful Login with OTP")

    public void testSuccessfulLogin() {
        driver.get("https://staging-web.mykiwi.vip/en/sign-in");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("553642558");

        //  ثانية واحدة  عشان الانيميشن بتاع صفحة الـ OTP يخلص
        try { Thread.sleep(2000); } catch (InterruptedException e) {}

        loginPage.enterLoginOTP("9999");

        // Assert النجاح
        wait.until(ExpectedConditions.urlContains("create-shop"));
        Assert.assertTrue(driver.getCurrentUrl().contains("create-shop"));
    }
    @Test(description = "Scenario: Login with Invalid Credentials")
    public void testInvalidLogin() {
        driver.get("https://staging-web.mykiwi.vip/en/sign-in");
        LoginPage loginPage = new LoginPage(driver);

        //  رقم تليفون مستحيل يكون صح (مثلاً 3 أرقام بس)
        loginPage.login("123");

        //  رسالة الخطأ
        String errorText = loginPage.getErrorMessage();
        System.out.println("الرسالة اللي ظهرت: " + errorText);

        Assert.assertNotEquals(errorText, "رسالة الخطأ لم تظهر في الوقت المحدد", "الموقع لم يظهر أي تحذير عند إدخال بيانات غلط!");
    }
}
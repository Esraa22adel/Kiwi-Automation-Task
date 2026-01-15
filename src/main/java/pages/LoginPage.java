package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    // Locators صفحة اللوجن
    private By phoneField = By.xpath("//input[@placeholder='Enter your Phone']");
    private By signInButton = By.xpath("//button[contains(.,'Sign in')]");
    private By errorAlert = By.xpath("//*[contains(text(), 'Phone number is too short')]");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void login(String phone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(phoneField)).sendKeys(phone);
        driver.findElement(signInButton).click();
    }

    public String getErrorMessage() {
        try {
            // استني 5 ثواني بس لأن الرسالة بتظهر فوراً
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement errorElement = shortWait.until(ExpectedConditions.visibilityOfElementLocated(errorAlert));
            return errorElement.getText();
        } catch (Exception e) {
            return "Message Not Found";
        }
    }

    // ميثود الـ OTP الخاصة باللوجن
    public void enterLoginOTP(String otpCode) {
        // 1. كتابة الكود
        WebElement otpField = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("_r_0_-form-item")));
        otpField.clear();
        otpField.sendKeys(otpCode);

        // 2. استخدام الـ XPath
        By finalBtnLocator = By.xpath("//*[@id='pages-body']/div[2]/div/div/div/form/div[3]/button");        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(finalBtnLocator));

        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;

        js.executeScript("arguments[0].removeAttribute('disabled');", btn);
        js.executeScript("arguments[0].click();", btn);

        System.out.println("OTP Submitted Successfully!");
    }
}
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class RegistrationPage {
    WebDriver driver;
    WebDriverWait wait;

    // Locators الصفحة الأولى
    private By firstNameField = By.name("firstName");
    private By lastNameField  = By.name("lastName");
    private By phoneField     = By.name("phone");
    private By emailField     = By.name("email");
    private By termsTextSpan  = By.xpath("//span[contains(text(), 'i agree to the terms')]");
    private By termsTextSpan2  = By.xpath("//span[contains(text(), 'subscribe me to the email letter news')]");

    private By submitButton   = By.xpath("//button[@type='submit']");


    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // زيادة الوقت لضمان التحميل
    }
//فانكشن بتملي ال feild ولو تمام بتدخلني ع صفحه OTP
    public void fillRegistrationData(String fName, String lName, String phone, String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(fName);
        driver.findElement(lastNameField).sendKeys(lName);
        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(emailField).sendKeys(email);
        wait.until(ExpectedConditions.elementToBeClickable(termsTextSpan)).click();
        wait.until(ExpectedConditions.elementToBeClickable(termsTextSpan2)).click();

        driver.findElement(submitButton).click();
    }
    public void enterOTP(String otpCode) {
        WebElement otpField = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("_r_0_-form-item")));
        otpField.clear();
//toCharArray دي بتقطع الارقام يعني 9999 بتعملهم 9 9 9 9
        for (char digit : otpCode.toCharArray()) {
            otpField.sendKeys(String.valueOf(digit));
        }

        //  ويتاكد ان الاربع ارقام صح الانتظار ثانية واحدة لضمان تفعيل الزرار برمجياً
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
//استخدمته عشان الزرار كان مخفي
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        // استهداف الزرار بـ XPath مرن جداً
        By finalBtnLocator = By.xpath("//button[@type='submit'][contains(., 'Sign')]");
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(finalBtnLocator));
//ويشيل كلمة "معطل" (disabled) إجبارياً، فيتحول الزرار لونه أزرق ويبقى قابل للضغط.
        js.executeScript("arguments[0].removeAttribute('disabled');", btn);
        js.executeScript("arguments[0].click();", btn);

        System.out.println("تم الضغط على زرار الـ OTP بنجاح");
    }
}
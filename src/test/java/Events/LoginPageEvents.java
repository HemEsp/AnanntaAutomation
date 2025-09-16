package Events;

import Objects.LoginPage;
import Test.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LoginPageEvents extends LoginPage {

    WebDriverWait wait = new WebDriverWait(BaseTest.getDriver(), Duration.ofSeconds(10));

    public LoginPageEvents(WebDriver driver) {
        super(driver);
    }

    public void clickStartNowBtn() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(StartNow)).click();
        Thread.sleep(2000);
    }

    public void enterCredentials(String email, String password) {
        wait.until(ExpectedConditions.elementToBeClickable(EnterEmail)).click();
        EnterEmail.sendKeys(email);

        wait.until(ExpectedConditions.elementToBeClickable(EnterPassword)).click();
        EnterPassword.sendKeys(password);
    }

    public void clickLoginBtn() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(Submit)).click();
        Thread.sleep(2000); // Consider replacing with a dynamic wait if possible
    }

    public void enterOtpManually(String otpCode) throws InterruptedException {

        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("input.otp-text")));

        List<WebElement> otpInputs = BaseTest.getDriver().findElements(By.cssSelector("input.otp-text"));

        if (otpInputs.size() != otpCode.length()) {
            System.out.println("Warning: Expected " + otpCode.length() + " OTP input fields but found " + otpInputs.size());
        } else {
            for (int i = 0; i < otpCode.length(); i++) {
                otpInputs.get(i).sendKeys(String.valueOf(otpCode.charAt(i)));
            }
        }

        wait.until(ExpectedConditions.elementToBeClickable(Verify)).click();
        Thread.sleep(5000);
        WebDriverWait shortWait = new WebDriverWait(BaseTest.getDriver(), Duration.ofSeconds(5));

        try {
            WebElement toaster = shortWait.until(ExpectedConditions.visibilityOfElementLocated((By) toasterLocator));
            String toasterText = toaster.getText().toLowerCase();

            if (toasterText.contains("invalid 2fa token") || toasterText.contains("invalid otp") || toasterText.contains("otp incorrect")) {
                System.out.println("OTP verification failed: " + toasterText);

            } else {
                System.out.println("OTP verified successfully: " + toasterText);
            }

        } catch (Exception e) {

            System.out.println("Toaster message not found after OTP submission.");
        }

        Thread.sleep(3000);
    }


}

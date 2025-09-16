package Utils;

import Events.HomepageEvents;
import Events.LoginPageEvents;
import org.openqa.selenium.WebDriver;

public class LoginUtils {


    public static void performLogin(WebDriver driver, String email, String password, String otpCode) throws InterruptedException {
        HomepageEvents homepage = new HomepageEvents(driver);
        LoginPageEvents loginPage = new LoginPageEvents(driver);

        homepage.loadHomePage();
        loginPage.clickStartNowBtn();
        loginPage.enterCredentials(email, password);
        loginPage.clickLoginBtn();
        loginPage.enterOtpManually(otpCode);
    }
}

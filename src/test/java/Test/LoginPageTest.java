package Test;

import Events.HomepageEvents;
import Events.LoginPageEvents;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {

    @Test
    public void loginFlow() throws InterruptedException {

        HomepageEvents homepageEvents = new HomepageEvents(BaseTest.getDriver());
        homepageEvents.loadHomePage();


        LoginPageEvents loginPageEvents = new LoginPageEvents(BaseTest.getDriver());
        loginPageEvents.clickStartNowBtn();
        loginPageEvents.enterCredentials("lebeyes377@cavoyar.com","");
        loginPageEvents.clickLoginBtn();
        loginPageEvents.enterOtpManually("523166");

}
}
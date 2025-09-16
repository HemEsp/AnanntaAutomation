package Events;

import Objects.Homepage;
import Test.BaseTest;
import org.openqa.selenium.WebDriver;
import Utils.ConfigReader;

public class HomepageEvents extends Homepage {
    public HomepageEvents(WebDriver driver) {
        super(driver);

    }

    public void loadHomePage() throws InterruptedException {
        BaseTest.getDriver().get(ConfigReader.get("BASEURLDEV"));

        Thread.sleep(3000);

        String currentUrl = BaseTest.getDriver().getCurrentUrl();
        System.out.println("Current URL:"+ currentUrl);
    }
}

package Test;

import Events.HomepageEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest{



    @Test
    public void loadHomePage() throws InterruptedException {
        HomepageEvents homepageEvents = new HomepageEvents(BaseTest.getDriver());
        homepageEvents.loadHomePage();
    }
}

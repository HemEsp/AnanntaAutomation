package Test;

import Events.ValidatorNodesPageEvents;
import Utils.Config;
import Utils.LoginUtils;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ValidatorNodesPageTest extends BaseTest {

    private ValidatorNodesPageEvents validatorEvents;

    String Password = Config.getPassword();
    String Passkey = Config.getPasskey();

    @BeforeMethod
    public void setUp() throws InterruptedException {

        LoginUtils.performLogin(getDriver(), "lebeyes377@cavoyar.com",Password, "163086");


        validatorEvents = new ValidatorNodesPageEvents(getDriver());
    }

    @Test
    public void searchAndDelegate() throws InterruptedException {

        validatorEvents.checkSearch("dahlia");
        validatorEvents.clickStakeBtn();
        validatorEvents.delegateCoins(10, Passkey);
    }
}

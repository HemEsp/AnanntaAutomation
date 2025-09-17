package Test;

import Events.ValidatorNodesPageEvents;
import Utils.Config;
import Utils.LoginUtils;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ValidatorNodesPageTest extends BaseTest {

    private ValidatorNodesPageEvents validatorEvents;

    String Password = Config.getPassword();
    String Passkey = Config.getPasskey();

    @BeforeClass
    public void setUp() throws InterruptedException {
        LoginUtils.performLogin(getDriver(), "lebeyes377@cavoyar.com", Password, "092089");
        validatorEvents = new ValidatorNodesPageEvents(getDriver());
    }
    @Test(priority = 0)
    public void searchNode() throws InterruptedException {
        validatorEvents.SideBarMenuoptiontwo.click();
        validatorEvents.checkSearch("dahlia");
        validatorEvents.clickStakeBtn();
    }
    @Test(priority = 1)
    public void delegateWithInvalidAmount() {
        try {
           // validatorEvents.clickStakeBtn();
            validatorEvents.delegateCoins(50, Passkey);
        } catch (Exception e) {
            System.err.println("Error in delegateWithInvalidAmount test: " + e.getMessage());
            e.printStackTrace();
            // Optionally, fail the test explicitly after logging
            Assert.fail("Exception occurred: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void delegateWithInsufficientBalance() {
        try {
          //  validatorEvents.clickStakeBtn();
            validatorEvents.delegateCoins(1000, Passkey);
        } catch (Exception e) {
            System.err.println("Error in delegateWithInsufficientBalance test: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception occurred: " + e.getMessage());
        }
    }

    @Test(priority = 3)
    public void delegateWithIncorrectPasskey() {
        try {
          //  validatorEvents.clickStakeBtn();
            validatorEvents.delegateCoins(150, "wrongpass");
        } catch (Exception e) {
            System.err.println("Error in delegateWithIncorrectPasskey test: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception occurred: " + e.getMessage());
        }
    }

    @Test(priority = 4)
    public void delegateSuccessfully() {
        try {
          //  validatorEvents.clickStakeBtn();
            validatorEvents.delegateCoins(150, Passkey);
        } catch (Exception e) {
            System.err.println("Error in delegateSuccessfully test: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception occurred: " + e.getMessage());
        }
    }

}

package Test;

import Events.ValidatorNodesPageEvents;
import Utils.LoginUtils;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ValidatorNodesPageTest extends BaseTest {

    private ValidatorNodesPageEvents validatorEvents;

    @BeforeMethod
    public void setUp() throws InterruptedException {

        LoginUtils.performLogin(getDriver(), "lebeyes377@cavoyar.com", "Hemant123#", "163086");


        validatorEvents = new ValidatorNodesPageEvents(getDriver());
    }

    @Test
    public void searchAndDelegate() throws InterruptedException {

        validatorEvents.checkSearch("dahlia");
        validatorEvents.clickStakeBtn();
        validatorEvents.delegateCoins(10, "Hemant123#");
    }

//    @Test
//    public void testDelegationFlow() {
//        ValidatorNodesPageEvents delegationPage = new ValidatorNodesPageEvents(BaseTest.getDriver());
//
//        delegationPage.delegateCoins(50, "123456");           // Invalid amount < 100
////        delegationPage.delegateCoins(1000, "123456");         // Insufficient balance assuming balance < 1000
////        delegationPage.delegateCoins(150, "wrongpass");       // Incorrect passkey
////        delegationPage.delegateCoins(150, "123456");          // Success case
//    }
}

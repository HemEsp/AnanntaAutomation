package Events;

import Objects.ValidatorNodesPage;
import Test.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class ValidatorNodesPageEvents extends ValidatorNodesPage {

    WebDriverWait wait = new WebDriverWait(BaseTest.getDriver(), Duration.ofSeconds(25));

    public ValidatorNodesPageEvents(WebDriver driver) {
        super(driver);
    }

    public void checkSearch(String Nodename) throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(SideBarMenuoptiontwo)).click();
        wait.until(ExpectedConditions.elementToBeClickable(SearchNode)).click();
        SearchNode.sendKeys(Nodename);
        wait.until(ExpectedConditions.elementToBeClickable(SearchResult));

        String Result = VerifySearchResult.getText().toLowerCase();
        if (Result.contains(Nodename.toLowerCase())) {
            System.out.println("Search result is relevant: " + Result);
        } else {
            System.out.println("Search result does not match the term. Found: " + Result);
        }

        Thread.sleep(2000);
    }

    public void clickStakeBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(StakeBtn)).click();
    }

    public double getAvailableBalance() {
        String balanceText = AvailableBalance.getText();
        String numericPart = balanceText.replaceAll("[^\\d.]", "").trim();
        return Double.parseDouble(numericPart);
    }

    public void enterAmount(double amount) {
        EnterMRMINTAmount.clear();
        EnterMRMINTAmount.sendKeys(String.valueOf(amount));
    }

    public void enterPasskey(String passkey) {
        EnterPasskey.clear();
        EnterPasskey.sendKeys(passkey);
    }

    public void clickSubmit() {
        StakeNowBtn.click();
        ConfirmStake.click();
    }


    public void closeAlert() {
        wait.until(ExpectedConditions.elementToBeClickable(OkBtn)).click();
    }


    public String getAlertType() {
        WebElement alertTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("swal2-title")));
        return alertTitle.getText().trim();
    }

    public String getAlertMessage() {
        WebElement alertMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("swal2-html-container")));
        return alertMessage.getText().trim().replaceAll("\\s+", " ");
    }

    public void delegateCoins(double amount, String passkey) throws InterruptedException {
        double availableBalance = getAvailableBalance();

        enterAmount(amount);
        enterPasskey(passkey);
        clickSubmit();

        String alertType = getAlertType();
        String alertMessage = getAlertMessage();

        System.out.println("[" + alertType + "] " + alertMessage);

        String normalizedAlert = alertMessage.trim().replaceAll("\\s+", " ").toLowerCase();

        List<String> expectedMessages = Arrays.asList(
                "please enter a valid staking amount above 100 mrmint",
                "insufficient balance",
                "passkey is incorrect",
                "coins delegated successfully"
        );

        boolean isMatch = expectedMessages.stream()
                .anyMatch(normalizedAlert::contains);

        Assert.assertTrue(isMatch, "Unexpected alert message: " + alertMessage);


        switch (alertType.toLowerCase()) {
            case "success!":
                System.out.println("Success alert displayed correctly.");
                break;
            case "error":
                if (normalizedAlert.contains("valid staking amount")) {
                    System.out.println("Alert for invalid amount displayed correctly.");
                } else if (normalizedAlert.contains("insufficient balance")) {
                    System.out.println("Alert for insufficient balance displayed correctly.");
                } else if (normalizedAlert.contains("passkey is incorrect")) {
                    System.out.println("Alert for incorrect passkey displayed correctly.");
                }
                break;
            default:
                System.out.println("Unknown alert type: " + alertType);
        }

        closeAlert();
        Thread.sleep(3000);
    }


}

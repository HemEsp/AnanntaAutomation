package Objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ValidatorNodesPage {

    public ValidatorNodesPage(WebDriver driver){
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//span[normalize-space()='Validators / Nodes']")
    public WebElement SideBarMenuoptiontwo;

    @FindBy(xpath = "//input[@placeholder='Search']")
    public WebElement SearchNode;

    @FindBy(css = ".details_box .gradiant.fs-6.me-3")
    public WebElement VerifySearchResult;

    @FindBy(css = ".details_box")
    public WebElement SearchResult;

    @FindBy(xpath = "//button[normalize-space()='Stake']")
    public WebElement StakeBtn;

    @FindBy(xpath = "//span[@class='amount-text']")
    public WebElement AvailableBalance;

    @FindBy(xpath = "//input[@id='formGroupEmail']")
    public WebElement EnterMRMINTAmount;

    @FindBy(xpath = "//input[@id='formPassword']")
    public WebElement EnterPasskey;

    @FindBy(xpath = "//button[normalize-space()='Stake Now']")
    public WebElement StakeNowBtn;

    @FindBy(css = "div.swal2-popup.swal2-modal.swal2-icon-error")
    public WebElement AlertPopup;

    @FindBy(xpath = "//button[normalize-space()='OK']")
    public WebElement OkBtn;

    @FindBy(xpath = "//button[normalize-space()='Yes, Stake it!']")
    public WebElement ConfirmStake;

}

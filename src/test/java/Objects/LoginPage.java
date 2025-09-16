package Objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    public LoginPage(WebDriver driver){
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//button[@class='btn_arrow_white w_fit btn btn-primary']")
    public WebElement StartNow;

    @FindBy(xpath = "//input[@placeholder='Enter Email']")
    public WebElement EnterEmail;

    @FindBy(xpath = "//input[@placeholder='Enter Password']")
    public WebElement EnterPassword;

    @FindBy(css = "button[type='submit']")
    public WebElement Submit;

    @FindBy(css = "button[type='button']")
    public WebElement Verify;

    @FindBy(css = "div[role='status'][aria-live='polite']")
    public WebElement toasterLocator;

}

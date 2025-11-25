package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import testBase.basePage;

public class AccountResistationpage extends basePage{
	WebDriver driver;
	public AccountResistationpage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement txtFirstName;
	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement txtLastName;
	@FindBy(xpath = "//input[@id='input-email']")
    WebElement enterMail;
	@FindBy(xpath = "//input[@id='input-password']")
	WebElement txtPassward;
	@FindBy(xpath = "//input[@id='input-newsletter']")
	WebElement newsButton;
	@FindBy(xpath = "//input[@name='agree']")
	WebElement chkPolicy;
	@FindBy(xpath = "//button[normalize-space()='Continue']")
	WebElement continueBtn;
	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement accountCreationMsg;
	
	
	
	public void setFirstName(String firstname) {
		txtFirstName.sendKeys(firstname);
	}
	public void setLastName(String LastName) {
		txtLastName.sendKeys(LastName);
	}
	public void setEmail(String eMail) {
		enterMail.sendKeys(eMail);
	}
	public void setPassword(String pwd) {
		txtPassward.sendKeys(pwd);
	}
	public void ClickonNesbtn() {
		newsButton.click();
	}
	public void clickOncheckplc() {
		chkPolicy.click();
	}
	public void clickOnContineubtn() {
		continueBtn.click();
	}
	public String getConfirmationMSg() {
		try {
			return(accountCreationMsg.getText());
		} catch (Exception e) {
			return(e.getMessage());
		}
	}
	
	
	
}

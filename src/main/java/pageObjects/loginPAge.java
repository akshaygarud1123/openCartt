package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import testBase.basePage;

public class loginPAge extends basePage{
	WebDriver driver;
		public loginPAge(WebDriver driver) {
			super(driver);
		}
		@FindBy(xpath = "//input[@id='input-email']")
		WebElement txtEmail;
		@FindBy(xpath = "//input[@id='input-password']")
		WebElement txtPwd;
		@FindBy(xpath = "//button[normalize-space()='Login']")
		WebElement loginBTn;
		
		
		public void setMail(String mail) {
			txtEmail.sendKeys(mail);
		}
		public void setpaswordd(String pass) {
			txtPwd.sendKeys(pass);
		}
		public void clickOnLoginBtn() {
			loginBTn.click();
		}
	}



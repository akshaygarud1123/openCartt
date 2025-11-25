package pageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import testBase.basePage;

public class MyaccountPAge extends basePage{
	WebDriver driver;
	public MyaccountPAge(WebDriver driver) {
		super(driver);
		
	}
	@FindBy(xpath = "//h2[text()='My Account']") // MyAccount Page heading
	WebElement msgHeading;
	
	@FindBy(xpath = "//div[@class='list-group']//a[text()='Logout']")
	WebElement lnkLogout;

	public boolean isMyAccountPageIsExixt() {  //my account page display status
		try {
			return(msgHeading.isDisplayed());
		} catch (Exception e) {
			return (false);
		}
	}
	public void ClicONLogOut() {
		lnkLogout.click();
		
	}
}

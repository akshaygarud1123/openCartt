package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import testBase.basePage;
//creating construction to initialized the object 
public class homePage extends basePage{
	WebDriver driver;
	public homePage(WebDriver driver) {
		super(driver);
	}
	//locators
@FindBy(xpath = "//span[normalize-space()='My Account']")
WebElement linkMyAcount ;
@FindBy(xpath = "div[class='nav float-end'] li[class='list-inline-item'] li:nth-child(1) a:nth-child(1)")
WebElement  linkregister;
@FindBy(xpath ="//a[normalize-space()='Login']")
WebElement loginBTN;

//action methods
public void clickonMyaccount() {
	linkMyAcount.click();
}
public void clickonResister() {
	linkregister.click();
}
public void clickONlogin() {
	loginBTN.click();
}
}

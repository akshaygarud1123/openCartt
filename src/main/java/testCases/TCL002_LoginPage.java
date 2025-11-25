package testCases;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import pageObjects.MyaccountPAge;
import pageObjects.homePage;
import pageObjects.loginPAge;
import testBase.Basetest;

public class TCL002_LoginPage extends Basetest{
	WebDriver driver;
	@Test(groups= {"sanity","master"})
public void veriyLogin() {
	logger.info("******login starting********");
	try {
	logger.debug("*********application debug log*****");
	
	homePage hp=new homePage(driver);
	hp.clickonMyaccount();
	logger.info("clicked on myaccount link on the home page..");
	hp.clickONlogin();
	logger.info("clicked on login button link on the home page..");

	loginPAge pa=new loginPAge(driver);
	logger.info("Entering valid email and password..");
	pa.setMail(p.getProperty("email"));
	pa.setpaswordd(p.getProperty("password"));
	pa.clickOnLoginBtn();
	
	MyaccountPAge targatePage=new MyaccountPAge(driver);
	boolean mcc=targatePage.isMyAccountPageIsExixt();
	//assertEquals(mcc, true,"login faile");
	assertTrue(mcc);
	}
	catch (Exception e) {
		assertFalse(false);
	}
	logger.info("******login done********");
	

}
}
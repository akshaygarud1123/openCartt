package testCases;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import pageObjects.AccountResistationpage;
import pageObjects.homePage;
import testBase.Basetest;



public class TC001_Account_regitration extends Basetest {
	WebDriver driver;
	@Test(groups= {"master","regression"})
	public void verify_Account_verification() throws InterruptedException {
		Thread.sleep(10);
		try {
		logger.info("********staring of test case**********");
		homePage hp=new homePage(driver);
		logger.info("*********click on account button**********");
		hp.clickonMyaccount();
		logger.info("*********click on Register button**********");
		hp.clickonResister();
		
		AccountResistationpage acc =new AccountResistationpage(driver);
		logger.info("*********Provide customer details**********");
		acc.setFirstName(rendomsring());
		acc.setLastName(rendomsring());
		acc.setEmail(rendomsring()+"@gmail.com");
	String pass	=rendomeALphaNum();
		acc.setPassword(pass);
		acc.clickOncheckplc();
		acc.clickOncheckplc();
		acc.clickOnContineubtn();
		logger.info("*********check account massage despalay **********");
		String msg=acc.getConfirmationMSg();
		assertEquals(msg, "Your Account Has Been Created!");
		if (msg.equals("Your Account Has Been Created!")) {
			assertTrue(true);
		}
		else
			logger.error("***test failed***");
		logger.debug("***debug log***");
		assertTrue(false);
		}
		
		catch (Exception e) {
			assertFalse(false);
			
		}
		logger.info("*********account registation done **********");
	
	}
}
		




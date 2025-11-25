package testCases;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import pageObjects.MyaccountPAge;
import pageObjects.homePage;
import testBase.Basetest;
import utilities.DataProvider1;

public class TC003_DDTestcase extends Basetest{
	
 //@Test(dataProvider = "LoginData", dataProviderClass = DataProvider1.class) 
@Test(dataProvider = "LoginData", dataProviderClass = DataProvider1.class,groups= {"dataDriven"})

public void verif_DDTlogin(String email ,String pwd, String exp) {
	logger.info("****************DDTTestCase starting************");
	try {
	//homepage
	homePage hl=new homePage(driver);
	hl.clickonMyaccount();
	hl.clickONlogin(); 
	 
	//my account page
	MyaccountPAge mccc=new MyaccountPAge(driver);
	boolean targetp=mccc.isMyAccountPageIsExixt();
	
	if (exp.equalsIgnoreCase("valid")) {
		if (targetp==true) {
			assertTrue(true);
			mccc.ClicONLogOut();
		} 
		else {
			assertTrue(false);
		}
		if (exp.equalsIgnoreCase("invalid")) {
			if (targetp==true) {
				mccc.ClicONLogOut();
				assertTrue(false);
			} 
			else {
				assertTrue(true);
			}
		}
	}
	}
		catch (Exception e) {
			assertFalse(false);
		}
		logger.info("****************DDTTestCase ending************");
	
}
	
}


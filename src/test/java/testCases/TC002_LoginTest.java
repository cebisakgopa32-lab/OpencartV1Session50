package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest  extends BaseClass {
	
	
	@Test(groups={"Sanity","Master"})
	public void verify_Login()
	{
		logger.info("****** Starting TC002_LoginTest ******");
		
		try {
		//HomePage
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on My account Link...");
		hp.clickLogin();
		logger.info("Clicked on Login Link...");
		
		//LoginPage
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		
		//MyAccount
		MyAccountPage maccp = new MyAccountPage(driver);
		boolean targetPage  = maccp.isMyAccountPageExists();
		
		//Assert.assertEquals(targetPage, true,"Login failed");
		Assert.assertTrue(targetPage);
		} catch (Exception e)
		{
			Assert.fail();
		}
		logger.info("****** Finished TC002_LoginTest ******");
				
		driver.quit();
	}

		
}

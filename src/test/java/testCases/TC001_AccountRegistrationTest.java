package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	

@Test(groups={"Regression","Master"})
public void verify_account_registration()
{
	logger.info("****** Starting TC001_AccountRegistrationTest ******");
	try
	{
	HomePage hp = new HomePage(driver);
	hp.clickMyAccount();
	logger.info("Clicked on My account Link...");
	hp.clickRegister();
	logger.info("Clicked on Register Link...");
	
	AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
	logger.info("Providing customer details...");
	regpage.enterFName(randomeDataString().toUpperCase());
	regpage.enterLName(randomeDataString().toUpperCase());
	regpage.enterEmail(randomeDataString()+"@gmail.com");
	regpage.setTelephone("011"+randomeDataNumber());
	
	String password=randomeAlphaNumeric();
	regpage.setPassword(password);
	regpage.setConfirmPassword(password);
	
	regpage.setPrivacy();
	regpage.clickContinue();
	
	logger.info("Validating expected message..");
	String confimsg=regpage.getConfirmationMsg();
	Assert.assertEquals(confimsg,"Your Account Has Been Created!");	
	}
	catch(Exception e)
	{
		logger.error("Test failed...");
		logger.debug("Debug logs...");
		Assert.fail();
	}
	//driver.quit();
	logger.info("****** Finished TC001_AccountRegistrationTest ******");
	
}




}

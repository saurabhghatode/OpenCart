package testCases;

import java.util.Random;
import java.util.UUID;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.accountRegistrationPage;
import pageObjects.homePage;

public class TC001_AccountRegistrationTest extends baseClass {
	
	@Test
	public void verify_account_registration()
	{
		homePage hp = new homePage(driver);
		hp.myAccount();
		hp.clickRegister();
		
		accountRegistrationPage regpage = new accountRegistrationPage(driver);
		regpage.EnterFirstName(randomString().toUpperCase());
		regpage.EnterLastName(randomString().toUpperCase());
		regpage.EnterEmail(randomString()+"@gmail.com"); //randomly generated email
		regpage.EnterPhone(randomNumber());
		
		regpage.EnterPassword("saurabh");
		regpage.confirmPassword("saurabh");
		
		regpage.setAgree();
		regpage.setContinue();
		
		String confmsg = regpage.getConfirmation();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
	}
	
	public String randomString() {
	    return UUID.randomUUID().toString().substring(0,5);
	}

	public String randomNumber() {
	    Random random = new Random();
	    long number = 1000000000L + (long)(random.nextDouble() * 9000000000L);
	    return String.valueOf(number);
	}

	
}

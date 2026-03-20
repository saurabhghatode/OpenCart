package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.MyAccountPage;
import pageObjects.homePage;
import pageObjects.loginPage;

public class TC002_LoginTest extends baseClass {

	@Test
	public void Verify_login()
	{
		try
		{
		//Home page
		homePage hp = new homePage(driver);
		hp.myAccount();
		hp.clickLogin();
		
		//Login page
		loginPage lp = new loginPage(driver);
		lp.EnterEmail(p.getProperty("email"));
		lp.EnterPass(p.getProperty("password"));
		lp.clickLogin();
		
		//my account
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetPage = macc.is_Account_page_exist();
		
		Assert.assertEquals(targetPage, true);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
	}
}

package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.MyAccountPage;
import pageObjects.homePage;
import pageObjects.loginPage;
import utilities.DataProviders;

/* Data is valid - login success - test passed - logout
   Data is valid - login failed - test fail
   
   Data is invalid - login success - test fail - logout
   Data is invalid - login failed - test pass 
 */

public class TC003_LoginDDT extends baseClass {

	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class) //getting dataProvider from different class
	public void verify_loginDDT(String email, String pwd, String exp)
	{
		try 
		{
			
		//Home page
			homePage hp = new homePage(driver);
			hp.myAccount();
			hp.clickLogin();
				
		//Login page
			loginPage lp = new loginPage(driver);
			lp.EnterEmail(email);
			lp.EnterPass(pwd);
			lp.clickLogin();
				
		//my account
			MyAccountPage macc = new MyAccountPage(driver);
			boolean targetPage = macc.is_Account_page_exist();
			
			/* Data is valid - login success - test passed - logout
			    			   login failed - test fail
			   
			   Data is invalid - login success - test fail - logout
			   					 login failed - test pass 
			 */
			
			if(exp.equalsIgnoreCase("Valid"))
			{
				if(targetPage==true)
				{
					macc.clickLogout();
					Assert.assertTrue(true);
				}
				else
				{
					Assert.assertTrue(false);
				}
			}
			
			if(exp.equalsIgnoreCase("Invalid"))
			{
				if(targetPage==true)
				{
					macc.clickLogout();
					Assert.assertTrue(false);
				}
				else
				{
					Assert.assertTrue(true);
				}
			}
		}
			catch(Exception e)
			{
				Assert.fail();
			}
		}			
}

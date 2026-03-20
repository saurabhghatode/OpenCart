package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class homePage extends basePage{

	WebDriver driver;
	
	public homePage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//span[normalize-space()='My Account']") WebElement InkMyAccount;
	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Register']") WebElement InkRegister;
	@FindBy(xpath="//a[normalize-space()='Login']") WebElement InkLogin;
	
	public void myAccount()
	{
		InkMyAccount.click();
	}
	
	public void clickRegister()
	{
		InkRegister.click();
	}
	
	public void clickLogin()
	{
		InkLogin.click();
	}
	
}

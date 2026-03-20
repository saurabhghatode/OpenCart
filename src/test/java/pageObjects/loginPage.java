package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class loginPage extends basePage {

	public loginPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-email']") WebElement txt_Email;
	@FindBy(xpath="//input[@id='input-password']") WebElement txt_pass;
	@FindBy(xpath="//input[@value='Login']") WebElement btn_Login;
	
	public void EnterEmail(String email)
	{
		txt_Email.sendKeys(email);
	}
	
	public void EnterPass(String pass)
	{
		txt_pass.sendKeys(pass);
	}
	
	public void clickLogin()
	{
		btn_Login.click();
	}
}

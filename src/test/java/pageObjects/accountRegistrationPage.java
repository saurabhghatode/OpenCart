package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class accountRegistrationPage extends basePage{

	WebDriver driver;
	
	public accountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	

@FindBy(xpath="//input[@id='input-firstname']") WebElement txt_firstName;
@FindBy(xpath="//input[@id='input-lastname']") WebElement txt_lastName;
@FindBy(xpath="//input[@id='input-email']") WebElement txt_getEmail;
@FindBy(xpath="//input[@id='input-telephone']") WebElement txt_telePhone;
@FindBy(xpath="//input[@id='input-password']") WebElement txt_passWord;
@FindBy(xpath="//input[@id='input-confirm']") WebElement txt_confirmPass;
@FindBy(xpath="//input[@name='agree']") WebElement btn_agree;
@FindBy(xpath="//input[@value='Continue']") WebElement btn_clickContinue;
@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") WebElement msgConfirmation;

public void EnterFirstName(String fName)
{
	txt_firstName.sendKeys(fName);
}

public void EnterLastName(String lName)
{
	txt_lastName.sendKeys(lName);
}

public void EnterEmail(String email)
{
	txt_getEmail.sendKeys(email);
}

public void EnterPhone(String phoneNo)
{
	txt_telePhone.sendKeys(phoneNo);
}

public void EnterPassword(String pass)
{
	txt_passWord.sendKeys(pass);
}

public void confirmPassword(String pass)
{
	txt_confirmPass.sendKeys(pass);
}

public void setAgree()
{
	btn_agree.click();
}

public void setContinue()
{
	btn_clickContinue.click();
}

public String getConfirmation()
{
	try {
		return(msgConfirmation.getText());
	} catch (Exception e) {
		return (e.getMessage());
	}
}
}

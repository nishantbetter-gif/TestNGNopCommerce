package demo.nopcommerce.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//input[@class='email']")
	WebElement emailInput;
	
	public void setemail(String email)
	{
		emailInput.sendKeys(email);
	}
	
	@FindBy(xpath="//input[@type='password']")
	WebElement passwordInput;
	
	public void setpassword(String password)
	{
		passwordInput.sendKeys(password);
	}
	
	//button[@type='submit'][text()='Log in']
	
	@FindBy(xpath="//button[@type='submit'][text()='Log in']")
	WebElement ClickBtn;
	
	public void ClickAction()
	{
		ClickBtn.click();
	}
	

}

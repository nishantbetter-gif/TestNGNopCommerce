package demo.nopcommerce.testcase;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import demo.nopcommerce.base.baseclass;
import demo.nopcommerce.utils.Utilities;

public class register extends baseclass{


	@Test(priority=1)
	public void VerifyRegisterationWithMandatoryField()
	{

		driver.findElement(By.xpath("//a[text()='Register']")).click();
		driver.findElement(By.xpath("//input[@id='gender-male']")).click();
		driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys(Utilities.randomString(7));
		driver.findElement(By.xpath("//input[@id='LastName']")).sendKeys(Utilities.randomString(3));
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(Utilities.randomAlphaNumeric()+"@gmail.com");
		driver.findElement(By.xpath("//input[@id='Company']")).sendKeys(Utilities.CompanyName());
		String password=Utilities.randomAlphaNumeric();
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@id='ConfirmPassword']")).sendKeys(password);
		driver.findElement(By.xpath("//button[@id='register-button']")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//div[@class='result']")).getText(),"Your registration completed");
		
	}
	
	
	@Test(priority=2)
	public void VerifyRegisterationWithNoNewsLetterOption()
	{

		driver.findElement(By.xpath("//a[text()='Register']")).click();
		driver.findElement(By.xpath("//input[@id='gender-male']")).click();
		driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys(Utilities.randomString(7));
		driver.findElement(By.xpath("//input[@id='LastName']")).sendKeys(Utilities.randomString(3));
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys(Utilities.randomAlphaNumeric()+"@gmail.com");
		driver.findElement(By.xpath("//input[@id='Company']")).sendKeys(Utilities.CompanyName());
		driver.findElement(By.xpath("//input[@id='NewsLetterSubscriptions_0__IsActive']")).click();
		String password=Utilities.randomAlphaNumeric();
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@id='ConfirmPassword']")).sendKeys(password);
		driver.findElement(By.xpath("//button[@id='register-button']")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//div[@class='result']")).getText(),"Your registration completed");
		
	}
	
	@Test(priority=3
			)
	public void VerifyRegisterationWithExistingEmail()
	{

		driver.findElement(By.xpath("//a[text()='Register']")).click();
		driver.findElement(By.xpath("//input[@id='gender-male']")).click();
		driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys(Utilities.randomString(7));
		driver.findElement(By.xpath("//input[@id='LastName']")).sendKeys(Utilities.randomString(3));
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("test@gmail.com");
		driver.findElement(By.xpath("//input[@id='Company']")).sendKeys(Utilities.CompanyName());
		driver.findElement(By.xpath("//input[@id='NewsLetterSubscriptions_0__IsActive']")).click();
		String password=Utilities.randomAlphaNumeric();
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@id='ConfirmPassword']")).sendKeys(password);
		driver.findElement(By.xpath("//button[@id='register-button']")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//li[text()='The specified email already exists']")).getText(),"The specified email already exists");
		
	}
	
	@Test(priority=4)
	public void VerifyRegisterationWithoutProvidingDetails()
	{

		driver.findElement(By.xpath("//a[text()='Register']")).click();
		driver.findElement(By.xpath("//input[@id='gender-male']")).click();
		driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys("");
		driver.findElement(By.xpath("//input[@id='LastName']")).sendKeys("");
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("");
		driver.findElement(By.xpath("//input[@id='Company']")).sendKeys("");
		driver.findElement(By.xpath("//input[@id='NewsLetterSubscriptions_0__IsActive']")).click();
		String password=Utilities.randomAlphaNumeric();
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("");
		driver.findElement(By.xpath("//input[@id='ConfirmPassword']")).sendKeys("");
		driver.findElement(By.xpath("//button[@id='register-button']")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//span[@id='FirstName-error']")).getText(), "First name is required.");	
		Assert.assertEquals(driver.findElement(By.xpath("//span[@id='LastName-error']")).getText(), "Last name is required.");	
		Assert.assertEquals(driver.findElement(By.xpath("//span[@id='Email-error']")).getText(), "Email is required.");	
		Assert.assertEquals(driver.findElement(By.xpath("//span[@id='ConfirmPassword-error']")).getText(), "Password is required.");	
	}
	
}

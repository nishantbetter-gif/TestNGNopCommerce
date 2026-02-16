package demo.nopcommerce.testcase;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import demo.nopcommerce.base.baseclass;
import demo.nopcommerce.utils.Utilities;

public class login extends baseclass {

	
	@Test(priority=1)
	public void verifyLoginWithValidCredentials()
	{
	
	
		driver.findElement(By.xpath("//a[@class='ico-login']")).click();
		driver.findElement(By.xpath("//input[@class='email']")).sendKeys("test@gmail.com");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Test@12345");
		driver.findElement(By.xpath("//button[@type='submit'][text()='Log in']")).click();
		Assert.assertTrue(driver.findElement(By.xpath("//a[@href='/logout']")).isDisplayed());
	}
	
	@Test(priority=2)
	public void verifyWithInvalidCredentials()
	{
		
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
			driver.findElement(By.xpath("//a[@class='ico-login']")).click();
			driver.findElement(By.xpath("//input[@class='email']")).sendKeys(Utilities.randomAlphaNumeric()+"@gmail.com");
			driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Nishant@2207");
			driver.findElement(By.xpath("//button[@type='submit'][text()='Log in']")).click();
			Assert.assertFalse(driver.findElement(By.xpath("//a[@href='/logout']")).isDisplayed());
	}
	
	
	@Test(priority=3)
	public void verifyWithValidEmailAndInvalidPassword()
	{
		
		
			driver.findElement(By.xpath("//a[@class='ico-login']")).click();
			driver.findElement(By.xpath("//input[@class='email']")).sendKeys("test@gmail.com");
			driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Nishant@2901");
			driver.findElement(By.xpath("//button[@type='submit'][text()='Log in']")).click();
			Assert.assertFalse(driver.findElement(By.xpath("//a[@href='/logout']")).isDisplayed());
	}
	
	@Test(priority=4)
	public void verifyWithInValidEmailAndvalidPassword()
	{
		
		
			driver.findElement(By.xpath("//a[@class='ico-login']")).click();
			driver.findElement(By.xpath("//input[@class='email']")).sendKeys("Test234@gmail.com");
			driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Nishant@2207");
			driver.findElement(By.xpath("//button[@type='submit'][text()='Log in']")).click();
			Assert.assertFalse(driver.findElement(By.xpath("//a[@href='/logout']")).isDisplayed());
	}
	
	@Test(priority=5)
	public void verifyWithoutCredentials()
	{
		
			driver.findElement(By.xpath("//a[@class='ico-login']")).click();
			driver.findElement(By.xpath("//button[@type='submit'][text()='Log in']")).click();
			Assert.assertFalse(driver.findElement(By.xpath("//a[@href='/logout']")).isDisplayed());
	}
	
	
}

package demo.nopcommerce.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import demo.nopcommerce.base.baseclass;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//a[@class='ico-login']")
	WebElement LoginBtn;
	
	public void LoginClick(){
		LoginBtn.click();	
		}

	@FindBy(xpath="//input[@placeholder='Search store']")
	WebElement SearchBox;
	
	public void SearchInput(String Product){
		SearchBox.sendKeys(Product);
	}
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement SearchBtn;
	
	public void SearchClick(){
		SearchBtn.click();
	}

}

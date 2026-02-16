package demo.nopcommerce.testcase;

import org.testng.annotations.Test;

import demo.nopcommerce.base.baseclass;
import demo.nopcommerce.pageobjects.HomePage;
import demo.nopcommerce.pageobjects.LoginPage;

public class search extends baseclass {
	public HomePage hp;
	public LoginPage lp;
	@Test(priority=1)
	public void searchProductUsingFullName(){
		
		hp=new HomePage(driver);	
		hp.LoginClick();
		
		 lp=new LoginPage(driver);
		lp.setemail("test@gmail.com");
		lp.setpassword("Test@12345");
		lp.ClickAction();
		
		hp.SearchInput("Iphone");
		hp.SearchClick();
	}
	

	
	
	//@Test(priority=2)
	public void searchProductUsingPartialName(){
		
	}
	
	
	
	
	//@Test(priority=3)
	public void archProductUsingLowercaseuppercase(){
		
	}
	
	
	
	
	//@Test(priority=4)
	public void searchWithInvalidKeyword() {
		
	}
	
	
	
	//@Test(priority=5)
	public void searchWithEmptyKeyword() {
		
	}
}

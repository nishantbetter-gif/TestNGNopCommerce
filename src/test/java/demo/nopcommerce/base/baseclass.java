package demo.nopcommerce.base;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class baseclass {
	
public static ChromeDriver driver;
public static WebDriverWait mywait;
public static JavascriptExecutor js;
public static TakesScreenshot ts;
	
	@BeforeMethod
	public void Setup(){
		 driver = new ChromeDriver();
			driver.get("http://localhost:5001/");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
			mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
			js=(JavascriptExecutor)driver;
			ts=(TakesScreenshot)driver;
	}
	
	@AfterMethod
	public void TearDown() {
//		driver.quit();
	}
	
	
		


}

package base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import demoShopqautil.ReadProperty;

public class BaseTest {
	public static WebDriver driver;
	
	@BeforeMethod
	public void setup() throws IOException
	
	{
		
		driver = new ChromeDriver();
		driver.get(ReadProperty.getproperty("url"));
		driver.manage().window().maximize();
		
	}
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
	

}

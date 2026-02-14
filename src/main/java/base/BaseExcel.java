package base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import demoShopqautil.ReadProperty;
import driver.DriverFactory;

public class BaseExcel {

	public static WebDriver driver;
	@Parameters("browser")
	@BeforeMethod
	public void setup(@Optional String browser) throws IOException
	
	{
		if(browser== null)
		{
			browser=ReadProperty.getproperty("browser");
		}
		
		driver = DriverFactory.getDriver();
		DriverFactory.getDriver()
		.manage().window().maximize();
	 // DriverFactory.getDriver().get(ReadProperty1.getproperty("url"));
	  DriverFactory.getDriver().get(ReadProperty.getproperty("url"));
		
	}
	@AfterMethod
	public void tearDown()
	{
		DriverFactory.quitBrowser();
	}
}




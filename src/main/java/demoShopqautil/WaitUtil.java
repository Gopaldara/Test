package demoShopqautil;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseTest;
import constants.ApplicationConstan;


public  class WaitUtil extends BaseTest implements ApplicationConstan { 
	//private static WebDriver driver;
	//private static final int Timeout=10;
	public static WebElement checkElementisVisible(By locater)
	{
		return new WebDriverWait(driver, Duration.ofSeconds(Timeout))
				.until(ExpectedConditions.visibilityOfElementLocated(locater));
	}
	

}

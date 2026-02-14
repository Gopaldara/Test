package demoShop.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


import demoShopqautil.WaitUtil1;

public class HomePage {
	private WebDriver driver;
	
	private By register = By.xpath("//a[@class='ico-register']"); 
	
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
	}
	public void clickRegisterButton()
	{
		WaitUtil1.checkElementisVisible(register).click();
	
	
	

}
}

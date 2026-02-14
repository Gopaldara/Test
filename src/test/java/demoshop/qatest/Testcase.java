package demoshop.qatest;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import demoShop.qa.pages.HomePage;
import demoShop.qa.pages.RegisterPage;

public class Testcase extends BaseTest {
	@Test
	public void registerUser()
	{
	HomePage homepage = new HomePage(driver);
	homepage.clickRegisterButton();
	RegisterPage registerpage= new RegisterPage(driver);
	registerpage.register("M", "admin", "Test", "Gopal000101@gmail.com", "admin@123", "admin@123");
	//String ER = "Your registration completed";
//	String AR= registerpage.checkSuccsestext();
	//Assert.assertEquals(AR, ER);
	System.out.println("registration completed");
	
	

}
}
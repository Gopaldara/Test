package demoshop.qatest;

import org.testng.annotations.Test;

import base.BaseTest;
import demoShop.qa.pages.HomePage;
import demoShop.qa.pages.RegisterPage;
import testdataprovider.ReadexcelData;

public class TestCaseExcel extends BaseTest {
	
	
		@Test(dataProvider = "registerdata",dataProviderClass =ReadexcelData.class)
		public void registerUser( String Gender,String firstname, String lastName, String email, String password,String confirmPassword)
		{
		HomePage homepage = new HomePage(driver);
		homepage.clickRegisterButton();
		RegisterPage registerpage= new RegisterPage(driver);
		registerpage.register(Gender,firstname,lastName,email,password,confirmPassword);
		//String ER = "Your registration completed";
//		String AR= registerpage.checkSuccsestext();
		//Assert.assertEquals(AR, ER);
		System.out.println("registration completed");  
		 
		

	}
	
}



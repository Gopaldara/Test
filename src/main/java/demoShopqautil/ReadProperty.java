package demoShopqautil;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import constants.ApplicationConstan;

public class ReadProperty implements  ApplicationConstan 
{
	

	public static String getproperty (String key) throws IOException
	{
		FileInputStream fis = new FileInputStream(propertypath);
		Properties p = new Properties();
		p.load(fis);
		String value= p.getProperty(key);
		return value;
		
	}

}

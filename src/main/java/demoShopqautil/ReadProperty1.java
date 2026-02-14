package demoShopqautil;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import constants.ApplicationConstant1;

public class ReadProperty1 implements ApplicationConstant1 {
	
		

		public static String getproperty (String key) throws IOException
		{
			FileInputStream fis = new FileInputStream(propertypath);
			Properties p = new Properties();
			p.load(fis);
			String value= p.getProperty(key);
			return value;
			
		}

	}



package com.genericUtilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class PropertiesFileUtility {
	
	public String toReadDataFromPropertiesFile(String key) throws Throwable
	{
		FileInputStream fis=new FileInputStream("./src/main/resources/CommonDataNinzaCRM.properties");
		Properties pobj=new Properties();
		pobj.load(fis);
		String value = pobj.getProperty(key);
		return value;
	}

}

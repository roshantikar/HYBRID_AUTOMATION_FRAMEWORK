package com.utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {
	
	public static String readconfig (String key) throws Exception
	{
//		String path = System.getProperty("user.dir")+"\\src\\main\\resources\\Config.properties";
		FileInputStream file = new FileInputStream ("C:\\Users\\rosha\\Desktop\\ST AUTOMATION\\Hybrid_Framework\\src\\main\\resources\\Config.properties");
		Properties pro= new Properties();
		pro.load(file);
		return pro.getProperty(key);
	}

}

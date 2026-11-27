package com.projectECOM.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class propertyFileReaders {
	
	private static Properties properties;
	
	static {
		try {
			
			String filePath = System.getProperty("user.dir")+"/config.properties";
			FileInputStream FIS = new FileInputStream(filePath);
			
			properties = new Properties();
		    properties.load(FIS);
		    FIS.close();
		}catch (IOException e) {
			// TODO: handle exception
		}
	}
	
	public static String getPropertyData(String key) {
		return properties.getProperty(key);
	}

}

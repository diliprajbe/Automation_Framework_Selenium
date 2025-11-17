package com.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	  private static Properties properties;

	    public static void loadConfig() throws IOException {
	        properties = new Properties();
	        FileInputStream file = new FileInputStream("src/test/resources/config.properties");
	        properties.load(file);
	    }

	    public static String getProperty(String key) {
	        return properties.getProperty(key);
	    }

}

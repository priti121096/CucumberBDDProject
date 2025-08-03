package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class ConfigReader {
	
	public static Properties initializeProperties() {
		
		Properties prop = new Properties();
		File propFile = new File("C:\\Automation\\CucumberFramework\\AmazonProj\\src\\test\\resources\\config\\config.properties");
		try {
			FileInputStream fis = new FileInputStream(propFile);
			prop.load(fis);
		} catch (Throwable e) {
			e.printStackTrace();
		}
		
		return prop;
		
		
	
	
	}

}

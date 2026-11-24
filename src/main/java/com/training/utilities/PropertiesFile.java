package com.training.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import net.bytebuddy.asm.Advice.Return;

public class PropertiesFile {
	
	FileInputStream fileInput;
	
	public String readPropertiesFile(String Key) {
		
		String srcFile="Properties\\application.properties";		
		try {
			fileInput=new FileInputStream(srcFile);
			
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		}
		Properties prop=new Properties();
		try {
			prop.load(fileInput);
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		String value=prop.getProperty(Key).toString();
		return value;
		
	}

}

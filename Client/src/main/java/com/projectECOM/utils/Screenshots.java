package com.projectECOM.utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Screenshots {
	
	public static String screenshotOfWholePage(WebDriver driver, String testName) {
		
		String timeStamp = new SimpleDateFormat("ddMMyy-HHmmss").format(new Date());
		String destinationPath = System.getProperty("user.dir")+"/src/main/resources/Page/"+testName+"/"+timeStamp+testName+".png";
		
		TakesScreenshot ts= (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		File destination = new File(destinationPath);
		try {
			FileUtils.copyFile(src, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return destinationPath;
	}

	public static String screenshotOfElement(WebDriver driver,WebElement element,String testName, String elementName) {
		
		String timeStamp = new SimpleDateFormat("ddMMyy-HHmmss").format(new Date());
		String destinationPath = System.getProperty("user.dir")+"/src/main/resources/Element/"+testName+"/"+timeStamp+elementName+".png";
				
		File src = element.getScreenshotAs(OutputType.FILE);
		File destination = new File(destinationPath);
		try {
			FileUtils.copyFile(src, destination);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return destinationPath;
	}
}

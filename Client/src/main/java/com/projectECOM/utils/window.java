package com.projectECOM.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class window {
	
	public static void scrollBy(WebDriver driver, WebElement element) {
		 JavascriptExecutor JSE = (JavascriptExecutor)driver;
		 JSE.executeScript("arguments[0].scrollIntoView();",element);
	}
	
	public static void selectByVisibleText(WebElement element, String text) {
		Select s = new Select(element);
		s.selectByVisibleText(text);
	}
	
	public static void selectByContainsVisibleText(WebElement element, String text) {
		Select s = new Select(element);
		s.selectByContainsVisibleText(text);
	}
	
	public static void selectByValue(WebElement element, String text) {
		Select s = new Select(element);
		s.selectByValue(text);
	}
	
	public static void selectByIndex(WebElement element, int index) {
		Select s = new Select(element);
		s.selectByIndex(index);
	}

}

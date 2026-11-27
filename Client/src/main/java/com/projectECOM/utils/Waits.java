package com.projectECOM.utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Waits {
	
	public static void waitForElementClick(WebDriver driver, By element, int timeInSeconds) {
		WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
		explicitWait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public static void waitForElementVisible(WebDriver driver, By element, int timeInSeconds) {
		WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
		explicitWait.until(ExpectedConditions.visibilityOfElementLocated(element));
	}
	
	public static void waitForElementInvisible(WebDriver driver, By element, int timeInSeconds) {
		WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
		explicitWait.until(ExpectedConditions.invisibilityOfElementLocated(element));
	}
	
	public static void sleep(int timeInSeconds) {
		try {
			Thread.sleep(Duration.ofSeconds(timeInSeconds));
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

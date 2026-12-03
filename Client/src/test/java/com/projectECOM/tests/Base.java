package com.projectECOM.tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.projectECOM.pom.CartPage;
import com.projectECOM.pom.InventoryPage;
import com.projectECOM.pom.LoginPage;
import com.projectECOM.utils.Waits;
import com.projectECOM.utils.propertyFileReaders;

public class Base {
	
	
	WebDriver driver;
	InventoryPage IP;
	LoginPage LP;
	CartPage CP;
	ThreadLocal<WebDriver> threadDriver = new ThreadLocal<WebDriver>();
	
	public WebDriver getDriver() {
		return threadDriver.get();
	}
	
	
	@BeforeMethod
	public void beforeMethod() {
		
		String browserName = propertyFileReaders.getPropertyData("browser").toLowerCase();
		String baseURL = propertyFileReaders.getPropertyData("url");
		
		switch (browserName) {
			case "chrome":
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--start-maximized");
				driver = new ChromeDriver(options);
				break;
				
			case "edge":
				driver = new EdgeDriver();
				driver.manage().window().maximize();
				break;
			
		}
		
		threadDriver.set(driver);
		
		LP = new LoginPage(getDriver());
		IP = new InventoryPage(getDriver());
		CP = new CartPage(getDriver());
		int parseIntWaitTime = Integer.parseInt(propertyFileReaders.getPropertyData("implicitWait"));
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(parseIntWaitTime));
		getDriver().get(baseURL);
	}
	
	@AfterMethod
	public void afterMethod() {
		Waits.sleep(2);
		getDriver().quit();
		threadDriver.remove();
	}

}

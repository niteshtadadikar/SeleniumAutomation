package com.projectECOM.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.projectECOM.utils.*;

public class LoginPage {
	
	WebDriver driver;


	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	By userName = By.cssSelector("#user-name");
	By password = By.xpath("//input[@placeholder='Password']");
	By loginButton = By.xpath("//input[@value='Login']");
	By errorMessage = By.xpath("//h3[@data-test='error']");


	public void enterUserName(String userName) {
		Waits.waitForElementVisible(driver, this.userName, 20);
		driver.findElement(this.userName).sendKeys(userName);
	}
	
	public void enterPassword(String password) {
		Waits.waitForElementVisible(driver, this.password, 20);
		driver.findElement(this.password).sendKeys(password);
	}
	
	public void loginClick() {
		Waits.waitForElementClick(driver, this.loginButton, 20);
		driver.findElement(loginButton).click();
	}
	
	public void loginWithCredentials(String userName, String password) {
		enterUserName(userName);
		enterPassword(password);
		loginClick();
	}
	
	public String getErrorMessage() {
		Waits.waitForElementVisible(this.driver, this.errorMessage, 20);
		return this.driver.findElement(errorMessage).getText();
	}

}

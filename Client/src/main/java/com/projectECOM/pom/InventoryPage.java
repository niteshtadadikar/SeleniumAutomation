package com.projectECOM.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
	
	WebDriver driver;
	
	public InventoryPage(WebDriver driver) {
		this.driver = driver;
	}
	
	By inventoryNames = By.xpath("//div[@data-test='inventory-item-name']");
	By inventoryCards = By.xpath("//div[@data-test='inventory-item']");
	
	

}

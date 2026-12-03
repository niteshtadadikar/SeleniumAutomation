package com.projectECOM.pom;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.projectECOM.utils.Waits;

public class CartPage {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		this.driver = driver;
	}
	
	By cartItem = By.cssSelector(".cart_item");
	By inventoryNames = By.xpath(".//div[@data-test='inventory-item-name']");
	By checkoutButton = By.id("checkout");
	
	public int cartItemCount() {
		Waits.waitForElementVisible(driver, cartItem, 10);
		return driver.findElements(cartItem).size();
	}
	
	public List<String> cartItemNames() {
		Waits.waitForElementVisible(driver, cartItem, 10);
		List<WebElement> cartItemsCard = driver.findElements(cartItem);
		List<String> itemNames = new ArrayList<String>();
		for(WebElement element: cartItemsCard) {
			itemNames.add(element.findElement(inventoryNames).getText());
		}
		return itemNames;
	}
	
	



}
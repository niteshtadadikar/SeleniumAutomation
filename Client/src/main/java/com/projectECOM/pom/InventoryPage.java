package com.projectECOM.pom;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.projectECOM.utils.Waits;
import com.projectECOM.utils.window;

public class InventoryPage {
	
	WebDriver driver = null;
	
	public InventoryPage(WebDriver driver) {
		this.driver = driver;
	}
	
	By inventoryNames = By.xpath(".//div[@data-test='inventory-item-name']");
	By inventoryCards = By.xpath("//div[@data-test='inventory-item']");
	By inventoryPrices = By.xpath(".//div[@data-test='inventory-item-price']");
	By addToCart = By.xpath(".//button[text()='Add to cart']");
	By removeButton = By.xpath(".//button[text()='Remove']");
	By cartPageLink = By.cssSelector(".shopping_cart_link");
	By cartProductCount = By.xpath("//span[@data-test='shopping-cart-badge']");
	By sortListbox = By.xpath("//select[@data-test='product-sort-container']");
	
	public int productCounts() {
		return driver.findElements(inventoryCards).size();
	}
	
	public void addSelectedProduct(String productName) {
		
		Waits.waitForElementVisible(driver, inventoryCards, 10);
		List<WebElement> inventoryCardElements = driver.findElements(inventoryCards);
		for(WebElement inventoryCard: inventoryCardElements) {
			if(inventoryCard.findElement(inventoryNames).getText().equals(productName)){
				window.scrollBy(driver, inventoryCard);
				inventoryCard.findElement(addToCart).click();
			}
		}
	}
	
	public void removeSelectedProduct(String productName) {
		
		Waits.waitForElementVisible(driver, inventoryCards, 10);
		List<WebElement> inventoryCardElements = driver.findElements(inventoryCards);
		for(WebElement inventoryCard: inventoryCardElements) {
			System.out.println(inventoryCard.findElement(inventoryNames).getText());
			if(inventoryCard.findElement(inventoryNames).getText().equals(productName)){
				window.scrollBy(driver, inventoryCard);
				inventoryCard.findElement(removeButton).click();
			}
		}
	}
	
	public int cartProductCounts() {
		Waits.waitForElementVisible(driver, cartPageLink, 10);
		return Integer.parseInt(driver.findElement(cartPageLink).findElement(cartProductCount).getText());
	}
	
	
	public List<String> productNames() {
		Waits.waitForElementVisible(driver, inventoryCards, 10);
		List<WebElement> inventoryCardElements = driver.findElements(inventoryCards);
		List<String> productNames = new ArrayList<String>();
		for(WebElement inventoryCard: inventoryCardElements) {
			productNames.add(inventoryCard.findElement(inventoryNames).getText());
		}
		return productNames;
	}
	
	public List<Float> productPrices() {
		Waits.waitForElementVisible(driver, inventoryCards, 10);
		List<WebElement> inventoryCardElements = driver.findElements(inventoryCards);
		List<Float> productPrices = new ArrayList<Float>();
		for(WebElement inventoryCard: inventoryCardElements) {
			String priceValue = inventoryCard.findElement(inventoryPrices).getText().substring(1);
			float price= Float.parseFloat(priceValue);
			productPrices.add(price);
		}
		return productPrices;
	}
	
	public List<String> sortProductsByDescendingAlphabets() {
		
		Waits.waitForElementVisible(driver, sortListbox, 10);
		window.selectByValue(driver.findElement(sortListbox), "za");
		
		List<WebElement> inventoryCardElementsSorted = driver.findElements(inventoryCards);
		List<String> productNamesSorted = new ArrayList<String>();
		for(WebElement inventoryCard: inventoryCardElementsSorted) {
			productNamesSorted.add(inventoryCard.findElement(inventoryNames).getText());
		}
		
		return productNamesSorted;
		
	}
	
	public List<Float> sortProductsByHighToLowPrices() {
		
		Waits.waitForElementVisible(driver, sortListbox, 10);
		window.selectByValue(driver.findElement(sortListbox), "hilo");
		
		List<WebElement> inventoryCardElementsSorted = driver.findElements(inventoryCards);
		List<Float> productPricesSorted = new ArrayList<Float>();
		for(WebElement inventoryCard: inventoryCardElementsSorted) {
			String inventoryPrice= inventoryCard.findElement(inventoryPrices).getText().substring(1);
			float price = Float.parseFloat(inventoryPrice);
			productPricesSorted.add(price);
		}
		return productPricesSorted;
	}
	
	public void cartLinkClick() {
		Waits.waitForElementClick(driver, cartPageLink, 10);
		driver.findElement(cartPageLink).click();
	}

}

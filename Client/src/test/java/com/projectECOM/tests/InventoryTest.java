package com.projectECOM.tests;

import java.util.Comparator;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.projectECOM.pom.InventoryPage;
import com.projectECOM.pom.LoginPage;

public class InventoryTest extends Base{
  
	@Test
	public void testCase04_VerifyTotalProductCountOnInventoryPage() {
		
		InventoryPage IP = new InventoryPage(driver);
		LoginPage LP = new LoginPage(driver);
		
		LP.loginWithCredentials("standard_user", "secret_sauce");
		Assert.assertEquals(IP.productCounts(),6,"Product Count is not matching");
	}
	
	@Test
	public void testCase05_VerifyCartBadgeUpdatesWhenAddingAnItem() {
		InventoryPage IP = new InventoryPage(driver);
		LoginPage LP = new LoginPage(driver);
		
		LP.loginWithCredentials("standard_user", "secret_sauce");
		IP.addSelectedProduct("Sauce Labs Onesie");
		Assert.assertEquals(IP.cartProductCounts(),1, "Product Count is not matching");
	}
	
	@Test
	public void testCase06_VerifyCartBadgeUpdatesWhenRemovingAnItem() {
		InventoryPage IP = new InventoryPage(driver);
		LoginPage LP = new LoginPage(driver);
		
		LP.loginWithCredentials("standard_user", "secret_sauce");
		IP.addSelectedProduct("Sauce Labs Onesie");
		IP.addSelectedProduct("Sauce Labs Backpack");
		Assert.assertEquals(IP.cartProductCounts(),2, "Product Count is not matching");
		
		IP.removeSelectedProduct("Sauce Labs Onesie");
		Assert.assertEquals(IP.cartProductCounts(),1, "Product Count is not matching");		
	}
	
	@Test
	public void testCase07_VerifyAlphabeticalSorting_Name_ZtoA() {
		
		InventoryPage IP = new InventoryPage(driver);
		LoginPage LP = new LoginPage(driver);
		
		LP.loginWithCredentials("standard_user", "secret_sauce");
		List<String> reversedProductNames = IP.productNames();
		reversedProductNames.sort(Comparator.reverseOrder());
		
		Assert.assertEquals(IP.sortProductsByDescendingAlphabets(), reversedProductNames, "The List of sorted prodect names are not matching");
	}

	@Test
	public void testCase08_VerifyPriceSortingHighToLow() {
		InventoryPage IP = new InventoryPage(driver);
		LoginPage LP = new LoginPage(driver);
		
		LP.loginWithCredentials("standard_user", "secret_sauce");
		List<Float> reversedProductPrices = IP.productPrices();
		reversedProductPrices.sort(Comparator.reverseOrder());
		
		Assert.assertEquals(IP.sortProductsByHighToLowPrices(), reversedProductPrices,"The List of sorted prodect names are not matching");
	}
}

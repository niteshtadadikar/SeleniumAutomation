package com.projectECOM.tests;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends Base{
	
	@Test
	public void testCase09_VerifySelectedItemsAppearintheShoppingCart() {
		
		LP.loginWithCredentials("standard_user", "secret_sauce");
		List<String> inventoryItemNames = new ArrayList<String>();
		
		inventoryItemNames.add("Sauce Labs Onesie");
		inventoryItemNames.add("Sauce Labs Backpack");
		IP.addSelectedProduct(inventoryItemNames.get(0));
		IP.addSelectedProduct(inventoryItemNames.get(1));
		
		Assert.assertEquals(IP.cartProductCounts(), 2);
		IP.cartLinkClick();
		
		Assert.assertEquals(CP.cartItemCount(), 2);
		Assert.assertEquals(CP.cartItemNames(), inventoryItemNames, "List of items are not matching");
	}
	

}

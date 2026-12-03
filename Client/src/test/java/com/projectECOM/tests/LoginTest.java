package com.projectECOM.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends Base{
	
	@Test
	public void testCase01_DynamicLoginFormAuthenticationValidation() {
		LP.loginWithCredentials("standard_user", "secret_sauce");
		
		Assert.assertTrue(getDriver().getCurrentUrl().contains("inventory.html"));
	}
	
	@Test
	public void testCase02_SystemBoundaryErrorProcessingInvalidLogin() {
		LP.loginWithCredentials("standard_user1", "secret_sauce1");
		Assert.assertEquals(LP.getErrorMessage(), "Epic sadface: Username and password do not match any user in this service","Error text not as expected");		
	}

	@Test
	public void testCase03_StatefulAccountLockingIntegrityChecks() {
		LP.loginWithCredentials("locked_out_user", "secret_sauce");
		Assert.assertEquals(LP.getErrorMessage(), "Epic sadface: Sorry, this user has been locked out.","Error text not as expected");		
	}
}

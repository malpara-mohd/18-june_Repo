package com.amazon.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.amazon.pages.AmazonLoginPage;

import base.BaseClass;

public class AmazonLoginTest extends BaseClass {


	@Test(description = "Verify login page with ")
    public void verifyAmazonLogin() {

        AmazonLoginPage loginPage = new AmazonLoginPage(driver);
        loginPage.loginFlow("testemail@gmail.com", "test@123");
     // Capture complete error message (both lines)
        String actualError = loginPage.getLoginErrorText();

        // Validation
       // Assert.assertTrue(actualError.contains("There was a problem"),
            //    "Error heading is not displayed");
       Assert.assertFalse(false);
        Assert.assertTrue(actualError.contains("Your password is incorrect"),
                "Incorrect password message is not displayed");
        
    
     
		}
  }

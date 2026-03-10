package tests;

import org.testng.Assert;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.AddToCartPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductPage;

public class HomePageTest extends BaseTest {
	
	@Test 
	public void testSearch() {
		
		LoginPage login = new LoginPage(driver); 
		login.clickSignInLink();
		
		// Switch to the new tab (if opened)
		
		for (String window : driver.getWindowHandles()) {
			driver.switchTo().window(window);
		}
		
		login.enterEmail("karanamrakshith@gmail.com");
		login.clickContinueButton();
		
		// Switch to the new tab (if opened)
		
		for (String window : driver.getWindowHandles()) {
			driver.switchTo().window(window);
		}
		
		login.enterPassword("Rakshith@555");
		login.clickSignInSubmitButton();
		
		// Switch to the new tab (if opened)
		
		for (String window : driver.getWindowHandles()) {
			driver.switchTo().window(window);
		}
		
		HomePage homePage = new HomePage(driver);
		homePage.enterProductName("iphone 17 pro max");
        homePage.clickSearchButton(); 
		homePage.clickProduct();
		
		// Switch to the new tab (if opened)
		
		for (String window : driver.getWindowHandles()) {
			driver.switchTo().window(window);
		}
		
		ProductPage productpage = new ProductPage(driver); 
		String title = productpage.getProductTitle(); 
		System.out.println("Product Title: " + title);
		Assert.assertTrue(title.toLowerCase().contains("iphone"), "Product Title does not contain 'iphone'");
		
		AddToCartPage addtocart = new AddToCartPage(driver); 
		addtocart.clickAddToCartButton();
		
	}
}

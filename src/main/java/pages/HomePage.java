package pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;


public class HomePage {
	WebDriver driver;
	
	By searchInput = By.id("twotabsearchtextbox"); 
	By searchButton = By.id("nav-search-submit-button"); 
	By product = By.linkText("iPhone 17 Pro Max 2 TB: 17.42 cm (6.9″) Display with Promotion, A19 Pro Chip, Best Battery Life in Any iPhone Ever, Pro Fusion Camera System, Center Stage Front Camera; Silver"); 
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void enterProductName(String productName) {
		driver.findElement(searchInput).sendKeys(productName);
	}
	
	public void clickSearchButton() {
		driver.findElement(searchButton).click();
	}
	
	public void clickProduct() {
		driver.findElement(product).click();
	}

}

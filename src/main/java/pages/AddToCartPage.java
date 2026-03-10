package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddToCartPage {
   WebDriver driver;
   
   By addToCartButton = By.id("add-to-cart-button"); 
   
   public AddToCartPage(WebDriver driver) {
	   this.driver = driver; 
   }
   
   public void clickAddToCartButton() {
	   driver.findElement(addToCartButton).click();
   }
}

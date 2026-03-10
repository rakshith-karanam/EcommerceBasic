package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriver driver;
	
	By signInLink = By.id("nav-link-accountList"); 
	By emailField = By.id("ap_email_login");
	By continueButton = By.id("continue"); 
	By passwordField = By.id("ap_password"); 
	By signInSubmitButton = By.id("signInSubmit");
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void clickSignInLink() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement button = wait.until(ExpectedConditions.elementToBeClickable(signInLink)); 
		
		button.click();
	}
	
	public void enterEmail(String email) {
		driver.findElement(emailField).sendKeys(email);
	}
	
	public void clickContinueButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement button = wait.until(ExpectedConditions.elementToBeClickable(continueButton)); 
		
		button.click();
	}
	
	public void enterPassword(String password) {
		driver.findElement(passwordField).sendKeys(password);
	}
	
	public void clickSignInSubmitButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement button = wait.until(ExpectedConditions.elementToBeClickable(signInSubmitButton)); 
		
		button.click();
	}
	
}

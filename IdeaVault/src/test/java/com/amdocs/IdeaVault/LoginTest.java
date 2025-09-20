package com.amdocs.IdeaVault;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

	@Test
	public void testValidLogin() throws InterruptedException {
	    driver.get("http://localhost:8080/login.html");

	    driver.findElement(By.id("emailOrUsername")).sendKeys("jayanti@gmail.com");
	    Thread.sleep(2000);
	    driver.findElement(By.id("password")).sendKeys("Jj123!@#");
	    driver.findElement(By.cssSelector("button[type='submit']")).click();
	    Thread.sleep(2000);
	    
	    // Wait for either a message or URL change
	    wait.until(driver -> {
	        String currentUrl = driver.getCurrentUrl();
	        String msgText = driver.findElement(By.id("message")).getText();
	        return !currentUrl.contains("login") || !msgText.isEmpty();
	    });
	    Thread.sleep(2000);
	    
	    WebElement message = driver.findElement(By.id("message"));
	    Assert.assertTrue(!driver.getCurrentUrl().contains("login") || message.isDisplayed(), 
	                      "Login failed or message not shown!");
	    Thread.sleep(2000);
	}

	@Test
	public void testInvalidLogin() throws InterruptedException {
	    driver.get("http://localhost:8080/login.html");

	    driver.findElement(By.id("emailOrUsername")).sendKeys("wronguser");
	    Thread.sleep(2000);
	    driver.findElement(By.id("password")).sendKeys("wrongpass");
	    driver.findElement(By.cssSelector("button[type='submit']")).click();
	    Thread.sleep(2000);
	    // Wait for error message to appear
	    waitForVisibility(By.id("message"));

	    WebElement errorMsg = driver.findElement(By.id("message"));
	    Assert.assertTrue(errorMsg.isDisplayed() && !errorMsg.getText().isEmpty(), 
	                      "Error message not shown!");
	}

}

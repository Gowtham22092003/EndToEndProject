package TestScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import GenricPackage.BaseClass;
import GenricPackage.UtilityMethods;

public class LoginTest extends BaseClass {
	
	
	@Test(priority=1, groups= {"smoke"})
	public void logintest() {
		
		test=extent.createTest("Login Test");
		
		driver.findElement(By.xpath("//a[.='Log in']")).click();
		
		driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("gowtham22@gmail.com");
		
		driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("password");
		
		driver.findElement(By.cssSelector("input.login-button")).click();
		
		Assert.assertFalse(driver.getTitle().contains("Tricentis Demo Web Shop"));
		
		test.pass("Login Sucessfull");
		
	}

	@Test(priority=2 , groups= {"sanity"})
	public void AddtoCart() {
		
		test=extent.createTest("Add To Cart Test");
		
		driver.findElement(By.xpath("//a[.='$25 Virtual Gift Card']")).click();
		
		driver.findElement(By.xpath("//input[@id='add-to-cart-button-2']")).click();
		
		WebElement	Giftcard =driver.findElement(By.xpath("//strong[.='$25 Virtual Gift Card']"));
		
		Assert.assertTrue(Giftcard.isDisplayed());
		
		test.pass("Add To Cart is Succesfull ");
	}
}

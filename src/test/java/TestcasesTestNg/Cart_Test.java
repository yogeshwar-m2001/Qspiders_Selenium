package TestcasesTestNg;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import generic_utilities.BaseTest;

public class Cart_Test extends BaseTest {
	@Test(priority = 1)
	public void AddCart() throws Exception {
		driver.findElement(By.id("small-searchterms")).sendKeys("Laptop");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		driver.findElement(By.linkText("Shopping cart")).click();
		Thread.sleep(2000);
		TakesScreenshot ss = (TakesScreenshot) driver;
		File source = ss.getScreenshotAs(OutputType.FILE);
		File destination = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/DemoWebShopScreenShots/AddCart.png");
		FileHandler.copy(source, destination);
	}

	@Test(priority = 2)
	public void updateCart() throws Exception {
		driver.findElement(By.linkText("Shopping cart")).click();
		WebElement element = driver.findElement(By.xpath("//input[contains(@name,'itemquantity')]"));
		element.clear();
		element.sendKeys("2");
		driver.findElement(By.name("updatecart")).click();
		Thread.sleep(2000);
		TakesScreenshot ss = (TakesScreenshot) driver;
		File source = ss.getScreenshotAs(OutputType.FILE);
		File destination = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/DemoWebShopScreenShots/updateCart.png");
		FileHandler.copy(source, destination);
	}

	@Test(priority = 3)
	public void deleteCart() throws Exception {
		driver.findElement(By.linkText("Shopping cart")).click();
		driver.findElement(By.name("removefromcart")).click();
		driver.findElement(By.name("updatecart")).click();
		Thread.sleep(3000);
	}
}

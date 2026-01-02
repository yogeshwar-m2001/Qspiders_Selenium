package TestcasesTestNg;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import generic_utilities.BaseTest;

public class WishList_Test extends BaseTest {
	@Test(priority = 1)
	public void addToWishList() throws Exception {
		driver.findElement(By.linkText("Apparel & Shoes")).click();
		driver.findElement(By.linkText("50's Rockabilly Polka Dot Top JR Plus Size")).click();
		driver.findElement(By.xpath("//input[@value='Add to wishlist']")).click();
		driver.findElement(By.linkText("Wishlist")).click();
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File desti = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/DemoWebShopScreenShots/addToWishList.png");
		FileHandler.copy(src, desti);
		Thread.sleep(2000);
	}

	@Test(priority = 2)
	public void updateWishList() throws Exception {
		driver.findElement(By.linkText("Wishlist")).click();
		WebElement element = driver.findElement(By.xpath("//input[contains(@name,'itemquantity')]"));
		element.clear();
		element.sendKeys("4");
		driver.findElement(By.name("updatecart")).click();
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File desti = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/DemoWebShopScreenShots/updateWishList.png");
		FileHandler.copy(src, desti);
		Thread.sleep(2000);
	}

	@Test(priority = 3)
	public void emaillAFriend() throws Exception {
		driver.findElement(By.linkText("Wishlist")).click();
		driver.findElement(By.xpath("//input[@value='Email a friend']")).click();
		driver.findElement(By.id("FriendEmail")).sendKeys("Samle@gmail.com");
		driver.findElement(By.id("PersonalMessage")).sendKeys("Hi Hello...");

		WebElement element = driver.findElement(By.xpath("//div[@class='page email-a-friend-page']"));
		File src = element.getScreenshotAs(OutputType.FILE);
		File desti = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/DemoWebShopScreenShots/emaillAFriend.png");
		FileHandler.copy(src, desti);

		driver.findElement(By.name("send-email")).click();
	}

	@Test(priority = 4)
	public void removeWhishList() {
		driver.findElement(By.linkText("Wishlist")).click();
		driver.findElement(By.name("removefromcart")).click();
		driver.findElement(By.name("updatecart")).click();
	}
}

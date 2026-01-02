package TestcasesTestNg;

import org.testng.annotations.Test;
import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import generic_utilities.BaseTest;

public class Address_Test extends BaseTest {
	@Test(priority = 1)
	public void addAddress1() throws Exception {
		driver.findElement(By.linkText("Addresses")).click();
		driver.findElement(By.xpath("//input[@value='Add new']")).click();
		driver.findElement(By.id("Address_FirstName")).sendKeys("Yogeshwar");
		driver.findElement(By.id("Address_LastName")).sendKeys("Murugesan");
		driver.findElement(By.id("Address_Email")).sendKeys("yogeshwar.m2001@gmail.com");

		WebElement DropDown = driver.findElement(By.id("Address_CountryId"));
		Select select = new Select(DropDown);
		select.selectByVisibleText("India");

		driver.findElement(By.id("Address_City")).sendKeys("Madurai");
		driver.findElement(By.id("Address_Address1")).sendKeys("12-12-12 Muniyandi Kovil Street");
		driver.findElement(By.id("Address_Address2")).sendKeys("Aalangulam 2nd stop");
		driver.findElement(By.id("Address_ZipPostalCode")).sendKeys("625002");
		driver.findElement(By.id("Address_PhoneNumber")).sendKeys("9094109595");

		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File Desti = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/DemoWebShopScreenShots/addAddress1.png");
		FileHandler.copy(src, Desti);
		driver.findElement(By.xpath("//input[@value='Save']")).click();
	}

	@Test(priority = 2)
	public void addAddress2() throws Exception {
		driver.findElement(By.linkText("yogeshwar.m2001@gmail.com")).click();
		driver.findElement(By.linkText("Addresses")).click();
		driver.findElement(By.xpath("//input[@value='Add new']")).click();

		driver.findElement(By.id("Address_FirstName")).sendKeys("Sangeetha");
		driver.findElement(By.id("Address_LastName")).sendKeys("Moorthy");
		driver.findElement(By.id("Address_Email")).sendKeys("sangeetha@gmail.com");

		WebElement DropDown = driver.findElement(By.id("Address_CountryId"));
		Select select = new Select(DropDown);
		select.selectByVisibleText("India");

		driver.findElement(By.id("Address_City")).sendKeys("Madurai");
		driver.findElement(By.id("Address_Address1")).sendKeys("Pandi Kovil Street");
		driver.findElement(By.id("Address_Address2")).sendKeys("Uthangudi");
		driver.findElement(By.id("Address_ZipPostalCode")).sendKeys("625017");
		driver.findElement(By.id("Address_PhoneNumber")).sendKeys("7397700469	");

		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File Desti = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/DemoWebShopScreenShots/addAddress2.png");
		FileHandler.copy(src, Desti);
		driver.findElement(By.xpath("//input[@value='Save']")).click();
	}

	@Test(priority = 3)
	public void updateAddress() throws Exception {
		driver.findElement(By.linkText("Addresses")).click();
		driver.findElement(By.xpath(
				"//strong[text()='Yogeshwar Murugesan']/ancestor::div[@class='section address-item']/descendant::input[@value='Edit']"))
				.click();
		WebElement element = driver.findElement(By.id("Address_Address1"));
		element.clear();
		element.sendKeys("12-12 Muniyandi Kovil Cross Street");
		driver.findElement(By.xpath("//input[@value='Save']")).click();
		WebElement addressBox = driver.findElement(
				By.xpath("//strong[text()='Yogeshwar Murugesan']/ancestor::div[@class='section address-item']"));
		File src = addressBox.getScreenshotAs(OutputType.FILE);
		File Desti = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/DemoWebShopScreenShots/updateAddress.png");
		FileHandler.copy(src, Desti);
	}

	@Test(priority = 4)
	public void deleteAddress() throws Exception {
		driver.findElement(By.linkText("Addresses")).click();
		driver.findElement(By.xpath("//strong[text()='Sangeetha Moorthy']/ancestor::div[@class='section address-item']/descendant::input[@value='Delete']")).click();
		driver.switchTo().alert().accept();
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File desti = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/DemoWebShopScreenShots/deleteAddress.png");
		FileHandler.copy(src, desti);
	}
}

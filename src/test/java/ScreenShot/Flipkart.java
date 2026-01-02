package ScreenShot;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Flipkart {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");

		// ScreenShot 1
		WebElement element1 = driver.findElement(By.xpath("//div[@class='_3QslAT _3a5z_u']"));
		File source = element1.getScreenshotAs(OutputType.FILE);
		File destination1 = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/Screenshots/1.png");
		FileHandler.copy(source, destination1);

		// ScreenShot 2
		WebElement element2 = driver.findElement(By.xpath("//div[@class='_3sdu8W emupdz']"));
		File source2 = element2.getScreenshotAs(OutputType.FILE);
		File destination2 = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/Screenshots/2.png");
		FileHandler.copy(source2, destination2);

		// ScreenShot 3
		driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("iphone 16 pro max", Keys.ENTER);
		WebElement element3 = driver.findElement(By.xpath(
				"//div[text()='Apple iPhone 16 Pro Max (Natural Titanium, 256 GB)']/ancestor::div[@class='tUxRFH']/descendant::img[@loading='eager']"));
		File source3 = element3.getScreenshotAs(OutputType.FILE);
		File destination3 = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/Screenshots/3.png");
		FileHandler.copy(source3, destination3);

		// ScreenShot 4
		WebElement element4 = driver.findElement(By.xpath("(//div[@class='tUxRFH'])[1]"));
		File source4 = element4.getScreenshotAs(OutputType.FILE);
		File destination4 = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/Screenshots/4.png");
		FileHandler.copy(source4, destination4);

	}
}

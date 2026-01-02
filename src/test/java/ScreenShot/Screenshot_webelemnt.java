package ScreenShot;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot_webelemnt {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");

		WebElement btn = driver.findElement(By.xpath("//button[@name='login']"));

		File source = btn.getScreenshotAs(OutputType.FILE);

		File destination = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/Screenshots/button.png");

		FileHandler.copy(source, destination);

	}
}

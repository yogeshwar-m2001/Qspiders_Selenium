package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector_Locator {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("input[class = 'inputtext _55r1 _6luy']")).sendKeys("ram@gmail.com");
		driver.findElement(By.cssSelector("[data-testid='royal-pass']")).sendKeys("ram@123");
		driver.findElement(By.cssSelector("[data-testid='royal-login-button']")).click();
		
	}
}

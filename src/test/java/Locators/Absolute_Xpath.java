package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Absolute_Xpath {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div/div/div[2]/div/div[1]/form/div/div[1]/input")).sendKeys("thomas@gmailcom");
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div/div/div[2]/div/div[1]/form/div/div[2]/div/input")).sendKeys("Thomas@123");
		driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div/div/div[2]/div/div[1]/form/div[2]/button")).click();
	}
}

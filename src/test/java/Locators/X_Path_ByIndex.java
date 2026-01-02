package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class X_Path_ByIndex {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[@class='ico-register']")).click();
		driver.findElement(By.xpath("(//input[@name='Gender'])[1]")).click();
		driver.findElement(By.xpath("(//input[@type='text'])[3]")).sendKeys("Yogeshwr");
		driver.findElement(By.xpath("(//input[@type='text'])[4]")).sendKeys("Murugesan");
		driver.findElement(By.xpath("(//input[@type='text'])[5]")).sendKeys("Yogeshwar_m4@gmail.com");
		driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("yogesh@123");
		driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("yogesh@123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
	}
}

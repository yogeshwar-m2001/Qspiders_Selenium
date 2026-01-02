package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class X_Path_ByDependent2 {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("Mobiles");
		driver.findElement(By.xpath("//button")).click();

		for (int i = 1; i <= 24; i++) {
			WebElement price = driver
					.findElement(By.xpath("(//div[@class='KzDlHZ']/../..//div[@class='Nx9bqj _4b5DiR'])[" + i + "]"));
			WebElement name = driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[" + i + "]"));
			System.out.println(i + ") " + name.getText() + " : " + price.getText());
			System.out.println();
		}
	}
}

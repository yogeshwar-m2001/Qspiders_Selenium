package Pop_up;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Add_Cart {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");

		driver.manage().window().maximize();

		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("Phones", Keys.ENTER);

		for (int i = 1; i <= 24; i++) {
			driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[" + i + "]")).click();
			String parentId = driver.getWindowHandle();

			Set<String> allWindowsId = driver.getWindowHandles();

			for (String windowId : allWindowsId) {
				if (!(windowId.equals(parentId))) {
					driver.switchTo().window(windowId);
					try {
						driver.findElement(By.xpath("//button[@class='QqFHMw vslbG+ In9uk2 JTo6b7']")).click();
					} catch (Exception e) {
						driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
					} finally {
						driver.close();
					}
				}
				driver.switchTo().window(parentId);
			}
		}

//		driver.findElement(By.xpath("//button[@class='QqFHMw vslbG+ In9uk2']")).click();

	}
}

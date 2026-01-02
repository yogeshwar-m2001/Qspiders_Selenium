package Pop_up;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Samsung_ScreenShot {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("Mobiles", Keys.ENTER);

		for (int i = 1; i <= 5; i++) {
			driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[" + i + "]")).click();
		}

		String parentWinid = driver.getWindowHandle();

		Set<String> allWindid = driver.getWindowHandles();

		for (String windId : allWindid) {
			if (!(windId.equals(parentWinid))) {
				driver.switchTo().window(windId);
			}

			Thread .sleep(1000);
			driver.close();
		}
	}
}

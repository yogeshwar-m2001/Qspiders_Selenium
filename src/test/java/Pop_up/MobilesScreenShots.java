package Pop_up;

import java.io.File;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class MobilesScreenShots {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");

		driver.manage().window().maximize();

		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("Phones", Keys.ENTER);

		List<WebElement> mobiles = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));

		for (int i = 1; i <= 5; i++) {
//			System.out.println(mobiles.get(i).getText());
			mobiles.get(i).click();
		}

		String parentId = driver.getWindowHandle();

		Set<String> allWindowsId = driver.getWindowHandles();

		for (String windowId : allWindowsId) {
			driver.switchTo().window(windowId);
			if (!(windowId.equals(parentId))) {
				String text = driver.findElement(By.xpath("//span[@class='VU-ZEz']")).getText();
				if (text.contains("Samsung")) {
					System.out.println(driver.getTitle());
					TakesScreenshot sc = (TakesScreenshot) driver;

					File source = sc.getScreenshotAs(OutputType.FILE);

					File destination = new File(
							"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/SamsungMobile/Mobiles.png");

					FileHandler.copy(source, destination);
					driver.close();

				} else {
					System.out.println(driver.getTitle());
					driver.close();
				
				}
			}
		}

		driver.switchTo().window(parentId);
		TakesScreenshot sc = (TakesScreenshot) driver;

		File source = sc.getScreenshotAs(OutputType.FILE);

		File destination = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/SamsungMobile/ParentTab.png");

		FileHandler.copy(source, destination);
		driver.close();
	}
}

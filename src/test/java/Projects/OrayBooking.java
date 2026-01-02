package Projects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrayBooking {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.get("https://oraybooking.com");
		driver.manage().window().maximize();

		// SELECT FROM CITY
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement from = driver.findElement(By.id("example-search-input"));
		WebElement to = driver.findElement(By.id("example-search-input2"));
		from.sendKeys("Chennai");

		from.sendKeys(Keys.ARROW_DOWN);

		WebElement suggestedCity = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//li//span[normalize-space()='Chennai']")));
		Thread.sleep(2000);
		suggestedCity.click();

		// SELECT TO CITY
		to.sendKeys("Madurai");

		to.sendKeys(Keys.ARROW_DOWN);

		WebElement suggestedCity2 = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//li//span[normalize-space()='Madurai']")));
		Thread.sleep(2000);
		suggestedCity2.click();
		Thread.sleep(2000);

//		driver.findElement(By.xpath("//button[@class='search-btn m-0']")).click();

//		driver.quit();
	}
}

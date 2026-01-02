package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CursorMove {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		WebElement fashion = driver.findElement(By.xpath("//span[text()='Fashion']"));
		Actions action = new Actions(driver);
		action.moveToElement(fashion).perform();
		WebElement footWearSection = driver.findElement(By.linkText("Men Footwear"));
		action.moveToElement(footWearSection).perform();
		WebElement sportsShoe = driver.findElement(By.partialLinkText("Sports"));
		action.click(sportsShoe).perform();
	}
}

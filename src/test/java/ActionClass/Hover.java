package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Hover {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/hovers");
		WebElement image1 = driver.findElement(By.xpath("(//div[@class='figure'])[1]"));
		Actions action = new Actions(driver);
		Thread.sleep(2000);
		action.moveToElement(image1).perform();
	}
}

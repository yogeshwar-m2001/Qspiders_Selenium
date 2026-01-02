package JavaScriptPopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AlertPopUp {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		WebElement alert = driver.findElement(By.xpath("//button[text()='Click for JS Alert']"));
		Actions action = new Actions(driver);
		action.click(alert).perform();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		WebElement confirm = driver.findElement(By.xpath("//button[text()='Click for JS Confirm']"));
		action.click(confirm).perform();
		Thread.sleep(2000);
		driver.switchTo().alert().dismiss();
	}
}

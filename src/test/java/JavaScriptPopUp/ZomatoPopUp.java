package JavaScriptPopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZomatoPopUp {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.zomato.com/chennai");
		driver.findElement(By.linkText("Log in")).click();
		driver.switchTo().alert().sendKeys("9094109595");
	}
}

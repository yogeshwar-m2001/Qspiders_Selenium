package Projects;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login_WebDemoShop {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("Email")).sendKeys("yogeshwarmurugeasn4@gmail.com");// Yogesh@123
		driver.findElement(By.id("Password")).sendKeys("Yogesh@123");
		driver.findElement(By.cssSelector("[value='Log in']")).click();
	}
}

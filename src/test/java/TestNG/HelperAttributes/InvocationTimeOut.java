package TestNG.HelperAttributes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class InvocationTimeOut {
	@Test(invocationCount = 10, invocationTimeOut = 10000, threadPoolSize = 2)
	public void Login() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("yogeshwar.m2001@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("@Yogesh123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		driver.quit();
	}
}

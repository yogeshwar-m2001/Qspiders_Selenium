package TestNG.HelperAttributes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class invocationThreadpoolSize {
	@Test(invocationCount = 10, threadPoolSize = 2)
	public void loginTest() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("yogeshwarmurugesan4@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("@Yogesh123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		System.out.println("Login Success :");
		driver.quit();
	}
}

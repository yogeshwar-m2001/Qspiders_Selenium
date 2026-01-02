package TestNg.AssertionPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Hard_Assert {
	@Test
	public void loginTest() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demowebshop.tricentis.com/");
		Assert.assertEquals(driver.getTitle(), "Demo Web Shop");
		driver.findElement(By.linkText("Log in")).click();
		Assert.assertEquals(driver.getCurrentUrl().contains("login"), true);
		Assert.assertEquals(driver.findElement(By.id("Email")).isEnabled(), true);
		driver.findElement(By.id("Email")).sendKeys("yogeshwar.m2001@gmail.com");
		Assert.assertEquals(driver.findElement(By.id("Password")).isEnabled(), true);
		driver.findElement(By.id("Password")).sendKeys("@Yogesh123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		WebElement element = driver.findElement(By.xpath("(//a[@class='account'])[1]"));
		Assert.assertEquals(element.getText(), "yogeshwar.m2001@gmail.com");
		driver.quit();

	}
}

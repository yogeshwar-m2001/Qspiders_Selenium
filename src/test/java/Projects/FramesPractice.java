package Projects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FramesPractice {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");

		WebElement homePage = driver.findElement(By.id("name"));
		homePage.sendKeys("Hello");

		Thread.sleep(2000);
		driver.switchTo().frame("frm1");
		WebElement course = driver.findElement(By.id("course"));
		Select select = new Select(course);
		select.selectByValue("java");
		WebElement ide = driver.findElement(By.id("ide"));
		Select select2 = new Select(ide);
		select2.selectByValue("ec");
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		homePage.clear();
		Thread.sleep(2000);

		driver.switchTo().frame("frm2");
		driver.findElement(By.id("firstName")).sendKeys("Yogeshwar");
		driver.findElement(By.id("lastName")).sendKeys("Murugesan");
		driver.findElement(By.id("malerb")).click();
		driver.findElement(By.id("englishchbx")).click();
		driver.findElement(By.id("email")).sendKeys("yogesh@gmail.com");
		driver.findElement(By.id("password")).sendKeys("123456789");
		driver.findElement(By.id("registerbtn")).click();
		Thread.sleep(2000);

		driver.switchTo().defaultContent();
		homePage.sendKeys("Hello");

		Thread.sleep(2000);
		driver.switchTo().frame("frm3");
		WebElement frame3Text = driver.findElement(By.id("name"));
		frame3Text.sendKeys("HI");
		Thread.sleep(2000);

		driver.switchTo().frame("frm1");
		WebElement course2 = driver.findElement(By.id("course"));
		Select select3 = new Select(course2);
		select3.selectByValue("java");
		WebElement ide1 = driver.findElement(By.id("ide"));
		Select select4 = new Select(ide1);
		select4.selectByValue("ec");
		Thread.sleep(2000);
		driver.switchTo().parentFrame();
		frame3Text.clear();
		Thread.sleep(2000);

		driver.switchTo().defaultContent();
		homePage.clear();
		Thread.sleep(2000);

	}
}

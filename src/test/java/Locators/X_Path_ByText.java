package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class X_Path_ByText {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		WebElement title = driver.findElement(By.xpath("//h1[text()='Register']"));
		System.out.println(title.getText());
	}
}

	
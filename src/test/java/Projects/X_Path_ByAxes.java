package Projects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class X_Path_ByAxes {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("laptop");
		driver.findElement(By.xpath("//button[@class='_2iLD__']")).click();
		for (int i = 1; i <= 24; i++) {
			WebElement name = driver.findElement(By.xpath(
					"(//div[@class='KzDlHZ']/ancestor::div[@class='yKfJKb row']/descendant::div[@class='Nx9bqj _4b5DiR'])["
							+ i + "]"));
			System.out.println(i + ") " + name.getText());
		}
	}
}

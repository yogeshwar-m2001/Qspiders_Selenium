package SelectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectionsMethods {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");

		driver.manage().window().maximize();

		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("Phones", Keys.ENTER);

		WebElement minVal = driver.findElement(By.xpath("(//select[@class='Gn+jFg'])[1]"));

		Select select = new Select(minVal);

		select.selectByIndex(2); // SelectByIndex

		select.selectByValue("20000"); // SelctByValue

		select.selectByVisibleText("₹30000"); // selectByVisibleText

		select.selectByContainsVisibleText("₹1");// selectByContainsVisibleText
	}
}

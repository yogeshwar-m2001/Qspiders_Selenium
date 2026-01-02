package SelectClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DeselectionMethods {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.get("https://selenium08.blogspot.com/2019/11/dropdown.html");

		driver.manage().window().maximize();

		WebElement dropdown = driver.findElement(By.xpath("//select[@name='Month']"));
		
		Select select = new Select(dropdown);
		
		select.selectByIndex(1);
		select.selectByVisibleText("November");
		select.selectByValue("Aug");
		select.selectByContainsVisibleText("Jun");
		
//		select.deselectByIndex(1);
//		select.deselectByIndex(11);
		
		select.deselectAll();

	}
}

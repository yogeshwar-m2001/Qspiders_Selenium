package Projects;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class BookMyShow_Screenshot2 {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		WebDriver driver = new ChromeDriver();

		driver.get("https://in.bookmyshow.com/explore/home/chennai");

		WebElement element = driver.findElement(By.xpath("//img[@alt='Stream']"));

		File source = element.getScreenshotAs(OutputType.FILE);

		File destination = new File(
				"/home/yogesh/eclipse-workspace/learningSelenium_m15/src/test/resources/Screenshots/coolie.png");

		FileHandler.copy(source, destination);
	}
}

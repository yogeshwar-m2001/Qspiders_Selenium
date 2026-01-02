package searchContextInterface;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestion_handling {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.findElement(By.id("APjFqb")).sendKeys("Selenium");
		List<WebElement> suggestions = driver.findElements(By.className("pcTkSc"));
		System.out.println(suggestions.size());
		for (WebElement suggestion : suggestions) {
			System.out.println(suggestion.getText());
		}

	}
}

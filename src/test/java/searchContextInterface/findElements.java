package searchContextInterface;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findElements {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		System.out.println(links.size());

		for (int i = 0, j = 1; i < links.size(); i++) {
			String text = links.get(i).getText();
			if (!text.isEmpty()) {
				System.out.println((j + 1) + ") " + text);
				j++;
			}
		}
	}
}

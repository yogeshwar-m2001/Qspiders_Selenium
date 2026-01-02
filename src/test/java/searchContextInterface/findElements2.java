package searchContextInterface;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findElements2 {
	public static void main(String[] args) throws Exception {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Register")).click();
		List<WebElement> inputs = driver.findElements(By.xpath("//input[@type='text' or @type='password' ]"));
		System.out.println(inputs.size());

		for (WebElement input : inputs) {
			input.sendKeys("1234567");
		}

		List<WebElement> radios = driver.findElements(By.xpath("//input[@type='radio']"));

		for (WebElement radio : radios) {
			radio.click();
			Thread.sleep(1000);
		}

	}
}

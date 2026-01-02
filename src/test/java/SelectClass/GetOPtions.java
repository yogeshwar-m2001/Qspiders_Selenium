package SelectClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetOPtions {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.get("https://selenium08.blogspot.com/2019/11/dropdown.html");

		driver.manage().window().maximize();

		WebElement country = driver.findElement(By.name("country"));

		Select select = new Select(country);

		// getOptions

		List<WebElement> options = select.getOptions();

//		for (WebElement option : options) {
//			System.out.println(option.getText());
//		}

		for (int i = 1; i < options.size(); i++) {
//			System.out.println(options.get(i).getText());
			String text = options.get(i).getText();
//			select.selectByIndex(i);
			System.out.println(text);
		}

		

	}
}

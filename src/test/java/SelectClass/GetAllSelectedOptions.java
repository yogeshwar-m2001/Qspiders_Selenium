package SelectClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetAllSelectedOptions {
	public static void main(String[] args) {
		// getAllSelectedOptions
//		System.setProperty("webdriver.chrome.driver", "/home/yogesh/Downloads/chromedriver-linux64/chromedriver");
		WebDriver driver = new ChromeDriver();
		driver.get("https://selenium08.blogspot.com/2019/11/dropdown.html");

		driver.manage().window().maximize();

		WebElement month = driver.findElement(By.name("Month"));
		Select select = new Select(month);

		select.selectByIndex(1);
		select.selectByVisibleText("November");
		select.selectByValue("Aug");
		select.selectByContainsVisibleText("uary");

		List<WebElement> allSelectedOptions = select.getAllSelectedOptions();

		for (WebElement allSelectedOption : allSelectedOptions) {
			System.out.println(allSelectedOption.getText());
		}

		WebElement wrappedElement = select.getWrappedElement();
		System.out.println(wrappedElement.getText());
	}
}

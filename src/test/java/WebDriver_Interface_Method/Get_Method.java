package WebDriver_Interface_Method;

import org.openqa.selenium.chrome.ChromeDriver;

public class Get_Method {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./src/main/resources/chromedriver");

		ChromeDriver driver = new ChromeDriver();

		driver.get("https://www.facebook.com/");

	}
}
